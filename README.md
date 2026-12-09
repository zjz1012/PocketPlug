# PocketPlug 简体中文版

本分支是基于 [Hcode91/PocketPlug](https://github.com/Hcode91/PocketPlug) 的简体中文汉化分支（`zh-cn`），面向 Android 手机及复古掌机（如 Retroid Pocket、双屏掌机等）。

英文原版说明见 [README.en.md](README.en.md)。

## 简介

PocketPlug 是一款面向 Android（Android 8 及以上）的多系统复古模拟器，专门还原各类即插即用电视游戏机、便携掌机、电子宠物以及老式电脑，每台机器都以原机外壳和屏幕形态呈现。

本软件不包含任何 ROM、BIOS 或游戏文件，请自行准备合法转储文件。

## 中文汉化与字体方案

参考 [BananaOS](https://github.com/JorreFog/BananaLinux) 的多语言与像素字体思路实现，尽量减少对上游代码的侵入，方便后续同步上游更新：

- **译文表驱动**：源码保留原有英文字符串，运行时通过 `app/src/main/assets/lang/zh-cn.tsv`（四列 TSV：`分区 / 上下文 / 英文 / 译文`）替换界面文字，支持 `{name}` 占位符匹配；未收录的词条自动回退为英文。
- **像素中文字体**：内置 BananaOS 同款 **Fusion Pixel 12px Proportional 简体中文**（`app/src/main/assets/fonts/fusion-pixel-12px-proportional-zh_hans.ttf`，SIL OFL 1.1 授权，完整授权见 `app/src/main/assets/fonts/licenses/`），含中文的文本按 12px 像素网格对齐并关闭抗锯齿，贴合复古游戏观感。
- **符号兼容**：像素字体未收录的符号（如菜单 `⋮`、奖杯图标等）保留系统字体渲染，避免出现方框。
- **语言切换**：默认跟随系统语言（系统为中文时自动启用简体中文）；也可在主界面右上角 **⋮ → 语言** 中手动切换「跟随系统 / 简体中文 / 英文」。
- **保留原汁原味**：机器外壳上绘制的原机键帽（如 `A`、`B`、`START`、`SELECT`）、MAME 套件名、ROM 文件名与校验值以及游戏原名保持英文不译。

## 掌机与双屏适配（上游原生支持）

- **全屏铺满（实体键掌机）**：在自然横屏且带实体手柄（`SOURCE_GAMEPAD`）的掌机（如 Retroid Pocket）上，默认只显示游戏画面并用实体键游玩；点击画面或按返回键可呼出菜单，在菜单中可随时切换「铺满屏幕（用实体键玩）」与「显示外壳和按键」。
- **双屏模式**：支持双屏掌机（如 Retroid Pocket Duo、AYN Thor）及外接电视/显示器，一块屏幕全屏显示游戏画面，另一块屏幕显示控制器外壳；菜单中可切换「双屏」开关与「交换两块屏幕」。

## 已汉化范围

- 主界面：搜索栏、分类筛选（全部 / 收藏 / 成就 / 电视游戏 / 掌机 / 宠物 / 主机 / 电脑 / 棋类与时钟）、最近游玩、可以游玩 / 需要 ROM 状态、机器详情与卡带列表。
- ROM 管理：导入 ROM / BIOS、添加游戏、查找我的 ROM（自动按校验值扫描文件夹）、整理文件夹（按内容自动归类）、云端文件（Google Drive / MEGA 链接）。
- 游戏内菜单：继续、快进倍率与按钮显示、双屏与换屏、铺满屏幕、读取存档、重置、扫描线、电子宠物外壳与时间设置、入门步骤、成就与 RetroAchievements、回到游戏库等。

> 注：各台机器的详细英文简介暂未全部译出，后续只需在 `app/src/main/assets/lang/zh-cn.tsv` 中追加对应词条即可生效，无需修改 Kotlin 代码。

## 构建说明

本项目使用 Gradle + Android NDK（`compileSdk 34`、`minSdk 26`、`ndkVersion 26.3.11579264`）：

```bash
# 克隆本仓库并切换到中文分支
git clone -b zh-cn https://github.com/zjz1012/PocketPlug.git
cd PocketPlug

# 构建 Debug APK
gradle assembleDebug
```

或直接在 GitHub Actions 中触发构建工作流获取 APK 产物。

## 许可协议

- PocketPlug 主体遵循原项目 GNU GPL 协议（详见 `LICENSE` 与 `LICENSES/`）。
- 内置像素字体 Fusion Pixel Font 遵循 SIL Open Font License 1.1（详见 `app/src/main/assets/fonts/licenses/`）。
