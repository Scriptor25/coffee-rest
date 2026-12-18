package dev.scriptor.ui.js.builder

import dev.scriptor.ui.js.JsBlock
import dev.scriptor.ui.js.JsFunction
import dev.scriptor.ui.js.JsParameter
import dev.scriptor.ui.js.JsSymbol

class JsFunctionBuilder(
    val async: Boolean = false,
    val name: String? = null,
    val parameters: List<JsParameter> = emptyList(),
) : JsNodeBuilder<JsFunction>() {

    override fun build(): JsFunction {
        return JsFunction(
            async,
            name,
            parameters,
            JsBlock(nodes),
        )
    }

    fun apply(block: JsFunctionBuilder.(parameters: Array<JsSymbol>) -> Unit): JsFunctionBuilder {
        block(parameters.map { JsSymbol(it.name) }.toTypedArray())
        return this
    }

    fun apply(block: JsFunctionBuilder.(self: JsSymbol, parameters: Array<JsSymbol>) -> Unit): JsFunctionBuilder {
        requireNotNull(name)
        block(JsSymbol(name), parameters.map { JsSymbol(it.name) }.toTypedArray())
        return this
    }

    operator fun get(index: Int): JsSymbol {
        return JsSymbol(parameters[index].name)
    }
}
