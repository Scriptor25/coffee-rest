package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsBoolean
import dev.scriptor.ui.js.JsCall
import dev.scriptor.ui.js.JsExpression
import dev.scriptor.ui.js.JsUndefined

class HTMLElementProxy(value: JsExpression) : ElementProxy(value) {

    var accessKey by proxy("accessKey")
    val accessKeyLabel by proxy("accessKeyLabel")
    val anchorElement by proxy("anchorElement")
    val attributeStyleMap by proxy("attributeStyleMap")
    var autocapitalize by proxy("autocapitalize")
    var autocorrect by proxy("autocorrect")
    var autofocus by proxy("autofocus")
    var containerTiming by proxy("containerTiming")
    var containerTimingIgnore by proxy("containerTimingIgnore")
    var contentEditable by proxy("contentEditable")
    val dataset by proxy("dataset")
    var dir by proxy("dir")
    var draggable by proxy("draggable")
    var editContext by proxy("editContext")
    var enterKeyHint by proxy("enterKeyHint")
    var hidden by proxy("hidden")
    var inert by proxy("inert")
    var innerText by proxy("innerText")
    var inputMode by proxy("inputMode")
    val isContentEditable by proxy("isContentEditable")
    var lang by proxy("lang")
    var nonce by proxy("nonce")
    val offsetHeight by proxy("offsetHeight")
    val offsetLeft by proxy("offsetLeft")
    val offsetParent by proxy("offsetParent")
    val offsetTop by proxy("offsetTop")
    val offsetWidth by proxy("offsetWidth")
    var outerText by proxy("outerText")
    var popover by proxy("popover")
    var spellcheck by proxy("spellcheck")
    val style by proxy("style")
    var tabIndex by proxy("tabIndex")
    var title by proxy("title")
    var translate by proxy("translate")
    var virtualKeyboardPolicy by proxy("virtualKeyboardPolicy")
    var writingSuggestions by proxy("writingSuggestions")

    val attachInternals by proxy("attachInternals")
    val blur by proxy("blur")
    val click by proxy("click")
    val focus by proxy("focus")
    val hidePopover by proxy("hidePopover")
    val showPopover by proxy("showPopover")
    val togglePopover by proxy("togglePopover")

    fun attachInternals(): JsCall {
        return (attachInternals)()
    }

    fun blur(): JsCall {
        return (blur)()
    }

    fun click(): JsCall {
        return (click)()
    }

    fun focus(options: JsExpression = JsUndefined): JsCall {
        return (focus)(options)
    }

    fun hidePopover(): JsCall {
        return (hidePopover)()
    }

    fun showPopover(options: JsExpression = JsUndefined): JsCall {
        return (showPopover)(options)
    }

    fun togglePopover(force: Boolean): JsCall {
        return (togglePopover)(JsBoolean(force))
    }

    fun togglePopover(options: JsExpression = JsUndefined): JsCall {
        return (togglePopover)(options)
    }
}
