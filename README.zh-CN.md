# ktjs-anser

<p align="center"><img src="docs/src/jsMain/resources/static/img/ktjs-anser-logo.svg" width="120" alt="ktjs-anser"></p>

[`anser`](https://www.npmjs.com/package/anser) 的 Kotlin/JS 封装：把 ANSI SGR 转义序列转成 HTML、
JSON 或纯文本，所有类型都经过编译器检查。

[English](README.md) | [简体中文](README.zh-CN.md)

**[文档](https://shijianjs.github.io/ktjs-anser/zh-Hans/)** ·
**[在线演示](https://shijianjs.github.io/ktjs-anser/demo/)** ·
**[API 文档](https://shijianjs.github.io/ktjs-anser/api/)**

```kotlin
val html = Anser.ansiToHtml("\u001b[1;32mOK\u001b[0m 12 tests")
// <span style="font-weight:bold;color:rgb(0, 187, 0);">OK</span> 12 tests
```

## 模块

| 模块 | npm 包 | wrapper 版本 |
| --- | --- | --- |
| [ktjs-anser](ktjs-anser/README.zh-CN.md) | `anser` | `2.4.0-kt.1` |

## 封装映射了什么

| 上游 | Kotlin |
| --- | --- |
| `export = Anser`（一个类） | `Anser` 对象（静态方法）+ `AnserInstance`（实例方法） |
| `ansiToHtml` / `ansiToJson` / `ansiToText` | 同名函数，返回值带类型 |
| `escapeForHtml` / `linkify` | 同名函数，也有顶层函数形式 |
| `AnserOptions`（`json`、`use_classes`、`remove_empty`） | `AnserOptions`，保留字段名 |
| `AnserJsonEntry` | `AnserJsonEntry` |
| `DecorationName` 联合类型 | `sealed external interface DecorationName` + `DecorationNames` |

## 构建

```bash
./gradlew build                  # 模块 + 浏览器测试
./gradlew :demo:e2eTest          # demo 的 Playwright 套件
./gradlew :docs:docusaurusBuild  # 本站
./gradlew pagesSite              # 文档 + demo + API，用于 GitHub Pages
```

demo 与文档都支持中英切换；API 文档是已发布模块的 Dokka 输出。

## 许可

MIT。anser 同样是 MIT，© 2012-25 Ionică Bizău —— 见
[许可说明](https://shijianjs.github.io/ktjs-anser/zh-Hans/user-guide/licensing)。
