package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsExpression
import dev.scriptor.ui.js.JsParameter
import dev.scriptor.ui.js.JsSymbol
import dev.scriptor.ui.js.JsUndefined
import dev.scriptor.ui.js.builder.JsFunctionBuilder

class PromiseProxy(value: JsExpression) : JsProxy(value), PromiseClassProxy {

    override val all by proxy("all")
    override val allKeyed by proxy("allKeyed")
    override val allSettled by proxy("allSettled")
    override val allSettledKeyed by proxy("allSettledKeyed")
    override val any by proxy("any")
    override val race by proxy("race")
    override val reject by proxy("reject")
    override val resolve by proxy("resolve")
    override val jsTry by proxy("try")
    override val withResolvers by proxy("withResolvers")

    val catch by proxy("catch")
    val finally by proxy("finally")
    val then by proxy("then")

    fun catch(async: Boolean = false, block: JsFunctionBuilder.(reason: JsSymbol) -> Unit): PromiseProxy {
        val onRejected = JsFunctionBuilder(
            async = async,
            parameters = listOf(JsParameter("reason")),
        )
            .apply { (reason) -> block(reason) }
            .build()

        return catch(onRejected)
    }

    fun catch(onRejected: JsExpression): PromiseProxy {
        return PromiseProxy((catch)(onRejected))
    }

    fun finally(async: Boolean = false, block: JsFunctionBuilder.() -> Unit): PromiseProxy {
        val onFinally = JsFunctionBuilder(
            async,
            null,
            listOf(),
        )
            .apply { block() }
            .build()

        return finally(onFinally)
    }

    fun finally(onFinally: JsExpression): PromiseProxy {
        return PromiseProxy((finally)(onFinally))
    }

    fun then(async: Boolean = false, block: JsFunctionBuilder.(value: JsSymbol) -> Unit): PromiseProxy {
        val onFulfilled = JsFunctionBuilder(
            async = async,
            parameters = listOf(JsParameter("value")),
        )
            .apply { (value) -> block(value) }
            .build()

        return then(onFulfilled)
    }

    fun then(
        async: Boolean = false,
        fulfilledBlock: JsFunctionBuilder.(value: JsSymbol) -> Unit,
        rejectedBlock: JsFunctionBuilder.(reason: JsSymbol) -> Unit,
    ): PromiseProxy {
        val onFulfilled = JsFunctionBuilder(
            async = async,
            parameters = listOf(JsParameter("value")),
        )
            .apply { (value) -> fulfilledBlock(value) }
            .build()

        val onRejected = JsFunctionBuilder(
            async = async,
            parameters = listOf(JsParameter("reason")),
        )
            .apply { (reason) -> rejectedBlock(reason) }
            .build()

        return then(onFulfilled, onRejected)
    }

    fun then(onFulfilled: JsExpression, onRejected: JsExpression = JsUndefined): PromiseProxy {
        return PromiseProxy((then)(onFulfilled, onRejected))
    }
}
