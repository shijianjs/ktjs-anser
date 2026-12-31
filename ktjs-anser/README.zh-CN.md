# ktjs-anser (module)

[`anser`](https://www.npmjs.com/package/anser) 2.4.0 的 Kotlin/JS wrapper：把 ANSI SGR 转义序列转成
HTML、JSON 或纯文本。

一个 npm 包、一个 Gradle 模块、一个 Kotlin 包（`io.github.shijianjs.ktjs.anser`）。

## 安装

```kotlin
dependencies {
    implementation("io.github.shijianjs:ktjs-anser:2.4.0-kt.1")
}
```

## 用法

```kotlin
import io.github.shijianjs.ktjs.anser.Anser

val html = Anser.ansiToHtml("\u001b[1;32mOK\u001b[0m 12 tests")
val json = Anser.ansiToJson("\u001b[1;32mOK\u001b[0m 12 tests")
val text = Anser.ansiToText("\u001b[1;32mOK\u001b[0m 12 tests")
```

- anser 只导出一个类（`export = Anser`）；wrapper 把它拆成 `Anser` 对象（静态方法）与
  `AnserInstance`（通过 `Anser.create()` 获取实例方法）。
- 同样的转换也有顶层函数形式。
- 处理不可信文本时，先转义、最后 linkify：
  `Anser.linkify(Anser.ansiToHtml(Anser.escapeForHtml(input)))`。
- `DecorationNames` 与 `AnserColorNames` 是 sealed 字面量类型，拼错就是编译错误。

## 构建与测试

```bash
./gradlew :ktjs-anser:jsBrowserTest
```

新增或升级 npm 依赖后，刷新共享锁文件：

```bash
./gradlew kotlinUpgradePackageLock
```

## 许可证

MIT。上游 `anser` 同样是 MIT（Copyright (c) 2012-25 Ionică Bizău）。
