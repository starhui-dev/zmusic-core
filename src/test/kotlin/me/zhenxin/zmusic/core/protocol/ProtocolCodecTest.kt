package me.zhenxin.zmusic.core.protocol

import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

/**
 * [ProtocolCodec] 测试。
 *
 * @author 真心
 * @since 5.0.0
 */
class ProtocolCodecTest {
    /**
     * 验证正常消息可以完成帧编解码。
     */
    @Test
    fun `encodes and decodes server play packet`() {
        val message = ProtocolCodec.message(
            id = "550e8400-e29b-41d4-a716-446655440003",
            type = ProtocolMessageType.SERVER_PLAY,
            timestamp = 1730000000000,
            data = ServerPlayData(
                requestId = "550e8400-e29b-41d4-a716-446655441001",
                song = ProtocolSong(
                    id = "1859245776",
                    source = "netease",
                    title = "稻香",
                    artists = listOf("周杰伦")
                ),
                audio = ProtocolAudio(url = "https://example.com/audio.mp3")
            )
        )

        val packet = ProtocolCodec.encode(message)
        val decoded = ProtocolCodec.decode(packet)

        assertContentEquals(ZMusicProtocol.MAGIC, packet.copyOfRange(0, 4))
        assertEquals(ZMusicProtocol.VERSION, packet[4].toInt())
        assertEquals(message, decoded)
    }

    /**
     * 验证 magic 错误会被拒绝。
     */
    @Test
    fun `rejects invalid magic`() {
        val packet = ProtocolCodec.encode(simpleMessage())
        packet[0] = 0

        assertFailsWith<ProtocolException> {
            ProtocolCodec.decode(packet)
        }
    }

    /**
     * 验证 version 错误会被拒绝。
     */
    @Test
    fun `rejects invalid version`() {
        val packet = ProtocolCodec.encode(simpleMessage())
        packet[4] = 2

        assertFailsWith<ProtocolException> {
            ProtocolCodec.decode(packet)
        }
    }

    /**
     * 验证 JSON 缺少信封字段会被拒绝。
     */
    @Test
    fun `rejects json without required envelope fields`() {
        val jsonBytes = """{"type":"server.stop","timestamp":1730000000000,"data":{}}""".toByteArray(Charsets.UTF_8)
        val packet = ByteArray(5 + jsonBytes.size)
        ZMusicProtocol.MAGIC.copyInto(packet)
        packet[4] = ZMusicProtocol.VERSION.toByte()
        jsonBytes.copyInto(packet, destinationOffset = 5)

        assertFailsWith<ProtocolException> {
            ProtocolCodec.decode(packet)
        }
    }

    /**
     * 验证超出完整通信包大小限制会被拒绝。
     */
    @Test
    fun `rejects oversized packet`() {
        val packet = ByteArray(ZMusicProtocol.MAX_PACKET_BYTES + 1)
        ZMusicProtocol.MAGIC.copyInto(packet)
        packet[4] = ZMusicProtocol.VERSION.toByte()

        assertFailsWith<ProtocolException> {
            ProtocolCodec.decode(packet)
        }
    }

    /**
     * 验证超出 JSON 大小限制的消息无法编码。
     */
    @Test
    fun `rejects oversized json payload`() {
        val message = ProtocolMessage(
            id = "550e8400-e29b-41d4-a716-446655440004",
            type = ProtocolMessageType.SERVER_STOP,
            timestamp = 1730000000000,
            data = buildJsonObject {
                put("requestId", "550e8400-e29b-41d4-a716-446655442001")
                put("reason", "x".repeat(ZMusicProtocol.MAX_JSON_BYTES))
            }
        )

        assertFailsWith<ProtocolException> {
            ProtocolCodec.encode(message)
        }
    }

    /**
     * 验证协议通道符合 specs。
     */
    @Test
    fun `uses packet channel`() {
        assertEquals("zmusic:packet", ZMusicProtocol.CHANNEL)
        assertEquals(ZMusicProtocol.CHANNEL, ProtocolConstants.DEFAULT_CHANNEL)
        assertTrue(ZMusicProtocol.MAX_JSON_BYTES == ZMusicProtocol.MAX_PACKET_BYTES - 5)
    }

    private fun simpleMessage(): ProtocolMessage {
        return ProtocolCodec.message(
            id = "550e8400-e29b-41d4-a716-446655440004",
            type = ProtocolMessageType.SERVER_STOP,
            timestamp = 1730000000000,
            data = ServerStopData(
                requestId = "550e8400-e29b-41d4-a716-446655442001",
                reason = "command"
            )
        )
    }
}
