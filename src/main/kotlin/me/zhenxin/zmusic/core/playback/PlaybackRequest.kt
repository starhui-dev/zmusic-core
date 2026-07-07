package me.zhenxin.zmusic.core.playback

import me.zhenxin.zmusic.core.music.Song

/**
 * 播放请求。
 *
 * @property playerId 目标玩家 ID
 * @property song 目标歌曲
 * @author 真心
 * @since 5.0.0
 */
data class PlaybackRequest(
    val playerId: String,
    val song: Song
)
