package io.github.shijianjs.ktjs.anser.demo.page.overview

import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.demo.page.Grid
import io.github.shijianjs.ktjs.demo.page.SectionBlock
import io.github.shijianjs.ktjs.demo.page.ink
import io.github.shijianjs.ktjs.demo.marker.dataRouteAttr
import io.github.shijianjs.ktjs.dom.css.cssSheet
import io.github.shijianjs.ktjs.dom.css.dsl.child
import io.github.shijianjs.ktjs.dom.css.dsl.className
import io.github.shijianjs.ktjs.dom.css.dsl.invoke
import io.github.shijianjs.ktjs.dom.css.dsl.tag
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations
import io.github.shijianjs.ktjs.dom.i18n.invoke
import io.github.shijianjs.ktjs.vaadin.VaadinTagName
import io.github.shijianjs.ktjs.vaadin.card.CardVariants
import io.github.shijianjs.ktjs.vaadin.themablemixin.addTheme
import web.cssom.CSSStyleSheet
import web.cssom.ClassName
import web.cssom.Color
import web.cssom.Display
import web.cssom.constants.none
import web.cssom.flex
import web.cssom.number
import web.html.HTMLElement
import web.html.HtmlTagName
import io.github.shijianjs.ktjs.anser.demo.SiteTexts

/**
 * Landing page: what the template is, and the three pages a derived project reads first.
 *
 * A card is a `vaadin-card` inside a link: the whole surface is clickable, and middle-click, "copy link
 * address" and keyboard activation come from the anchor instead of from a click handler.
 */
internal class OverviewPage : DemoPage() {

    private val cards = mutableListOf<CardLink>()

    init {
        val what = SectionBlock.NAME { show() }
        overviewTexts.bind(what.heading) { textContent = it.whatHeading }
        what.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.whatBody })

        val start = SectionBlock.NAME { show() }
        overviewTexts.bind(start.heading) { textContent = it.startHeading }
        overviewTexts.bind(start.hint) { textContent = it.startHint }
        start.body.append(Grid.NAME { show(240); add(*buildCards().toTypedArray()) })

        addSheet(CARD_SHEET)
        body.append(what.root, start.root)
        overviewTexts {
            setTitle(it.title)
            setSummary(it.summary)
        }
    }

    private fun buildCards(): List<HTMLElement> = listOf("converter", "api", "conventions").map { id ->
        val summary = HtmlTagName.div()
        overviewTexts.bind(summary) { textContent = it.cardSummaries[id].orEmpty() }
        // The title comes from the frame's table: one place names a page, and the card is another
        // view of that name.
        val card = VaadinTagName.card {
            addTheme(CardVariants.elevated)
            titleHeadingLevel = 4.0
            append(summary)
        }
        SiteTexts.translations.bind(card) { cardTitle = it.pageTitles[id] ?: id }
        val link = HtmlTagName.a {
            href = "#/$id"
            classList.add(CARD_LINK)
            dataRouteAttr.value = id
            append(card)
        }
        cards += CardLink(id, link, card, summary)
        link
    }

    companion object : OverviewPageDefaultReference() {
        private val english: OverviewTexts = OverviewTexts(
            i18nLang = Langs.EN,
            title = "Overview",
            summary = "ANSI SGR escapes to HTML, JSON or plain text: a Kotlin/JS wrapper around anser.",
            whatHeading = "What this wrapper is",
            whatBody = "One npm package, one module: `ktjs-anser` maps what anser declares as API onto Kotlin " +
                "types the compiler checks. The demo is an ordinary consumer of that module — it calls " +
                "`Anser.ansiToHtml` and never reaches into a global object.",
            startHeading = "Where to start",
            startHint = "Three pages: the converter, the mapping table and the rules behind both.",
            cardSummaries = mapOf(
                "converter" to "The one thing the wrapper exists for: ANSI text in, HTML or JSON out, with " +
                    "the option object exercised.",
                "api" to "What the wrapper maps, and what stays upstream's business — the table a new module " +
                    "is cut from.",
                "conventions" to "The rules the library and this project are both written by: one module per " +
                    "package, no dynamic, sheets that belong to their component.",
            ),
        )
        private val chinese: OverviewTexts = OverviewTexts(
            i18nLang = Langs.ZH_HANS,
            title = "概览",
            summary = "把 ANSI SGR 转义转成 HTML、JSON 或纯文本：围绕 anser 的 Kotlin/JS 封装。",
            whatHeading = "这个封装是什么",
            whatBody = "一个 npm 包对应一个模块：`ktjs-anser` 只把 anser 声明为 API 的东西映射成" +
                "编译器能检查的 Kotlin 类型。这个 demo 就是该模块的普通使用方——调用 `Anser.ansiToHtml`，" +
                "不碰任何全局对象。",
            startHeading = "从这里开始",
            startHint = "三页：转换器、映射表，以及两者背后的规矩。",
            cardSummaries = mapOf(
                "converter" to "封装存在的理由：ANSI 文本进，HTML 或 JSON 出，并把选项对象逐条跑一遍。",
                "api" to "封装映射了什么、哪些仍是上游的事——新模块照着切的那张表。",
                "conventions" to "库和这个项目都遵守的规矩：一个包一个模块、不用 dynamic、样式表属于它的组件。",
            ),
        )
        private val overviewTexts: Translations<OverviewTexts> = Translations(english, chinese)
        /** The class the cards are found by in tests; it carries no style of its own. */
        private val CARD_LINK: ClassName = ClassName("card-link")

        /**
         * What the index needs from the wrapper — two declarations, each one caused by the anchor rather than by
         * the card: a link paints its text like a link and does not pass a row's height on to its children. The
         * card itself is left exactly as the component draws itself.
         */
        private val CARD_SHEET: CSSStyleSheet = cssSheet {
            className(CARD_LINK).invoke {
                display = Display.flex
                color = Color("inherit")
                textDecorationLine = none
            }

            // The grid stretches the anchor to the tallest card of its row; inside a flex anchor the card grows
            // to that height, so the surfaces of one row line up whatever their summaries are.
            className(CARD_LINK).child(tag(VaadinTagName.card)).invoke {
                flexGrow = number(1.0)
            }
        }
    }
}
