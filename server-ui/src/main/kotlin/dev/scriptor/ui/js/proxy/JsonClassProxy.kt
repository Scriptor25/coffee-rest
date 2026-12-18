package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.*
import dev.scriptor.ui.js.builder.JsFunctionBuilder

class JsonClassProxy(value: JsExpression) : JsProxy(value) {

    val isRawJSON by proxy("isRawJSON")
    val parse by proxy("parse")
    val rawJSON by proxy("rawJSON")
    val stringify by proxy("stringify")

    fun isRawJSON(value: JsExpression): JsCall {
        return (isRawJSON)(value)
    }

    fun parse(
        text: JsExpression,
        reviver: JsExpression = JsUndefined,
    ): JsCall {
        return (parse)(text, reviver)
    }

    fun parse(
        text: JsExpression,
        reviver: JsFunctionBuilder.(key: JsSymbol, value: JsSymbol, context: JsSymbol) -> Unit,
    ): JsCall {
        val reviver = JsFunctionBuilder(
            async = false,
            parameters = listOf(
                JsParameter("key"),
                JsParameter("value"),
                JsParameter("context"),
            ),
        )
            .apply { (key, value, context) -> reviver(key, value, context) }
            .build()

        return (parse)(text, reviver)
    }

    fun rawJSON(string: JsExpression): JsCall {
        return (rawJSON)(string)
    }

    fun stringify(
        value: JsExpression,
        replacer: JsExpression = JsUndefined,
        space: JsExpression = JsUndefined,
    ): JsCall {
        return (stringify)(value)
    }
}
