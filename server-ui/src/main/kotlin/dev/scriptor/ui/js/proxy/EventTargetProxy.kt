package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.*

open class EventTargetProxy(value: JsExpression) : JsProxy(value) {

    val addEventListener by proxy("addEventListener")
    val dispatchEvent by proxy("dispatchEvent")
    val removeEventListener by proxy("removeEventListener")
    val htmlWhen by proxy("when")

    fun addEventListener(type: String, listener: JsExpression, useCapture: Boolean): JsCall {
        return (addEventListener)(JsString(type), listener, JsBoolean(useCapture))
    }

    fun addEventListener(type: String, listener: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (addEventListener)(JsString(type), listener, options)
    }

    fun addEventListener(type: JsExpression, listener: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (addEventListener)(type, listener, options)
    }

    fun dispatchEvent(event: JsExpression): JsCall {
        return (dispatchEvent)(event)
    }

    fun removeEventListener(type: String, listener: JsExpression, useCapture: Boolean): JsCall {
        return (removeEventListener)(JsString(type), listener, JsBoolean(useCapture))
    }

    fun removeEventListener(type: String, listener: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (removeEventListener)(JsString(type), listener, options)
    }

    fun removeEventListener(type: JsExpression, listener: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (removeEventListener)(type, listener, options)
    }

    fun htmlWhen(type: String, options: JsExpression = JsUndefined): JsCall {
        return (htmlWhen)(JsString(type), options)
    }

    fun htmlWhen(type: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (htmlWhen)(type, options)
    }
}
