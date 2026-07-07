package me.zhenxin.zmusic.core.protocol

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

/**
 * `client.hello` 业务数据。
 *
 * @property protocolVersion 业务协议版本
 * @property modVersion 客户端 Mod 版本
 * @property minecraftVersion Minecraft 版本
 * @property loader 加载器标识
 * @property playerClientId 客户端安装实例 ID
 * @property capabilities 客户端能力列表
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ClientHelloData(
    val protocolVersion: Int,
    val modVersion: String,
    val minecraftVersion: String,
    val loader: String,
    val playerClientId: String,
    val capabilities: List<String>
)

/**
 * `server.hello` 业务数据。
 *
 * @property protocolVersion 业务协议版本
 * @property serverVersion 服务端实现版本
 * @property platform 服务端平台
 * @property capabilities 服务端能力列表
 * @property limits 协议限制
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ServerHelloData(
    val protocolVersion: Int,
    val serverVersion: String,
    val platform: String,
    val capabilities: List<String>,
    val limits: ProtocolLimits
)

/**
 * 协议限制。
 *
 * @property maxPacketBytes 完整通信包最大字节数
 * @property maxJsonBytes JSON payload 最大字节数
 * @property maxLyricsBytes 歌词文件建议最大字节数
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ProtocolLimits(
    val maxPacketBytes: Int,
    val maxJsonBytes: Int,
    val maxLyricsBytes: Int
)

/**
 * `server.play` 业务数据。
 *
 * @property requestId 本次播放请求 ID
 * @property mode 播放模式，第一阶段固定为 `replace`
 * @property song 歌曲信息
 * @property audio 音频资源
 * @property lyrics 歌词资源
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ServerPlayData(
    val requestId: String,
    val mode: String = "replace",
    val song: ProtocolSong,
    val audio: ProtocolAudio,
    val lyrics: ProtocolLyrics? = null
)

/**
 * 协议内歌曲信息。
 *
 * @property id 音源内歌曲 ID
 * @property source 音源标识
 * @property title 歌曲标题
 * @property artists 艺术家列表
 * @property album 专辑名称
 * @property coverUrl 专辑封面 URL
 * @property durationMillis 歌曲时长
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ProtocolSong(
    val id: String? = null,
    val source: String,
    val title: String? = null,
    val artists: List<String> = emptyList(),
    val album: String? = null,
    val coverUrl: String? = null,
    val durationMillis: Long? = null
)

/**
 * 协议内音频资源。
 *
 * @property type 音频资源类型，第一阶段固定为 `url`
 * @property url 音频 URL
 * @property expiresAt 音频 URL 过期时间
 * @property headers 拉取音频时附加的 HTTP 请求头
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ProtocolAudio(
    val type: String = "url",
    val url: String,
    val expiresAt: Long? = null,
    val headers: Map<String, String> = emptyMap()
)

/**
 * 协议内歌词资源。
 *
 * @property type 歌词资源类型，第一阶段固定为 `url`
 * @property format 歌词格式，第一阶段固定为 `lrc`
 * @property url 原文歌词 URL
 * @property translationUrl 翻译歌词 URL
 * @property sizeBytes 原文歌词字节数提示
 * @property translationSizeBytes 翻译歌词字节数提示
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ProtocolLyrics(
    val type: String = "url",
    val format: String = "lrc",
    val url: String,
    val translationUrl: String? = null,
    val sizeBytes: Long? = null,
    val translationSizeBytes: Long? = null
)

/**
 * `server.stop` 业务数据。
 *
 * @property requestId 本次停止请求 ID
 * @property targetRequestId 要停止的播放请求 ID
 * @property reason 停止原因
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ServerStopData(
    val requestId: String,
    val targetRequestId: String? = null,
    val reason: String
)

/**
 * `client.status` 业务数据。
 *
 * @property requestId 关联播放请求 ID
 * @property state 播放状态
 * @property reason 状态变化原因
 * @property durationMillis 音频总时长，未知时为 `-1`
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ClientStatusData(
    val requestId: String,
    val state: String,
    val reason: String? = null,
    val durationMillis: Long
)

/**
 * `client.progress` 业务数据。
 *
 * @property requestId 关联播放请求 ID
 * @property positionMillis 当前播放位置
 * @property durationMillis 音频总时长，未知时为 `-1`
 * @property lyrics 当前歌词状态
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ClientProgressData(
    val requestId: String,
    val positionMillis: Long,
    val durationMillis: Long,
    val lyrics: LyricsProgress
)

/**
 * 当前歌词状态。
 *
 * @property state 歌词状态
 * @property lineIndex 当前歌词行下标
 * @property text 当前歌词文本
 * @property translation 当前歌词翻译
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class LyricsProgress(
    val state: String,
    val lineIndex: Int? = null,
    val text: String? = null,
    val translation: String? = null
)

/**
 * `client.error` 业务数据。
 *
 * @property requestId 关联播放请求 ID
 * @property phase 错误阶段
 * @property code 错误码
 * @property message 错误说明
 * @property retryable 是否可重试
 * @property details 额外错误信息
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ClientErrorData(
    val requestId: String,
    val phase: String,
    val code: String,
    val message: String,
    val retryable: Boolean,
    val details: JsonObject = JsonObject(emptyMap())
)

/**
 * `server.error` 业务数据。
 *
 * @property replyTo 原始客户端消息 ID
 * @property phase 错误阶段
 * @property code 错误码
 * @property message 错误说明
 * @property retryable 是否可重试
 * @property details 额外错误信息
 * @author 真心
 * @since 5.0.0
 */
@Serializable
data class ServerErrorData(
    val replyTo: String? = null,
    val phase: String,
    val code: String,
    val message: String,
    val retryable: Boolean,
    val details: JsonObject = JsonObject(emptyMap())
)
