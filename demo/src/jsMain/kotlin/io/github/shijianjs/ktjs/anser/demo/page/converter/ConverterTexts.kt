package io.github.shijianjs.ktjs.anser.demo.page.converter

import io.github.shijianjs.ktjs.dom.i18n.Lang
import io.github.shijianjs.ktjs.dom.i18n.Localized

/** Every string this page shows, in one language. */
internal class ConverterTexts(
    override val i18nLang: Lang,
    val title: String,
    val summary: String,
    val demoHeading: String,
    val demoHint: String,
    val inputLabel: String,
    val useClassesLabel: String,
    val convertLabel: String,
    val resetLabel: String,
    val previewHeading: String,
    val sourceHeading: String,
    val entriesPrefix: String,
    val plainPrefix: String,
) : Localized
