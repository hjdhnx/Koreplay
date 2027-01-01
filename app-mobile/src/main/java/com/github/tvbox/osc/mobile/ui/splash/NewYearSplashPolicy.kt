package com.github.tvbox.osc.mobile.ui.splash

import androidx.compose.runtime.compositionLocalOf
import java.time.LocalDate

/**
 * 标记当前是否正在播放开屏，供首页等延迟弹出非关键引导窗，
 * 避免弹窗打断开屏视觉体验。
 */
internal val LocalStartupSplashActive = compositionLocalOf { false }

/**
 * 鲸落影视开屏展示策略：主人提供的鲸鱼娘新年图作为长期开屏图，
 * 每次冷启动展示一次（同一进程会话内不重复，横竖屏切换或切回前台不重播），
 * 不再限于上游的 1 月 1 日当天。
 */
internal object NewYearSplashPolicy {

    @Volatile
    private var playedInSession: Boolean = false

    fun celebrationYear(date: LocalDate = LocalDate.now()): Int = date.year

    fun shouldShowSplash(
        @Suppress("UNUSED_PARAMETER") date: LocalDate = LocalDate.now(),
        forcePreview: Boolean = false,
    ): Boolean {
        if (forcePreview) return true
        return !playedInSession
    }

    fun markShownInSession() {
        playedInSession = true
    }

    internal fun resetSessionForTest() {
        playedInSession = false
    }
}
