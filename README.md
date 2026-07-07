<!--suppress HtmlDeprecatedAttribute -->
<div align="center">

![][banner]

![][build-status]
![][language]
![][last-commit]

![][license]

[文档][docs-link] | [QQ 群][qq-group-link] | [Discord][discord-link]

</div>

## 简介

ZMusic Core 是 ZMusic 的平台无关核心库，提供协议、配置、命令、音乐和播放相关的共享模型与基础逻辑。

此仓库不依赖 Bukkit、BungeeCord、Velocity、Fabric、Forge、NeoForge 或 Minecraft API。

## 模块边界

允许放入：

* 协议模型和编解码
* 配置模型和校验
* 命令语义和结果模型
* 音乐搜索接口和歌曲模型
* 播放请求模型
* 平台无关业务逻辑

不允许放入：

* Bukkit / BungeeCord / Velocity API
* Fabric / Forge / NeoForge API
* Minecraft API
* 插件入口或 mod 入口
* 平台命令注册、玩家包装、调度器、logger 适配

## Java 版本

本项目使用 JDK 25 构建，产物保持 Java 8 字节码兼容。

```text
构建 JDK：Java 25
运行最低版本：Java 8
Kotlin jvmTarget：1.8
Java release：8
```

## 构建

```bash
./gradlew build
```

## 本地发布

```bash
./gradlew publishToMavenLocal
```

## 开源协议

本项目使用 [GPL-3.0](LICENSE) 协议开放源代码。

[banner]: https://socialify.git.ci/starhui-dev/zmusic-core/image?description=1&forks=1&issues=1&language=1&name=1&owner=1&pulls=1&stargazers=1&theme=Auto
[build-status]: https://img.shields.io/github/actions/workflow/status/starhui-dev/zmusic-core/dev.yml?style=for-the-badge
[language]: https://img.shields.io/github/languages/top/starhui-dev/zmusic-core?style=for-the-badge
[last-commit]: https://img.shields.io/github/last-commit/starhui-dev/zmusic-core?style=for-the-badge
[license]: https://img.shields.io/github/license/starhui-dev/zmusic-core?style=for-the-badge
[docs-link]: https://docs.zmusic.cc
[qq-group-link]: https://qm.qq.com/q/buxuatfTCo
[discord-link]: https://discord.gg/twQgJNufYn
