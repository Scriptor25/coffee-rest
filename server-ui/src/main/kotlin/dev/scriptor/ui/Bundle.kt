package dev.scriptor.ui

import dev.scriptor.ui.css.builder.CssNodesBuilder
import dev.scriptor.ui.dom.builder.WithBundle
import dev.scriptor.ui.html.builder.HtmlDocumentBuilder
import dev.scriptor.ui.js.JsExpression
import dev.scriptor.ui.js.builder.JsNodesBuilder
import dev.scriptor.ui.js.proxy.ElementProxy
import kotlin.reflect.KClass

class ElementRef<T : ElementProxy> internal constructor(
    val id: String,
    val expression: JsExpression,
)

class Bundle internal constructor() {

    private var nextId = 0L

    fun allocateId(): String {
        val id = nextId++
        return "$id"
    }

    private val initialized = mutableSetOf<KClass<out Component>>()

    fun initialize(component: Component) {
        if (component::class in initialized) {
            return
        }

        initialized.add(component::class)

        style.nodes += component.style()
        script.nodes += component.script()
    }

    val document = HtmlDocumentBuilder()
    val script = JsNodesBuilder()
    val style = CssNodesBuilder()

    fun html(block: WithBundle<HtmlDocumentBuilder>) {
        document.block()
    }

    fun script(block: WithBundle<JsNodesBuilder>) {
        script.block()
    }

    fun style(block: WithBundle<CssNodesBuilder>) {
        style.block()
    }

    fun ref()

    override fun toString(): String = document.build().toXmlString()
}

fun bundle(block: Bundle.() -> Unit): Bundle {
    return Bundle().apply(block)
}
