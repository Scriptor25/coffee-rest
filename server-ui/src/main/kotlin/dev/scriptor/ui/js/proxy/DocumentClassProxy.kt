package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsExpression
import dev.scriptor.ui.js.JsString
import dev.scriptor.ui.js.JsUndefined

interface DocumentClassProxy {

    val parseHTML: JsExpression
    val parseHTMLUnsafe: JsExpression

    fun parseHTML(input: String, options: JsExpression = JsUndefined): DocumentProxy {
        return DocumentProxy((parseHTML)(JsString(input), options))
    }

    fun parseHTML(input: JsExpression, options: JsExpression = JsUndefined): DocumentProxy {
        return DocumentProxy((parseHTML)(input, options))
    }

    fun parseHTMLUnsafe(input: String, options: JsExpression = JsUndefined): DocumentProxy {
        return DocumentProxy((parseHTMLUnsafe)(JsString(input), options))
    }

    fun parseHTMLUnsafe(input: JsExpression, options: JsExpression = JsUndefined): DocumentProxy {
        return DocumentProxy((parseHTMLUnsafe)(input, options))
    }
}
