package me.zhenxin.zmusic.core.protocol

/**
 * ZMusic 通信包协议常量。
 *
 * @author 真心
 * @since 5.0.0
 */
object ZMusicProtocol {
    /** Minecraft 自定义负载/插件消息通道。 */
    const val CHANNEL = "zmusic:packet"

    /** 当前二进制帧版本。 */
    const val VERSION = 1

    /** 通信包魔数，用于快速拒绝非 ZMusic 数据。 */
    val MAGIC = byteArrayOf('Z'.code.toByte(), 'M'.code.toByte(), 'P'.code.toByte(), 'K'.code.toByte())

    /** 单个完整通信包最大字节数。 */
    const val MAX_PACKET_BYTES = 32760

    /** JSON payload 最大字节数。 */
    const val MAX_JSON_BYTES = MAX_PACKET_BYTES - 5
}
