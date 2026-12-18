package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsExpression

class CaretPositionProxy(value: JsExpression) : JsProxy(value) {

    val offset by proxy("offset")
    val offsetNode by proxy("offsetNode")

    val getClientRect by proxy("getClientRect")

    fun getClientRect(): DOMRectProxy {
        return DOMRectProxy((getClientRect)())
    }
}
