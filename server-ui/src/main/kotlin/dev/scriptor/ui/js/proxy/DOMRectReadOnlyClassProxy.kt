package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsExpression
import dev.scriptor.ui.js.JsUndefined

interface DOMRectReadOnlyClassProxy {

    val fromRect: JsExpression

    fun fromRectReadOnly(rectangle: JsExpression = JsUndefined): DOMRectReadOnlyProxy {
        return DOMRectReadOnlyProxy((fromRect)(rectangle))
    }
}
