package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsCall
import dev.scriptor.ui.js.JsExpression

interface PromiseClassProxy {

    val all: JsExpression
    val allKeyed: JsExpression
    val allSettled: JsExpression
    val allSettledKeyed: JsExpression
    val any: JsExpression
    val race: JsExpression
    val reject: JsExpression
    val resolve: JsExpression
    val jsTry: JsExpression
    val withResolvers: JsExpression

    fun all(iterable: JsExpression): PromiseProxy {
        return PromiseProxy((all)(iterable))
    }

    fun allKeyed(jsObject: JsExpression): PromiseProxy {
        return PromiseProxy((allKeyed)(jsObject))
    }

    fun allSettled(iterable: JsExpression): PromiseProxy {
        return PromiseProxy((allSettled)(iterable))
    }

    fun allSettledKeyed(jsObject: JsExpression): PromiseProxy {
        return PromiseProxy((allSettledKeyed)(jsObject))
    }

    fun any(iterable: JsExpression): PromiseProxy {
        return PromiseProxy((any)(iterable))
    }

    fun race(iterable: JsExpression): PromiseProxy {
        return PromiseProxy((race)(iterable))
    }

    fun reject(reason: JsExpression): PromiseProxy {
        return PromiseProxy((reject)(reason))
    }

    fun resolve(value: JsExpression): PromiseProxy {
        return PromiseProxy((resolve)(value))
    }

    fun jsTry(func: JsExpression, vararg arg: JsExpression): PromiseProxy {
        return PromiseProxy((jsTry)(func, *arg))
    }

    fun withResolvers(): JsCall {
        return (withResolvers)()
    }
}
