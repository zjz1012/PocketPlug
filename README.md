# PocketPlug 简体中文版

本分支是基于 [Hcode91/PocketPlug](https://github.com/Hcode91/PocketPlug) 的简体中文汉化分支（`zh-cn`），面向 Android 手机及复古掌机（如 Retroid Pocket、双屏掌机等）。

英文原版说明见 [README.en.md](README.en.md)。

## 简介

PocketPlug 是一款面向 Android（Android 8 及以上）的多系统复古模拟器，专门还原各类即插即用电视游戏机、便携掌机、电子宠物以及老式电脑，每台机器都以原机外壳和屏幕形态呈现。

本软件不包含任何 ROM、BIOS 或游戏文件，请自行准备合法转储文件。

## 支持的机器

| 机器 | 套件 | 核心 | 状态 |
|---|---|---|---|
| 复古跳舞毯（110 首歌 Super StepMania + 9 合 1 小游戏）（PAL） | `110dance` | VT1682 | 可开机，菜单、歌曲和小游戏可玩，声音正常 |
| Radofin 1292 / 1392 高级可编程视频系统 | `1292apvs`, `1392apvs` | VC 4000 family (Signetics 2650 + 2636) | 软件列表中全部 37 款卡带可运行；画面与 MAME 一致 |
| VC 4000 系列：Interton VC 4000 及其兼容机（Grundig、Palson、Koerting、Acetronic、Audio Sonic、Fountain、Hanimex、Lansay、Prinztronic、Voltmace、Videomaster、Rowtron、Teleng、SOE、ITMC、TRQ） | `vc4000`, `spc4000`, `cx3000tc`, `tvc4000`, `mpu1000`, `mpu2000`, `pp1292`, `pp1392`, `f1392`, `fforce2`, `hmg1292`, `hmg1392`, `lnsy1392`, `vc6000`, `database`, `vmdtbase`, `rwtrntcs`, `telngtcs`, `krvnjvtv`, `oc2000`, `mpt05`, `h21` | 与 1292 相同的硬件 | 与 1292 相同：软件列表中全部卡带可运行 |
| 电子宠物蛋 - 第一代（1996 钥匙扣虚拟宠物） | `tama` | Epson E0C6S46 | 时钟、蛋、孵化和宠物与 MAME 分段显示在 10 分钟内逐段一致；按真实时间运行 |
| 168 合 1 游戏手机壳 | `168pcase` | VT369 (NES-on-a-chip) | 菜单与游戏在所有测试帧上与 MAME 逐像素一致（魂斗罗、熊猫历险、Aether 等 60+ 款）；NES APU 声音 |
| 36 合 1 经典游戏手机壳 | `36pcase` | VT369 + sound CPU, scrambled opcodes, internal ROM, serial protection chip | 语言选择、菜单与游戏在所有测试帧上与 MAME 逐像素一致；音量与 MAME 相当 |
| 240 合 1 迷你街机（掌上机柜） | `240in1ar` | VT369 + sound CPU, scrambled opcodes, 128 MB | 菜单及体育、益智、街机游戏在所有测试帧上与 MAME 逐像素一致；采样音乐经声音 CPU（ADPCM、混音器、DAC） |
| A6Plus 迷你街机（912 合 1，SD 卡） | `a6plus` | VT369 + SD card controller, SPI flash writes, I2C security chip | 菜单与游戏可运行，含从 SD 卡载入闪存的游戏（MAME 驱动过不了开机） |
| 265 合 1 掌机 | `265games` | SunPlus SPG2xx (u'nSP CPU), 256 MB in 32 banks | 菜单与游戏在所有测试帧上与 MAME 逐像素一致；SPU 声音（ADPCM、包络）与 MAME 相当 |
| Big Board、Big Board（5.25 寸）、MK-82、Moj mikro、Xerox 820 | `bigboard`, `bigboard5`, `mk82`, `mojmikro`, `x820` | Zilog Z80 + PIO / CTC / SIO (own models), FD1771 (the NGEN WD core), 80 x 24 video RAM | 监视器可配合键盘使用；经 HALT 门控 NMI 引导磁盘（.imd 或原始单密度）；无串口设备 |
| Big Board II | `bigbord2` | Zilog Z80 at 4 MHz, 2 x CTC, SIO, MC6845 + CRT8002 attributes, MB8877 | V1.1 监视器可配合键盘；软盘走 NMI 路径（Z80 DMA 与 SASI 口未模拟） |
| NGEN CP-001 工作站（Convergent NGEN / Burroughs B26） | `ngen` | Intel 80186 + 8259 / 8254 / 8251, MC6845 text video, WD2797 floppy, WD1010 winchester | 可从软盘启动 BTOS 4.0，安装到模拟的 10 MB 硬盘再从此启动（MAME 驱动无法启动） |
| 4004 辉光管时钟（2008 自制） | `4004clk` | Intel 4004 (自研核心) + 4001 ROM / 4002 RAM I/O | 通电、启动与设置菜单期间辉光管与圆点输出与 MAME 逐帧一致；用手机时钟校时；滴答声 |
| 500 合 1 掌上游戏机 | `500in1hh` | VT "4FFx" (NES-on-a-chip, scrambled opcodes), 16 MB | 语言选择、菜单与游戏在测试帧上与 MAME 逐像素一致（MAME 标为不可用，但两边都能跑）；NES APU 声音 |
| Joystick88（Play Vision 即插即用摇杆） | `88in1joy` | VT02 / VT03 | 菜单与游戏在所有测试帧上与 MAME 逐像素一致 |
| BittBoy Mini FC 300 合 1 | `bittboy` | VT42xx (VT02 / VT03 core with the $412c 16 MB half select) | 300 合 1 菜单与两个 16 MB 半区里的游戏均可玩，有声音 |
| 保宝龙 339 合 1 掌机 | `bl339` | VT42xx (VT02 / VT03 core) with MAME's address and data line swaps undone on load | 六分类菜单与游戏可运行（MAME：不可用） |
| Mephisto Academy 象棋电脑（Hegener + Glaser） | `academy` | W65C02 (自研核心), HD44780 LCD, magnet sensor board | 启动到 LCD 标题屏，可对弈（开局库、时钟显示），棋盘与按键 LED 与 MAME 一致 |
| Mephisto Almeria 16 位 / 32 位象棋模块（Hegener + Glaser） | `alm16`, `alm16a`, `alm32` | Motorola 68000 / 68020 (Musashi), HD44780 LCD, magnet sensor board | 三款均可启动到与 MAME 相同的 LCD，对 1. e2-e4 应以 e7-e5（LED 与 LCD 同 MAME 的 alm32） |
| Mephisto Berlin 68000 / Berlin Professional 68020（Hegener + Glaser） | `berl16`, `berl16a`, `berlinp`, `berlinpl` | Motorola 68000 / 68EC020 (Musashi), HD44780 LCD, button board with 64 LEDs | 启动到 LCD，并对 1. e2-e4 作答（c7-c5 / e7-e5） |
| Novag Beluga | `beluga` | Hitachi HD6301Y0 (own 6301 core, Y0 mode 2), VIP-style LCD from MAME's nvip.svg, button board with rank / file LEDs | 对 1. e2-e4 在 LCD 与指示灯上显示 E7 E5 |
| Chibi Pachi: Alien Fever（柏青哥钥匙扣） | `alienfev` | Epson E0C6S46 (+1 MHz OSC3), 39x16 dot LCD | 标题、菜单与旋转转轮；HANDLE、MODE、SELECT、SOUND 键 |
| 40 Bonus Games in 1（AtGames，片上 Firecore Mega Drive） | `atgame40` | 68000 (Musashi) + Z80 + own Mega Drive VDP + ymfm YM2612 + Sega PSG; the Firecore's flash banking and its extended graphics mode (128 KB VRAM, 6-bit tiles, 256-colour 24-bit palettes) worked out from the games, including its second extended mode (one palette for planes and sprites, DMA lengths in 32-bit units) | 菜单与全部 40 款游戏可显示画面（MAME 只显示 17 款） |
| Survival Fight（万代，2002） | `banmrid` | The same Mega Drive core, NTSC Japan, plain 4 MB ROM; the unit's four keys sit on the pad port's four direction lines | 可玩：标题、选角与对战 |
| 面包超人学习电脑（万代，2018） | `bananlap` | GeneralPlus GPL32612 laptop: boots from SPI flash, 480x272 LCD, sound unit, kana keyboard matrix and optical mouse | 可玩：菜单、游戏与课程，有声音、鼠标与键盘（打字游戏可用） |
| 面包超人彩色学习电脑 Smart（万代，2018） | `bananlapa` | The same GPL32612 laptop with the later keyboard wiring and a quadrature mouse | 可玩：菜单、游戏与课程，有声音 |
| 奇妙梦想学习电脑（万代） | `bandslap` | The same GPL32612 laptop (later keyboard wiring) | 可玩：菜单与游戏，有声音（石头剪刀布键已映射） |
| 奇妙甜蜜学习电脑（万代） | `bandplap` | The same GPL32612 laptop (later keyboard wiring) | 可玩：菜单与游戏，有声音 |
| 机器猫学习电脑（万代） | `bandolap` | The same GPL32612 laptop (later keyboard wiring) | 可玩：菜单与游戏，有声音；开场有少量画面异常 |
| Arcade Genius（Millennium 2000 摄像头掌机，GeneralPlus GPL32600） | `arcadege` | ARM926 interpreter (from DidjDroid) running the NAND's application; NAND controller, interrupt controller, timers, RTC, DMA, GPIO keypad and the 2D PPU (true-colour and indexed layers, sprites) worked out from the application; 32-channel SPG-style SPU | 可启动到菜单，游戏有音效（MAME 跑不起来）；尚无摄像头与存档 |
| Gizmondo（Tiger Telematics 2005 掌机） | `gizmondo` | Full hardware emulation on DidjDroid's ARM926 interpreter: S3C2440 interrupt controller, PWM timers, UARTs, GPIO keypad matrix, RTC and ADC; M-Systems DiskOnChip G3 and the GoForce 4500's 2D framebuffer after MAME's drivers. The DiskOnChip is built from fboot plus the bootloader in the official update package | 真实引导程序可运行（串口日志与开机画面），停在 "Unit Initialization Failure"：升级包中的 Windows CE 已加密，尚无系统。无声音、I2C 芯片（合成器、DAC、摄像头）或 SD 卡 |
| Gizmondo 游戏（无系统软件） | `gizgame` | High-level emulation: the game's .exe is loaded from its zipped SD card files and run on the ARM926 interpreter, while Windows CE (COREDLL: memory, C runtime, soft-float, threads, events, files, registry, messages, waveOut) and OpenGL ES 1.1 / EGL calls are answered by the emulator, with PocketSprout's software GLES renderer plus S3TC textures | 《Agaju: The Sacred Path》可玩（标题、菜单、3D 神殿、音效）。其他游戏可能调用尚未处理的接口；无即时存档。按键发送 Gizmondo 上 Windows CE 所用键位（Play=Enter、Stop=Ctrl、Rewind=Space、快进=Shift、L=Tab、R=Esc，顶部 F1–F4 与 F11） |
| Tapwave Zodiac（2003 Palm OS 掌机） | `zodiac` | Full hardware emulation on DidjDroid's ARM926 interpreter: i.MX1 interrupt controller, timers, RTC with alarms, GPIO, I2C EEPROM, touch panel (ASP), DMA (sound into the SSI, SD card transfers, memory-to-memory surface uploads), MMC/SD host with an emulated SD card (FAT16 image built on the phone; games and zips are copied onto it); ATI Imageon W4200 with its command ring (PM4 packets), 2D fills, host-data (colour, mono, coverage), copy, keyed copy, polyline and scaled blits, display scan-out and ADC (analog stick, battery). Buttons sit on the GPIO pins the ROM's key scan reads. The ROM is unpacked from the official 1.1 update, and the EEPROM is given the block the ROM checks it against. The SDRAM is saved on leaving and the handheld soft-resets onto it on return | Palm OS 可运行：首次设置、启动器、声音、SD 卡游戏（已测 Zodtris、Spout；Noiz2sa 颜色不正确）。尚未：混合模式、Yamaha MIDI 合成器、第二个（W4200）SD 槽 |
| Mattel HyperScan（2006 光盘主机） | `hyperscan` | Sunplus SPG290: S+core 7 CPU and SPG290 devices ported from MAME's spg29x driver (timers, I2C controllers, PPU text layers and sprites, TV encoder frame buffers, CD servo with Q subchannel), run by a cycle-counting scheduler; SPU DAC ring-buffer sound after HyperScanEmu's notes. Discs load from a .zip of .cue + .bin (unpacked once beside it), a .bin or an .iso | BIOS 可启动并从光盘加载游戏（已测蜘蛛侠可到标题与菜单，有流式声音）。尚未：RFID 卡、SPU 合成器、即时存档 |
| Bratz Life（MGA，2007 即插即用） | `bratzlfe` | The HyperScan core with the stand-alone SPG290 board: 32 MB SDRAM, a NAND flash controller and APB DMA worked out from the game's own loader (DMA register layout after emu293), a serial pad on GPIO, palette bitmap layers, the S+core rotate instructions. The chip's boot ROM is undumped, so its first step (copying the loader into SDRAM) is done for it; the MPEG-4 video decoder is faked (each frame "decodes" at once and shows black) | 可经开场片到标题、菜单、输入姓名与游戏前几屏。尚未：视频画面、菜单音乐用的 SPU 声部、写入闪存存档 |
| 万代 Playdia（1994 光盘主机） | `playdia` | High-level disc player ported from PlaydiaEmu: plays the CD-XA stream at 75 sectors a second, decodes AK8000 pictures (248×216, shown 4:3) and XA ADPCM sound, and follows the disc's F2 jumps and button choices. No BIOS needed; discs load from a .zip of .cue + .bin | 《マリネーの部屋》可播放标志、标题、房间菜单与房间，有声音。尚未：即时存档 |
| ZAPiT Game Wave（2005 DVD 主机） | `gamewave` | The disc's game script (Lua 5.0 bytecode) runs directly on the GameWaveFans Lua fork, with PocketPlug's versions of the console engine's libraries: OSD textures and overlays with position, fade and frame animations, fonts and text, MPEG-2 stills and movies (libmpeg2, MP2 sound by minimp3), sounds, six coloured remotes, timers and files. No BIOS needed; discs load from an .iso or a .zip holding one | 《Zap 21》可玩：开场、菜单、遥控器登记、输入姓名与 21 点桌（下注与发牌）。尚未：即时存档 |
| 20 SEGA Master System & Game Gear 经典合集（AtGames 即插即用） | `atgsms` | Z80 + SMS / Game Gear VDP (own), Sega PSG, the chip's flash base registers worked out from the menu's launch code | 菜单与全部 20 款游戏可启动（MAME 无此驱动）；Game Gear 游戏会放大铺满电视画面 |
| Bally Professional Arcade / Home Library Computer / Computer System（Astrocade） | `astrocde`, `astrocdl`, `astrocdw` | Z80 + Astrocade data chip (bitmap, function generator, scanline interrupts) and I/O chip (sound, keypad, controllers) | 菜单与《Gunfight》与 MAME 逐像素一致；声音跟随 MAME；卡带最大 8 KB |
| Alien Attack 桌上机（Coleco，1981） | `alnattck` | Hitachi HD38800 (HMCS44, 自研核心), VFD drawn from MAME's SVG | 画面与 MAME 逐帧一致（标题、演示）；技能 / 关机开关 |
| Basketball（Bambino，1979） | `bambball` | Hitachi HD38750 (HMCS43, 自研核心), VFD drawn from MAME's SVG | 演示与游玩可运行；技能与队伍开关 |
| Knock-Em Out Boxing（Bambino，1979） | `bmboxing` | Hitachi HD38750 (HMCS43, 自研核心), VFD drawn from MAME's SVG | 双方拳手可移动与出拳；单人/双人与技能开关 |
| Kick The Goal Soccer（Bambino，1979） | `bmsoccer` | NEC uPD552C (uCOM-44, 自研核心), VFD drawn from MAME's SVG, shown sideways as on the case | 带球者、守门员（第二玩家）、SHOOT 与 DISPLAY / 香蕉球；技能与人数开关 |
| Safari（Bambino，1981） | `bmsafari` | NEC uPD552C (uCOM-44, 自研核心), VFD drawn from MAME's SVG | 吉普可移动并向动物射击；三档技能开关 |
| Alien Chase 桌上机（Tomy，1984） | `alnchase` | NEC uPD553C (uCOM-43, 自研核心), two-sided VFD from MAME's SVG | 600 帧内各元件点亮时间与 MAME 相差仅数帧 |
| Alphie 机器人（Playskool，1978） | `alphie` | TI TMS1000 (自研核心) | 相同按键下 LED 与声音输出与 MAME 一致 |
| 汉堡时间（万代，1983） | `bbtime` | Hitachi HD38820 (own HMCS40 core) | VFD、摇杆、两键 |
| 企鹅先生（万代，1983） | `bpengo` | Hitachi HD38820 (own HMCS40 core), VFD drawn from MAME's SVG | 迷宫、敌人与推块可玩；摇杆加 START / ATTACK |
| 疯狂攀登者（万代，1982） | `bcclimbr` | NEC uPD553C (own uCOM-4 core) | VFD、双操纵杆 |
| 哪里都是铜锣烧哆啦 A 梦（万代，1983） | `bdoramon` | Hitachi HD38800 (own HMCS40 core) | VFD、摇杆、一键 |
| Frisky Tom（万代，1981） | `bfriskyt` | Hitachi HD38800 (own HMCS40 core) | VFD、摇杆、START 与一键 |
| 银河侵略者（万代，1981） | `bgalaxn` | NEC uPD553C (own uCOM-4 core) | VFD、左右与 FIRE，两级音量 |
| 奥特曼怪兽大作战（万代，1983） | `bultrman` | Hitachi HD38800 (HMCS44, own HMCS40 core), wide colour VFD from MAME's SVG | 左右与攻击键；分数与 1 位声音 |
| Gunfighter（万代，1980） | `bgunf` | NEC uPD553C (own uCOM-4 core) | VFD、双人（各有上下/射击）、自动 1–3 或手动 |
| System Control Car: Cheetah（万代，1979） | `bcheetah` | TI TMS1000 (自研核心) | 可编程小车：电机以指示灯显示 |
| Big Trak（Milton Bradley，1979） | `bigtrak` | TI TMS1000 (自研核心) | 可编程坦克：键盘、变速箱传感器与四级声音；外壳按电机输出在地面上行驶 |
| Electronic Battleship 4750A / 4750B（Milton Bradley，1977 / 1978） | `bship`, `bshipb` | TI TMS1000, the explosion lamp, a player switch handing the keys to either console | 按键、LOAD / GO 与指示灯可用。无声：4750A 分立声音电路与 4750B 的 SN76477 未模拟 |
| Electronic Battleship 4750G（Milton Bradley，1982） | `bshipg` | National Semiconductor COP420 (new core: MAME's COP400 opcodes for the COP420), 3-bit resistor DAC, lamp on SO | 按键、LOAD / GO、指示灯及其声音 |
| Bridge Companion（Unicard，1985） | `bbcbc` | Z80 + Z80 PIO + TMS9129 (port of MAME's unicard/bbcbc.cpp) | 可运行到「请插入卡带」画面；需卡带转储才能玩 |
| Advanced Pico BEENA（世嘉玩具，2005） | `beena` | Big-endian ARM7TDMI on DidjDroid's ARM926 interpreter (word-invariant big-endian mode); port of MAME's sega_beena.cpp: tile layers with per-line palettes and scroll, sprites, direct bitmap, fades, AP2010 PCM FIFO, memory cache protocol, pen / page / pad sensors, RTC | BIOS 与卡带可启动游玩（已测《光之美少女 Max Heart》），有语音与音效；无 MIDI 音乐（MAME 也未模拟）、无读卡器 |
| 贝爵 220 合 1 16 位掌机 | `beijuehh` | GeneralPlus GPL16218B: u'nSP 2.0 (the shared u'nSP core gains the 1.2 / 2.0 instructions), port of MAME's GPL162xx SoC, video, renderer, DMA and timebase; the SPG2xx sound device with its control registers connected and the beat interrupt on IRQ4 (MAME leaves both off); ROM banking on ports B / D | 菜单与游戏可玩，有声音（已测乒乓球）。Beam Box（GPL16258VB + NAND）在同一核心中，但其 NAND 引导尚未启动（MAME 也跑不起来） |
| BornKid 100 合 1 16 位掌机（GB-10X） | `bornkidh` | Same GPL16218B board as `beijuehh`; the dump's 8 MB blocks are put back in order on load (as MAME's loader does) | 菜单与游戏可玩（已测 X-Racer III） |
| Basic Fun 迷你街机（吃豆人、吃豆人小姐、大蜜蜂、掘金者、间谍猎人、俄罗斯方块） | `bfpacman`, `bfmpac`, `bfgalaga`, `bfdigdug`, `bfspyhnt`, `bftetris` | GeneralPlus GPL951xx: port of MAME's SoC (SPI flash controller, timers, CHA/CHB DACs, RTC, DMA, timebase) on the GPL162xx video and the SPG2xx sound device; the chip's boot ROM runs, the flash is decrypted as MAME's init_fif; Tetris draws through the LCD controller (port of unknown_bftetris_lcdc) | 标题、演示与游戏可玩，有声音（MAME 标为不可用） |
| 218 合 1 掌机（BornKid BC-19） | `bkid218` | GeneralPlus GPL162xx LCD type: port of MAME's generalplus_gpl162xx_lcdtype (u'nSP 2.0 running the internal boot ROM, SPI flash read through the SPI FIFO and DMA, the LCD on its own bus, the menu controller) | 语言菜单、游戏网格与游戏可玩；无声音（与 MAME 相同） |
| Karaoke Ranking Party（万代） | `bkrankp` | GeneralPlus GPL16250 SPI type in the GPL162xx core: MAME's simulated first boot copy, then the program's own SPI flash reads (full-duplex FIFO + DMA, chip select on port B), external RAM on the chip selects, buttons on ports A / B | 可启动到标题与昵称界面（字母与模式可用）；无麦克风与歌曲卡带，故停在菜单（MAME 无画面） |
| Bingo Bear 会说话的玩偶（Hasbro / Tiger，1986） | `bbear` | TI TMS1100 + TMS5110A speech and TMS6100 speech ROMs (ports of MAME's tms1k, tms5110, tms6100) | 会打招呼，嘴部传感器触发后会说话，与 MAME 相同（MAME 标控制不完善） |
| Amaze-A-Tron（Coleco，1978） | `amaztron` | TI TMS1100 (自研核心) | 相同按键下 LED 与数码管与 MAME 一致 |
| Arcade Mania（Milton Bradley，1983） | `arcmania` | TI TMS1100 (自研核心) | 相同按键下 LED 与声音与 MAME 一致 |
| Arrange Ball（Tandy，1980） | `arrball` | TI TMS1000 (自研核心) | 相同按键下灯、数码管与声音与 MAME 一致 |
| Blast It（Entex，1980） | `blastit` | TI TMS1000 (自研核心) | 砖块、挡板、球、分数与声音；AM / PRO 开关 |
| Bank Shot（Parker Brothers，1980） | `bankshot` | TI TMS1400 (the TMS1000 core with 4 chapters, a 3-level call stack and TPC) | 台球桌 70 盏灯与声音可运行；绘制桌面与六键 |
| Astro Command 桌上机（Epoch，1982） | `astrocmd` | NEC uPD553C (uCOM-43, 自研核心), VFD from MAME's SVG | 演示与游玩期间画面紧跟 MAME |
| Ataka asteroidov（Elektronika IM-53，1992） | `atakaast` | Kvazar KB1013VK1-2 (Sharp SM5A, 自研核心), LCD from MAME's SVG | 相同按键下每个 LCD 元件与 MAME 逐帧一致 |
| Autoslalom（Elektronika IM-23，1991） | `auslalom` | Kvazar KB1013VK1-2 (Sharp SM5A, 自研核心), LCD from MAME's SVG | 相同按键下每个 LCD 元件与 MAME 逐帧一致 |
| Brick Game 96 合 1（E-Star E-23 Plus Mark II，1993） | `brke23p2` | Holtek HT1190 (new core: MAME's HT1130-family CPU, timer, HALT / wake-up, LCD RAM and melody generator), LCD from MAME's SVG | 选游戏、下落方块游玩及其旋律 |
| Auto Race（Mattel，1976） | `autorace` | Rockwell B6000 (自研核心) | 相同档位与转向下灯与分数与 MAME 一致 |
| Mephisto Amsterdam 象棋电脑（Hegener + Glaser，1985） | `amsterd` | Motorola 68000 (Musashi), 4-digit LCD module, keypad module, magnet board | LCD 与方格 LED 与 MAME 一致；可对弈（开局库着法随时序变化，与真机相同） |
| Mephisto 闪电与解题模块（Hegener + Glaser，1985；2025 更新） | `bup`, `bupa`, `bupb`, `bupp`, `bup25` | R65C02 (W65C02 core), 4 KB RAM, the 4-digit LCD module, the module's 16 keys and six LEDs, magnet board; the 1985 prototype runs slower with a 4 kHz beeper | 显示 PLAY，在 LCD（如对 E2E4 回 C7C6）与方格 LED 上回应着法 |
| ARB V2 Sargon 4.0（AVE Auto Response Board 重建） | `arbv2` | W65C02S + W65C22S at 16 MHz, magnet board, key and status LEDs | 对 1. e2-e4 的方格与「电脑着法」LED 与 MAME 一致 |
| Novag Accord 象棋电脑 | `accord` | HD6301X0 (MAME's 6301 instruction set, own peripherals) | 可启动、接受着法并思考，LED 与 MAME 相同；压电蜂鸣 |
| Elektor AVR-Max / AVR-Max-Schachzwerg / ATM18 迷你象棋电脑（2009） | `avrmax`, `avrmaxg`, `atm18mcc` | ATmega88 (own AVR core), 4-digit LED or 4 x 20 HD44780U LCD | 从启动、输入 e2-e4 到电脑应着，显示与 MAME 逐帧一致 |
| Backgammon Challenger（Fidelity，1979） | `backgamc` | Zilog Z80 (own Z80 core), NE591 LED latch, 4x4 keypad | 启动到首次掷骰，数码管与 MAME 逐帧一致；棋子在绘制棋盘上手动移动 |
| Boris（Applied Concepts，1978） | `boris`, `borisa` | Fairchild F8 (port of MAME's F8 core), MK3853 timer / interrupt chip, eight 16-segment digits through a 4042 latch, 4x4 pad | 滚动问候语（"awaits your move" / "plays black"），并回应着法（E2-E4 得 E7-E5）；在自己的棋盘上落子 |
| Boris Diplomat（Applied Concepts，1979） | `borisdpl` | F3870 (F8 + 38T56 timer, RAM on its ports), eight 7-segment digits, 4x4 pad | 回应着法（E2-E4 得 E7-E6） |
| Brain Baffler（Mattel，1979） | `brainbaf` | Rockwell MM78LA (new PPS-4/1 core, port of MAME's), output PLA from MAME's .pla file, eight 14-segment LEDs, 37-key keyboard, 2-bit tone speaker | 启动到 "GAME NO"，可用键盘开始游戏 |
| Bridge Bidder（Fidelity，1980） | `bridgeb` | Z80 with a Z80 PIO (interrupt on key press), three DL1414 4-character LED displays, 4 LEDs, 32-key keypad | 显示问候，然后 "DEAL?" 并发牌 |
| Bridge Challenger（Fidelity，1979） | `bridgec` | Z80 plus an 8041 UPI keyboard / display controller (MCS-48 core now has UPI-41 and 8243 expander support), 4-digit 16-segment VFD, card reader (on-screen card grid) | 滚动问候，询问 "BID?" 并发牌 |
| Advanced / Voice Bridge Challenger（Fidelity，1979） | `bridgeca`, `bridgecv` | The Bridge Challenger hardware with the larger program; the voice model adds an S14001A speech chip that holds the Z80 while it talks | 与 Bridge Challenger 相同；语音版会说话 |
| Bridge Challenger III（Fidelity，1982） | `bridgec3` | Same board family as Bridge Challenger with a larger ROM set | 询问玩家（"? HUMAN"、"? DEALER"）并发牌 |
| （Advanced）Voice Chess Challenger（Fidelity，1979 / 1980） | `vcc`, `avcc` | Z80 + 8255, 4-digit LED, TSI S14001A speech (own ports) | 启动、CL、EN 与 LV 期间数码管与 MAME 一致；语音与 MAME 声音一致 |
| Coleco Adam | `adam` | Z80 (superzazu/z80) + TMS9928A + SN76489A, ADAMnet: master, keyboard, printer and disk drive 6801s (own 6801 port with the serial interface), WD2793 | 可启动 SmartWriter 并打字，画面与 MAME 一致；可像 MAME 一样引导 160 KB 磁盘；ColecoVision 卡带可运行（自制卡与 MAME 逐帧一致）。尚无磁带机 |
| Bit90（Bit Corporation） | `bit90` | Z80 + TMS9929A + SN76489A (as the Adam), the BASIC ROM banks and the 8 x 8 keyboard | BIT90 BASIC 3.1 / 3.0 可启动并执行输入行；ColecoVision 卡带配合控制器条 |
| BitGraph rev A / rev B（BBN） | `bitgrpha`, `bitgrphb` | Motorola 68000 (Musashi), 6850 ACIAs, 6821 PIA, AY-3-8912 (tones and noise), ER2055 EAROM, 1024 x 768 bitmap shown upright | Rev A 1.25、Rev B 2.33 alpha 与 3.0P 可启动到横幅并绘制主机发送的内容（环回插头回显键盘）；Rev B 在 MAME 中不可用 |
| Blit（AT&T / Bell Labs，1981） | `blit` | Motorola 68000 (Musashi), two 6850 ACIAs, 800 x 1024 bitmap shown upright, mouse at 60000h (from 9front's Blit notes) | 可启动到终端；键盘（偶数字节，MAME 未实现）与环回插头使输入可见；在屏幕上拖动可移动鼠标（MAME：不可用） |
| Basic Master Jr.（日立，1981） | `bmjr` | Motorola 6800 (shared 6800-family core), 32 x 24 text / 256 x 192 bitmap, MP-1710 colour attributes, 5-bit DAC, ROM banking at EFD0 | 可启动到 BASIC；打字与程序可用。尚未：盒式磁带 |
| Bruc 100-1 / 100-2（Frael，1987 / 1988） | `bruc100`, `bruc100a` | New MSX1 core: Z80, TMS9129 (PAL), AY-3-8910 (new), 8255 PPI, the 11-row keyboard, primary slots, Frael's firmware bank switch on port 90h, 64 KB of mapper RAM (100-1) or plain RAM (100-2) | 100-1 启动到 MCL 扩展 BASIC（空闲 28815 字节）；100-2 启动到 BASIC DIDATTICA 菜单，固件 1.1 / 1.2 / 1.3。尚未：磁带、打印机、卡带 |
| BT Merlin M2105（British Telecom，1985） | `btm2105` | New Acorn Electron core (6502, the ULA's eight screen modes, palette, sound counter, paged ROMs, keyboard matrix) plus the M2105 board: 64 KB of terminal ROM (three versions), 64 KB of battery-backed RAM, two 6522s, the 2681 DUART's counter / timer | 可启动、检查并重新初始化受保护内存并显示状态行。串口、调制解调器与打印机线无去处，TMS5220 语音静音；MAME 标为不可用 |
| Busicom 141-PF（Busicom，1971） | `busicom` | Intel 4004 (自研核心) at 750 kHz, five 4001 ROMs, 4002 RAM, the 4003 keyboard and printer shift registers, the drum printer's sector timing | 可加减乘除；纸面显示打印行（合计带星、负数红色）以及内存 / 溢出 / 负号灯 |
| Basic Master Level 3 / Mark II / Mark 5（日立，1980–83） | `bml3`, `bml3mk2`, `bml3mk5` | Motorola 6809 (自研核心), HD46505 CRTC with 40/80 columns and interlace, colour attribute plane, Mark 5 IG RAM, PIA ROM/RAM banking, keyboard scanner IRQ, vblank FIRQ, 1-bit speaker, kanji ROM card | 可启动到 Level-3 BASIC；40 / 80 列下打字与程序可用（MAME：不可用）。尚未：磁带、软盘 |
| BOB-85（Josef Kratochvil，1984） | `bob85` | Intel 8085 (8080 core with RIM / SIM), six latched 7-segment digits, 22-key pad | 监视器可用：SMEM / NEXT 内存输入、GO。尚未：磁带 |
| BK-0010、BK-0010.01、BK-0010 + 软盘卡、BK-0011、BK-0011M（Elektronika） | `bk0010`, `bk001001`, `bk0010fd`, `bk0011`, `bk0011m` | K1801VM1 (port of MAME's T-11 core, PDP-11 instruction set) with its timer, the 1801VP014 keyboard controller, 512 x 256 bitmap (colour or black and white), BK-0011 banking and palettes, 1-bit speaker; .bin programs load and start from the menu | FOCAL、Vilnius BASIC 与 BK-0011 监视器 / BASIC 可启动并接受输入；尚无软驱或磁带 |
| Air-Blaster 摇杆（Advance Bright，2005） | `airblsjs` | Elan EU3A05 (6502 SoC: banked 4 MB ROM, DMA, tile/sprite video, 6 ADPCM channels) | 菜单与游戏可运行（已测第一关 3D）；标题帧与 MAME 一致。敌人模式每次运行不同（芯片随机寄存器） |
| Altair 8800b（MITS，1976） | `al8800b` | Intel 8080, front panel (LEDs, address/data and control switches), 88-2SIO terminal, 88-DCDD 8" disks | 前面板可用（检查、写入、运行、单步、累加器开关；运行时总线灯亮），内置 Kill the Bit；终端与磁盘同 Turnkey（引导磁盘用 Turnkey 的引导 PROM） |
| Altair 8800b Turnkey（MITS，1977） | `al8800bt` | Intel 8080, turnkey monitor and disk boot PROMs, 88-2SIO terminal (VT100 or ADM-3A codes), 88-DCDD 8" disks | 监视器可运行；可从 SIMH 风格 `.dsk` 引导 CP/M 2.2、Disk BASIC 及其游戏（MAME 跑不了这套） |
| AIM 65（Rockwell，1977 微型电脑） | `aim65` | 6502 + two 6522 VIAs, 6532 RIOT, 6821 PIA, five 4-character 16-segment displays, 20-column thermal printer | 监视器可运行并打印，与 MAME 相同：内存显示与修改、打印机、文本输入（无磁带或 TTY） |
| Acorn System 1（1979 微型电脑套件） | `acrnsys1` | MOS 6502 + INS8154, 8-digit LED display, KB1 keypad | 监视器可运行，与 MAME 相同：内存显示与修改、执行、按地址单步（无磁带） |
| Entex Adventure Vision | `advision` | Intel 8048 (own MCS-48 port) + COP411 sound CPU, 40-LED spinning-mirror display | BIOS + 卡带；测试卡画面与 MAME 逐帧完全一致，音效时序跟随 MAME |
| APF M-1000 / MP1000 | `apfm1000` | Motorola MC6800 (the MC6801 core in 6800 mode) + MC6847 VDG and MC6821 PIA (own ports) | BIOS 内置 Rocket Patrol；相同按键下菜单与游玩帧与 MAME 逐像素一致 |
| Atari Flashback（迷你 7800） | `afbm7800` | NES-compatible clone with an MMC3-style mapper (VT02/03 PPU + 2A03 APU, PAL timing as in MAME) | 菜单与游戏与 MAME 帧一致；主机 RESET 返回菜单 |
| 4 人系统 10 合 1（Advance Bright） | `abl4play` | 65C816 TV game SoC ("trkfldch": tile layers, sprites, YUV palette, DMA) | 菜单与全部游戏可启动游玩，最多四人；与 MAME 帧一致。无声音（未知，与 MAME 相同） |
| 弹珠台（Advance Bright 电视游戏）（PAL） | `ablpinb` | VT02 / VT03 PAL, plunger and flipper inputs | 标志、桌台菜单与全部桌台与 MAME 相同；弹射、挡板与推桌可用 |
| Super Ping Pong（Advance Bright 传感器球拍）（PAL） | `ablping` | VT02 / VT03 "sports" PAL + the bat's speech chip handshake | 菜单与对局可玩（MAME 驱动停在菜单后）；裁判语音静音（数据格式未知） |
| 电视游戏棒球（传感器球棒） | `bb6578` | SH6578 + the cartridge's security chip (EXT port handshake) + 8 kHz sampled speech on the timer DAC | 可玩：设置菜单与完整局数（MAME 驱动停在标题） |
| Pet Rescue（2005 电视游戏） | `barbpet` | SPG2xx (unSP) | 可玩：故事开场、标题与房间 |
| Motion Gear: Night City Fighter | `batvgc` | Elan EU3A14 (new core: paged tilemaps, RAM-tile text layer, bus sprites, 6 ADPCM voices) + the gear's radio link on port B | 可玩：标题、难度菜单与对战（MAME 驱动无体感输入） |
| Bassmate Computer | `bassmate` | Sharp SM511 (new core, with its melody ROM) on two stacked LCDs | 可运行：时钟、条件键与 COMPUTE。SVG 仅有段码，真机印刷标签未绘制 |
| 双人迷你摇杆 80 合 1（Advance Bright）（PAL） | `ablmini` | VT02 / VT03 Waixing PAL, 8 MB, two pads | 菜单与游戏与 MAME 帧一致；双人 |
| Joystick 14 合 1（Advance Bright "Wikid Joystick"）（PAL） | `ablwikid` | SH6578 PAL, 2 MB in two halves | 菜单与游戏与 MAME 帧一致 |
| 无线网球（Advance Bright） | `abltenni` | SunPlus SPG24x + the wireless racket receiver | 菜单与 MAME 一致；发球与对打可用屏幕球拍（MAME 驱动过不了「请按键」） |
| Backyard Baseball & Soccer（2005） | `backybbs` | SunPlus SPG24x + 93LC66 EEPROM on port A | 可启动到标题与两款游戏菜单；MAME 只映射一半 ROM 导致画面错乱，这里映射全部 4 MB |
| 头脑家族 Mattore（万代，2006） | `ban_krkk` | SunPlus SPG24x, two 4-panel mats on ports A and C | 经标题启动到游戏菜单 |
| 火影忍者体感（万代，2006） | `ban_naru` | SSD XaviX 2: own 32-bit CPU core (with the Z / V flag opcodes corrected from MAME's), sprite GPU into a 2048×1024 surface, I2C EEPROM, the controller unit's serial link, 64-voice 8-bit PCM sound (worked out from the game) | 菜单、剧情与战斗可玩，有声音与手套光标（悬停选择、出拳攻击）；实时摄像头层为空白 |
| Fire Crisis（Blue Dragon）（万代，2007） | `ban_bldj` | SSD XaviX 2, same unit and link as Naruto; low-64 KB code fetches come from the ROM image (the DBZ sets need this) | 可启动到标题；手套位置显示为光标，开始游戏尚未搞定 |
| 阴阳大战记（万代，2005） | `ban_omt` | SSD 2000: XaviX core plus the extra J/K/L/M and pointer opcodes (zero-page ASR stores its result, unlike MAME's), 24C02 EEPROM, 32×31 ADC camera with sticker tracking | 可玩：下挥击中，把驱动器举向主机打开战斗菜单 |
| Punch Battle（万代，2004） | `ban_onep` | SSD 2000 with the glove camera | 可玩：摄像头跟随双手套，出拳可命中 |
| 音击大作战（万代，2005） | `ban_ordj` | SSD 2002 SuperXaviX: double-speed CPU, 512-wide output, bitmap layer and second palette | 可玩：已模拟鼓机串口链路，击打可命中，必杀可发动 |
| 一起变身！（万代，2007） | `ban_pr2j` | SuperXaviX with the camera on the extra ports | 可玩：双手合拢操控指针，各方向打击在战斗中命中 |
| 拓麻歌子学校选手权（万代，2006） | `ban_tam2` | Sunplus SPG24x core | 可玩 |
| Narikiri Fight（万代，2006） | `ban_ult` | SuperXaviX with the camera, 24C01 EEPROM | 将手悬停在按钮上选择；战斗中用手跟随屏幕箭头 |
| Miracle Parade（万代，2007） | `ban_dn1j` | SuperXaviX, 24C04 EEPROM; the unit's three keys | 可玩：菜单、输入姓名与游行歌曲 |
| 激技修得（万代，2007） | `ban_gkrj` | SuperXaviX with the camera on the extra ports, 4 MB, 24C02 | 手放在 Start 上开始游戏；招式跟随双手 |
| 大怪兽大作战（万代，2007） | `ban_um2j` | SuperXaviX with the camera on the extra ports, 24C04 | 手放在 Start 上开始游戏；战斗跟随双手 |
| Mission Start（轰轰战队）（万代，2006） | `ban_bkgj` | SSD 2002 SuperXaviX, 4 MB, 24C04 EEPROM; the toy gun's trigger and the floor mat's two pads | 可玩：剧情任务与自由玩法；左右踩踏瞄准与选择，扳机射击与确认（MAME 驱动未映射控制） |
| 军曹大骚动大决战（万代，2006） | `ban_krrj` | SSD XaviX: own 6502 core with code / data banks and far calls, tilemaps, sprites, HSL palette, 16-voice wavetable sound | 从开机到菜单画面与 MAME 逐帧一致；小游戏可玩，有声音 |
| Bistro Kids（世嘉玩具，2001） | `bistro` | SSD XaviX (the same core) | 经 Sega Toys 与 Telekids 标志到厨师与模式菜单（蓝键移动、红键确认）；MAME 标为不可用 |
| Kick Boxing（Advance Bright） | `ablkickb` | SunPlus SPG24x (encrypted ROM) + the limb sensor receiver | 菜单、选角与对战；屏幕手套与脚可出拳、踢腿与防御（MAME 驱动无可用传感器） |
| Millennium Arcade 3D 15 合 1 | `arcade3d` | SunPlus SPG24x (JungleTac encrypted ROM) | 标题、游戏菜单与游戏（Deep Storm）可运行；MAME 0.264 无此机可对比 |
| 迷你街机主机 10 合 1（Fizz Creations） | `arcade10` | Sitronix ST2302U (W65C02 core + own SoC port), ST7735 LCD, SPI flash | 开机、菜单与游戏与 MAME 当前驱动逐帧一致（用 MAME 源码构建对照） |
| TM 990/189 University Board（+ 视频板） | `990189`, `990189v` | TMS9980A + 2x TMS9901 (自研核心s), TMS9918 (自研核心) | University BASIC 可运行；LED 显示与指示灯与 MAME 逐帧一致（按键回显差一帧）；视频板四色演示可运行 |
| 1200XL 家用电脑（Atari） | `a1200xl` | Atari800 (6502C, ANTIC, GTIA, POKEY, PIA) | 真实 1200XL OS：标志、自检、功能键与 L1 / L2 灯；可加载磁盘、程序、卡带与磁带；可选 BASIC 卡带 |
| 800 家用电脑（Atari） | `a800`, `a800pal` | Atari800, 48 KB | 真实 OS：Memo Pad；可加载磁盘、程序、卡带与磁带；可选 BASIC 卡带 |
| 800XL / 600XL 家用电脑（Atari） | `a800xl`, `a800xlp`, `a600xl` | Atari800, 64 KB | 内置 BASIC；可加载磁盘、程序、卡带与磁带 |
| 65XE / 800XE 家用电脑（Atari） | `a65xe`, `a800xe` | Atari800, 64 KB | 内置 BASIC；可加载磁盘、程序、卡带与磁带 |
| Archimedes 系列（Acorn）：305、310、440、410/1、540、A3000、A3010（英 / 德）、A3020、A4000、A5000、A4 笔记本、A500 | `aa305`, `aa310`, `aa440`, `aa4101`, `aa540`, `aa3000`, `aa3010`, `aa3010_de`, `aa3020`, `aa4000`, `aa5000`, `aa4`, `aa500` | Arculator (ARM2 / ARM250 / ARM3, MEMC, VIDC, IOC, IOEB, 82C711, WD1772) | Arthur、RISC OS 2 与 RISC OS 3 可启动到桌面（菜单中选择）；软盘、HostFS，以及 IDE 机型上 MAME 的 RISC OS 3.11 硬盘（MAME 驱动跑不起来） |
| A7000 / A7000+ 台式机（Acorn） | `a7000`, `a7000p` | RPCEmu (ARM7500 / ARM7500FE, IOMD, VIDC20), 32 MB | RISC OS 3.60 / 3.71 可启动到桌面；鼠标、键盘、软盘（.adf）与 HostFS |
| BBC Microcomputer 系列（Acorn）：Model A、Model B、美版 Model B、B+ 64K、B+ 128K、Master 128、Master Turbo、Master 512、Master Econet Terminal、Master Compact | `bbca`, `bbcb`, `bbcb_us`, `bbcbp`, `bbcbp128`, `bbcm`, `bbcmt`, `bbcm512`, `bbcmet`, `bbcmc` | B-em (6502 / 65SC12, 6845 CRTC, video ULA, SAA5050 teletext, SN76489, 8271 / 1770 disc controllers, 65C102 and 80186 second processors) | 均可启动到 BASIC；磁盘（.ssd .dsd，Master 另支持 .adf .adl .img）用 SHIFT+BREAK 启动，磁带（.uef .csw）用 CHAIN"" 加载；Master 512 可从引导盘启动 DOS Plus |
| Apple //e enhanced（Apple，1985） | `apple2ee` | AppleWin (65C02, 128 KB, Disk II in slot 6, Mockingboard in slot 4, NTSC video) | 启动到「等待磁盘」画面；磁盘（.dsk .do .po .nib .woz）可从驱动菜单引导，双驱，CONTROL+RESET 进入 BASIC；摇杆、即时存档、显示器颜色；RetroAchievements（softcore） |
| 400 家用电脑（Atari） | `a400`, `a400pal` | Atari800 (6502B, ANTIC, CTIA/GTIA, POKEY), 48 KB | 真实 OS rev. B（NTSC）/ rev. A（PAL）：Memo Pad；可加载磁盘、程序、卡带与磁带；可选 BASIC 卡带 |
| 130XE 家用电脑（Atari） | `a130xe` | Atari800, 128 KB banked RAM | 内置 BASIC；可加载磁盘、程序、卡带与磁带 |
| PC 7300 / 3B1 台式机（AT&T UNIX PC） | `3b1` | Motorola 68010 + MMU, 720x348 bitmap, WD2797 floppy, WD2010 hard disk, keyboard + mouse (FreeBee) | 可将 3.51 Foundation 套件从软盘装到模拟的 64 MB 硬盘，再从此启动到窗口管理器；鼠标与完整键盘 |
| 电子宠物蛋 - 海洋（原创） | `oceanpet` | 内置（无需 ROM） | PocketPlug 自制的海洋宠物，致敬 1998 海洋蛋；真实时间，经典或温和模式 |
| 电子宠物蛋 - 天使（1997 天使虚拟宠物） | `tamaang` | Epson E0C6S48 (+1 MHz OSC3) | 10 分钟内分段显示与 MAME 逐段一致（开场、时钟、孵化）；晃动传感器；按真实时间运行 |

> 套件 ID（`Set`）与核心芯片名保持原文，便于对照 MAME 与导入文件。更完整的英文说明与所需文件清单见 [README.en.md](README.en.md)。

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
