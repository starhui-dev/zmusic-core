package me.zhenxin.zmusic.core.protocol

import kotlinx.serialization.SerializationException
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.encodeToJsonElement
import java.nio.charset.StandardCharsets

/**
 * ZMusic 通信包帧编解码器。
 *
 * @author 真心
 * @since 5.0.0
 */
object ProtocolCodec {
    /** JSON 编解码实例。 */
    val json = Json {
        encodeDefaults = true
        ignoreUnknownKeys = true
        explicitNulls = false
    }

    /**
     * 创建 JSON 消息信封。
     *
     * @param id 消息 ID
     * @param type 消息类型
     * @param timestamp 发送方 Unix 毫秒时间戳
     * @param data 业务数据
     * @return JSON 消息信封
     */
    inline fun <reified T> message(id: String, type: String, timestamp: Long, data: T): ProtocolMessage {
        return ProtocolMessage(
            id = id,
            type = type,
            timestamp = timestamp,
            data = json.encodeToJsonElement(data) as JsonObject
        )
    }

    /**
     * 将消息编码为通信包。
     *
     * @param message JSON 消息信封
     * @return 二进制通信包
     * @throws ProtocolException 消息无法编码或超过大小限制时抛出
     */
    fun encode(message: ProtocolMessage): ByteArray {
        validateEnvelope(message)

        val jsonBytes = try {
            json.encodeToString(message).toByteArray(StandardCharsets.UTF_8)
        } catch (ex: SerializationException) {
            throw ProtocolException("Failed to encode protocol message.", ex)
        }

        if (jsonBytes.size > ZMusicProtocol.MAX_JSON_BYTES) {
            throw ProtocolException("JSON payload is too large: ${jsonBytes.size}")
        }

        val packet = ByteArray(ZMusicProtocol.MAGIC.size + 1 + jsonBytes.size)
        ZMusicProtocol.MAGIC.copyInto(packet)
        packet[ZMusicProtocol.MAGIC.size] = ZMusicProtocol.VERSION.toByte()
        jsonBytes.copyInto(packet, destinationOffset = ZMusicProtocol.MAGIC.size + 1)
        return packet
    }

    /**
     * 将通信包解码为消息。
     *
     * @param packet 二进制通信包
     * @return JSON 消息信封
     * @throws ProtocolException 帧格式或 JSON 消息不合法时抛出
     */
    fun decode(packet: ByteArray): ProtocolMessage {
        if (packet.size < ZMusicProtocol.MAGIC.size + 1) {
            throw ProtocolException("Packet is too short.")
        }
        if (packet.size > ZMusicProtocol.MAX_PACKET_BYTES) {
            throw ProtocolException("Packet is too large: ${packet.size}")
        }

        for (index in ZMusicProtocol.MAGIC.indices) {
            if (packet[index] != ZMusicProtocol.MAGIC[index]) {
                throw ProtocolException("Invalid packet magic.")
            }
        }

        val version = packet[ZMusicProtocol.MAGIC.size].toInt() and 0xFF
        if (version != ZMusicProtocol.VERSION) {
            throw ProtocolException("Unsupported packet version: $version")
        }

        val jsonBytes = packet.copyOfRange(ZMusicProtocol.MAGIC.size + 1, packet.size)
        if (jsonBytes.size > ZMusicProtocol.MAX_JSON_BYTES) {
            throw ProtocolException("JSON payload is too large: ${jsonBytes.size}")
        }

        val message = try {
            json.decodeFromString<ProtocolMessage>(String(jsonBytes, StandardCharsets.UTF_8))
        } catch (ex: SerializationException) {
            throw ProtocolException("Invalid JSON payload.", ex)
        } catch (ex: IllegalArgumentException) {
            throw ProtocolException("Invalid JSON payload.", ex)
        }

        validateEnvelope(message)
        return message
    }

    /**
     * 校验 JSON 消息信封的协议必填字段。
     *
     * @param message JSON 消息信封
     * @throws ProtocolException 必填字段为空时抛出
     */
    fun validateEnvelope(message: ProtocolMessage) {
        if (message.id.isBlank()) {
            throw ProtocolException("Message id is required.")
        }
        if (message.type.isBlank()) {
            throw ProtocolException("Message type is required.")
        }
    }
}
