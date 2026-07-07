package me.zhenxin.zmusic.core.protocol

/**
 * 协议编解码失败。
 *
 * @author 真心
 * @since 5.0.0
 */
class ProtocolException : IllegalArgumentException {
    /**
     * 创建协议异常。
     *
     * @param message 错误说明
     */
    constructor(message: String) : super(message)

    /**
     * 创建带原始异常的协议异常。
     *
     * @param message 错误说明
     * @param cause 原始异常
     */
    constructor(message: String, cause: Throwable) : super(message, cause)
}
