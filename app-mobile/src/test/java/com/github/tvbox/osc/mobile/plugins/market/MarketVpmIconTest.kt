package com.github.tvbox.osc.mobile.plugins.market

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MarketVpmIconTest {
    private fun entry(kind: String, moduleId: String, icon: String) =
        MarketEntry(id = "entry-$kind-$moduleId", name = "x", kind = kind, icon = icon, moduleId = moduleId)

    @Test fun matchesVpmEntryByModuleId() {
        val entries = listOf(
            entry("vpm", "com.example.other", "https://example.com/other.png"),
            entry("vpm", "com.yeyujianghu.game", "https://example.com/icons/yeyujianghu.png"),
        )
        assertEquals(
            "https://example.com/icons/yeyujianghu.png",
            marketVpmIconUrl(entries, "com.yeyujianghu.game"),
        )
    }

    @Test fun ignoresNonVpmAndNonHttpIcons() {
        val entries = listOf(
            entry("plugin", "com.yeyujianghu.game", "https://example.com/plugin.png"),
            entry("vpm", "com.yeyujianghu.game", "./icons/yeyujianghu.png"),
            entry("vpm", "com.yeyujianghu.game", ""),
        )
        assertNull(marketVpmIconUrl(entries, "com.yeyujianghu.game"))
        assertNull(marketVpmIconUrl(emptyList(), "com.yeyujianghu.game"))
    }
}
