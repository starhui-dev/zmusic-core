package me.zhenxin.zmusic.core

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * [ZMusicCoreInfo] 测试。
 *
 * @author 真心
 * @since 5.0.0
 */
class ZMusicCoreInfoTest {
    /**
     * 验证核心版本常量。
     */
    @Test
    fun `version is initialized`() {
        assertEquals("5.0.0-dev", ZMusicCoreInfo.VERSION)
    }
}
