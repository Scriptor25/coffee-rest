package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsExpression

class DOMRectProxy(value: JsExpression) : JsProxy(value), DOMRectClassProxy, DOMRectReadOnlyClassProxy {

    override val fromRect by proxy("fromRect")

    val height by proxy("height")
    val width by proxy("width")
    val x by proxy("x")
    val y by proxy("y")
}
