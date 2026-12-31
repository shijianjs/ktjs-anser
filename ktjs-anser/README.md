# ktjs-anser (module)

Kotlin/JS wrapper for [`anser`](https://www.npmjs.com/package/anser) 2.4.0: ANSI SGR escape
sequences to HTML, JSON or plain text.

One npm package, one Gradle module, one Kotlin package (`io.github.shijianjs.ktjs.anser`).

## Installation

```kotlin
dependencies {
    implementation("io.github.shijianjs:ktjs-anser:2.4.0-kt.1")
}
```

## Usage

```kotlin
import io.github.shijianjs.ktjs.anser.Anser

val html = Anser.ansiToHtml("\u001b[1;32mOK\u001b[0m 12 tests")
val json = Anser.ansiToJson("\u001b[1;32mOK\u001b[0m 12 tests")
val text = Anser.ansiToText("\u001b[1;32mOK\u001b[0m 12 tests")
```

- anser exports one class (`export = Anser`); the wrapper splits it into the `Anser` object for
  statics and `AnserInstance` (via `Anser.create()`) for instance methods.
- The same conversions also exist as top-level functions.
- For untrusted text, escape first and linkify last:
  `Anser.linkify(Anser.ansiToHtml(Anser.escapeForHtml(input)))`.
- `DecorationNames` and `AnserColorNames` are sealed literal types, so a typo is a compile error.

## Build and test

```bash
./gradlew :ktjs-anser:jsBrowserTest
```

After adding or upgrading an npm dependency, refresh the shared lock file:

```bash
./gradlew kotlinUpgradePackageLock
```

## License

MIT. Upstream `anser` is MIT too (Copyright (c) 2012-25 Ionică Bizău).
