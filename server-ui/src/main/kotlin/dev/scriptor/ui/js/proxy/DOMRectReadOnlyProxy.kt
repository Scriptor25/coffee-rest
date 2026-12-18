package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsCall
import dev.scriptor.ui.js.JsExpression

class DOMRectReadOnlyProxy(value: JsExpression) : JsProxy(value), DOMRectReadOnlyClassProxy {

    override val fromRect by proxy("fromRect")

    val bottom by proxy("bottom")
    val height by proxy("height")
    val left by proxy("left")
    val right by proxy("right")
    val top by proxy("top")
    val width by proxy("width")
    val x by proxy("x")
    val y by proxy("y")

    val toJSON by proxy("toJSON")

    fun toJSON(): JsCall {
        return (toJSON)()
    }
}
