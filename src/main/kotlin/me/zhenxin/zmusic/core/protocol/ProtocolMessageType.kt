package me.zhenxin.zmusic.core.protocol

/**
 * 第一阶段支持的协议消息类型。
 *
 * @author 真心
 * @since 5.0.0
 */
object ProtocolMessageType {
    /** 客户端握手。 */
    const val CLIENT_HELLO = "client.hello"

    /** 服务端握手响应。 */
    const val SERVER_HELLO = "server.hello"

    /** 服务端请求播放。 */
    const val SERVER_PLAY = "server.play"

    /** 服务端请求停止。 */
    const val SERVER_STOP = "server.stop"

    /** 客户端播放状态上报。 */
    const val CLIENT_STATUS = "client.status"

    /** 客户端播放进度上报。 */
    const val CLIENT_PROGRESS = "client.progress"

    /** 客户端错误上报。 */
    const val CLIENT_ERROR = "client.error"

    /** 服务端错误响应。 */
    const val SERVER_ERROR = "server.error"
}
