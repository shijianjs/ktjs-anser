---
sidebar_position: 2
title: 快速开始
---

# 快速开始

## 加依赖

```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.shijianjs:ktjs-anser:2.4.0-kt.1")
}
```

模块版本是 `<npm 版本>-kt.<修订号>`：`2.4.0` 是 anser 的版本，`kt.1` 是这层封装的第几修订。npm 包随模块
一起到达——自己的 `package.json` 里不必再写 `anser`。

## 第一次转换

```kotlin
import io.github.shijianjs.ktjs.anser.Anser

val html: String = Anser.ansiToHtml("\u001b[31mred\u001b[0m")
// <span style="color:rgb(187, 0, 0);">red</span>
```

不是自己产出的文本，先转义、最后加链接：

```kotlin
val safe = Anser.linkify(Anser.ansiToHtml(Anser.escapeForHtml(userInput)))
```

仓库的构建、测试与锁文件刷新见[开发快速开始](../development/quick-start.md)。

## demo 与 API 的位置

| 产物 | 地址 |
| --- | --- |
| 文档 | `https://shijianjs.github.io/ktjs-anser/` |
| demo | `https://shijianjs.github.io/ktjs-anser/demo/` |
| API 文档 | `https://shijianjs.github.io/ktjs-anser/api/` |

三者都由 `pagesSite` 装配，Pages 工作流每次推 `main` 都会跑它。
