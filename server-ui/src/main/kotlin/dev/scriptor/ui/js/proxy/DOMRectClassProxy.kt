package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsExpression
import dev.scriptor.ui.js.JsUndefined

interface DOMRectClassProxy {

    val fromRect: JsExpression

    fun fromRect(rectangle: JsExpression = JsUndefined): DOMRectProxy {
        return DOMRectProxy((fromRect)(rectangle))
    }
}
