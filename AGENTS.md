# AGENTS.md

此文件为 AI 智能体提供 ZMusic Core 项目开发指导。

## 项目概览

ZMusic Core 是 ZMusic 的平台无关核心库，用于被插件端、mod 端和后续 API 复用。

## 关键约束

- 始终使用中文回复。
- 不引入 Bukkit、BungeeCord、Velocity、Fabric、Forge、NeoForge 或 Minecraft API。
- 构建使用 JDK 25。
- 产物最低运行兼容 Java 8，Kotlin `jvmTarget` 保持 `1.8`，Java `release` 保持 `8`。
- 注释使用 KDoc，类型级注释包含 `@author` 和 `@since`，作者按实际贡献者填写。
- 可以在有助于跳转和理解关系时使用 KDoc 链接语法。
- 公开模型和接口需要保持平台无关，避免泄露平台类型。
- 如有必须，需要更新 `AGENTS.md` 的内容。

## 构建命令

```bash
mise exec -- ./gradlew build
./gradlew publishToMavenLocal
```

## 模块边界

允许放入：

- 协议模型和编解码
- 配置模型和校验
- 命令语义和结果模型
- 音乐搜索接口和歌曲模型
- 播放请求模型
- 平台无关业务逻辑

不允许放入：

- 平台入口
- classloader/runtime 下载实现
- Bukkit/Fabric/Forge/Velocity/Minecraft 类型
- 平台命令注册、玩家包装、调度器、logger 适配

## 验证

修改后至少运行：

```bash
./gradlew build
```
