package me.zhenxin.zmusic.core.config

/**
 * ZMusic 配置快照。
 *
 * @property language 语言代码
 * @property debug 是否启用调试输出
 * @property channel 插件消息通道
 * @author 真心
 * @since 5.0.0
 */
data class ZMusicConfig(
    val language: String = DEFAULT_LANGUAGE,
    val debug: Boolean = false,
    val channel: String = DEFAULT_CHANNEL
) {
    companion object {
        /** 默认语言。 */
        const val DEFAULT_LANGUAGE = "zh-CN"

        /** 默认插件消息通道。 */
        const val DEFAULT_CHANNEL = "zmusic:packet"
    }
}
