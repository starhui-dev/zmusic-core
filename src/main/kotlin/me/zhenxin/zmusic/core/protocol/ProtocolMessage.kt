package me.zhenxin.zmusic.core.protocol

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

/**
 * ZMusic JSON 消息信封。
 *
 * @property id 消息 ID，协议要求使用 UUID 字符串
 * @property type 消息类型
 * @property timestamp 发送方 Unix 毫秒时间戳
 * @property data 业务数据
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ProtocolMessage(
    val id: String,
    val type: String,
    val timestamp: Long,
    val data: JsonObject
)
