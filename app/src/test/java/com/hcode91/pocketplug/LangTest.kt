package com.hcode91.pocketplug

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class LangTest {
    @Before fun load() {
        Lang.loadText("""
            ui		Ready to play	可以游玩
            ui		Handhelds	掌机
            ui		on	开
            ui		off	关
            ui		max	最快
            ui		Search {n} machines	搜索 {n} 台机器
            ui		Ready to play  ·  {n}	可以游玩  ·  {n}
            ui		Set up {n} (+{p} partly)	设置 {n} 台（另有 {p} 台不全）
            ui		Set up {n}	设置 {n} 台
            ui		Fast forward: {state} ({speed})...	快进：{state}（{speed}）…
            ui		Added {n} games.	已添加 {n} 个游戏。
            ui		{n} already in your library.	其中 {n} 个库里已经有了。
            ui		Plug & play.\n\nYou need dumps.	即插即用。\n\n需要转储。
            ui		Disks...	磁盘…
            ui		Colour	彩色
            ui		Monitor: {name}...	显示器：{name}…
            ui		as sold	出厂配置
            ui		Memory: {sold} (as sold)	内存：{sold}（出厂配置）
            ui		Copied {n} files to the card	已复制 {n} 个文件到卡上
        """.trimIndent())
    }

    @Test fun exact() = assertEquals("可以游玩", Lang.tr("Ready to play"))

    @Test fun unknownStays() = assertEquals("PocketPlug", Lang.tr("PocketPlug"))

    @Test fun slot() = assertEquals("搜索 412 台机器", Lang.tr("Search 412 machines"))

    @Test fun termInsideSlot() = assertEquals("快进：开（2×）…", Lang.tr("Fast forward: on (2×)..."))

    @Test fun termMax() = assertEquals("快进：关（最快）…", Lang.tr("Fast forward: off (max)..."))

    @Test fun specificPatternWins() = assertEquals("设置 3 台（另有 2 台不全）", Lang.tr("Set up 3 (+2 partly)"))

    @Test fun shorterPattern() = assertEquals("设置 3 台", Lang.tr("Set up 3"))

    @Test fun yearAndCategory() = assertEquals("1983 · 掌机", Lang.tr("1983 · Handhelds"))

    @Test fun chipLineIsNotAYear() = assertEquals("Z80 · PAL · 1983 · tama", Lang.tr("Z80 · PAL · 1983 · tama"))

    @Test fun wholeMessageBeforeLines() = assertEquals("即插即用。\n\n需要转储。", Lang.tr("Plug & play.\n\nYou need dumps."))

    @Test fun linesWhenTheWholeMisses() = assertEquals(
        "已添加 2 个游戏。\n其中 1 个库里已经有了。",
        Lang.tr("Added 2 games.\n1 already in your library."))

    @Test fun countHeading() = assertEquals("可以游玩  ·  4", Lang.tr("Ready to play  ·  4"))

    @Test fun disksMenu() = assertEquals("磁盘…", Lang.tr("Disks..."))

    @Test fun monitorSlotUsesTerm() = assertEquals("显示器：彩色…", Lang.tr("Monitor: Colour..."))

    @Test fun memoryAsSold() = assertEquals("内存：1 MB（出厂配置）", Lang.tr("Memory: 1 MB (as sold)"))

    @Test fun copiedFiles() = assertEquals("已复制 3 个文件到卡上", Lang.tr("Copied 3 files to the card"))
}

