package dev.scriptor.ui.js

data class JsParameter(
    val name: String,
    val collect: Boolean = false,
) {

    fun toJsString(): String =
        "${if (collect) "..." else ""}$name"
}
