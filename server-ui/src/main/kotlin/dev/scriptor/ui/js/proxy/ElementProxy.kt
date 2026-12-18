package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.*

open class ElementProxy(value: JsExpression) : NodeProxy(value) {

    val activeViewTransition by proxy("activeViewTransition")
    var ariaActiveDescendantElement by proxy("ariaActiveDescendantElement")
    var ariaAtomic by proxy("ariaAtomic")
    var ariaAutoComplete by proxy("ariaAutoComplete")
    var ariaBrailleLabel by proxy("ariaBrailleLabel")
    var ariaBrailleRoleDescription by proxy("ariaBrailleRoleDescription")
    var ariaBusy by proxy("ariaBusy")
    var ariaChecked by proxy("ariaChecked")
    var ariaColCount by proxy("ariaColCount")
    var ariaColIndex by proxy("ariaColIndex")
    var ariaColIndexText by proxy("ariaColIndexText")
    var ariaColSpan by proxy("ariaColSpan")
    var ariaControlsElements by proxy("ariaControlsElements")
    var ariaCurrent by proxy("ariaCurrent")
    var ariaDescribedByElements by proxy("ariaDescribedByElements")
    var ariaDescription by proxy("ariaDescription")
    var ariaDetailsElements by proxy("ariaDetailsElements")
    var ariaDisabled by proxy("ariaDisabled")
    var ariaErrorMessageElements by proxy("ariaErrorMessageElements")
    var ariaExpanded by proxy("ariaExpanded")
    var ariaFlowToElements by proxy("ariaFlowToElements")
    var ariaHasPopup by proxy("ariaHasPopup")
    var ariaHidden by proxy("ariaHidden")
    var ariaInvalid by proxy("ariaInvalid")
    var ariaKeyShortcuts by proxy("ariaKeyShortcuts")
    var ariaLabel by proxy("ariaLabel")
    var ariaLabelledByElements by proxy("ariaLabelledByElements")
    var ariaLevel by proxy("ariaLevel")
    var ariaLive by proxy("ariaLive")
    var ariaModal by proxy("ariaModal")
    var ariaMultiLine by proxy("ariaMultiLine")
    var ariaMultiSelectable by proxy("ariaMultiSelectable")
    var ariaOrientation by proxy("ariaOrientation")
    var ariaOwnsElements by proxy("ariaOwnsElements")
    var ariaPlaceholder by proxy("ariaPlaceholder")
    var ariaPosInSet by proxy("ariaPosInSet")
    var ariaPressed by proxy("ariaPressed")
    var ariaReadOnly by proxy("ariaReadOnly")
    var ariaRelevant by proxy("ariaRelevant")
    var ariaRequired by proxy("ariaRequired")
    var ariaRoleDescription by proxy("ariaRoleDescription")
    var ariaRowCount by proxy("ariaRowCount")
    var ariaRowIndex by proxy("ariaRowIndex")
    var ariaRowIndexText by proxy("ariaRowIndexText")
    var ariaRowSpan by proxy("ariaRowSpan")
    var ariaSelected by proxy("ariaSelected")
    var ariaSetSize by proxy("ariaSetSize")
    var ariaSort by proxy("ariaSort")
    var ariaValueMax by proxy("ariaValueMax")
    var ariaValueMin by proxy("ariaValueMin")
    var ariaValueNow by proxy("ariaValueNow")
    var ariaValueText by proxy("ariaValueText")
    val assignedSlot by proxy("assignedSlot")
    val attributes by proxy("attributes")
    val childElementCount by proxy("childElementCount")
    val children by proxy("children")
    val classList by proxy("classList")
    var className by proxy("className")
    val clientHeight by proxy("clientHeight")
    val clientLeft by proxy("clientLeft")
    val clientTop by proxy("clientTop")
    val clientWidth by proxy("clientWidth")
    val currentCSSZoom by proxy("currentCSSZoom")
    val customElementRegistry by proxy("customElementRegistry")
    var elementTiming by proxy("elementTiming")
    val firstElementChild by proxy("firstElementChild")
    var id by proxy("id")
    var innerHTML by proxy("innerHTML")
    val lastElementChild by proxy("lastElementChild")
    val localName by proxy("localName")
    val namespaceURI by proxy("namespaceURI")
    val nextElementSibling by proxy("nextElementSibling")
    var outerHTML by proxy("outerHTML")
    val part by proxy("part")
    val prefix by proxy("prefix")
    val previousElementSibling by proxy("previousElementSibling")
    var role by proxy("role")
    val scrollHeight by proxy("scrollHeight")
    var scrollLeft by proxy("scrollLeft")
    val scrollLeftMax by proxy("scrollLeftMax")
    var scrollTop by proxy("scrollTop")
    val scrollTopMax by proxy("scrollTopMax")
    val scrollWidth by proxy("scrollWidth")
    val shadowRoot by proxy("shadowRoot")
    var slot by proxy("slot")
    val tagName by proxy("tagName")

    val after by proxy("after")
    val afterHTML by proxy("afterHTML")
    val afterHTMLUnsafe by proxy("afterHTMLUnsafe")
    val animate by proxy("animate")
    val append by proxy("append")
    val appendHTML by proxy("appendHTML")
    val appendHTMLUnsafe by proxy("appendHTMLUnsafe")
    val ariaNotify by proxy("ariaNotify")
    val attachShadow by proxy("attachShadow")
    val before by proxy("before")
    val beforeHTML by proxy("beforeHTML")
    val beforeHTMLUnsafe by proxy("beforeHTMLUnsafe")
    val checkVisibility by proxy("checkVisibility")
    val closest by proxy("closest")
    val computedStyleMap by proxy("computedStyleMap")
    val getAnimations by proxy("getAnimations")
    val getAttribute by proxy("getAttribute")
    val getAttributeNames by proxy("getAttributeNames")
    val getAttributeNode by proxy("getAttributeNode")
    val getAttributeNodeNS by proxy("getAttributeNodeNS")
    val getAttributeNS by proxy("getAttributeNS")
    val getBoundingClientRect by proxy("getBoundingClientRect")
    val getClientRects by proxy("getClientRects")
    val getElementsByClassName by proxy("getElementsByClassName")
    val getElementsByTagName by proxy("getElementsByTagName")
    val getElementsByTagNameNS by proxy("getElementsByTagNameNS")
    val getHTML by proxy("getHTML")
    val hasAttribute by proxy("hasAttribute")
    val hasAttributeNS by proxy("hasAttributeNS")
    val hasAttributes by proxy("hasAttributes")
    val hasPointerCapture by proxy("hasPointerCapture")
    val insertAdjacentElement by proxy("insertAdjacentElement")
    val insertAdjacentHTML by proxy("insertAdjacentHTML")
    val insertAdjacentText by proxy("insertAdjacentText")
    val matches by proxy("matches")
    val moveBefore by proxy("moveBefore")
    val prepend by proxy("prepend")
    val prependHTML by proxy("prependHTML")
    val prependHTMLUnsafe by proxy("prependHTMLUnsafe")
    val pseudo by proxy("pseudo")
    val querySelector by proxy("querySelector")
    val querySelectorAll by proxy("querySelectorAll")
    val releasePointerCapture by proxy("releasePointerCapture")
    val remove by proxy("remove")
    val removeAttribute by proxy("removeAttribute")
    val removeAttributeNode by proxy("removeAttributeNode")
    val removeAttributeNS by proxy("removeAttributeNS")
    val replaceChildren by proxy("replaceChildren")
    val replaceWith by proxy("replaceWith")
    val replaceWithHTML by proxy("replaceWithHTML")
    val replaceWithHTMLUnsafe by proxy("replaceWithHTMLUnsafe")
    val requestFullscreen by proxy("requestFullscreen")
    val requestPointerLock by proxy("requestPointerLock")
    val scroll by proxy("scroll")
    val scrollBy by proxy("scrollBy")
    val scrollIntoView by proxy("scrollIntoView")
    val scrollIntoViewIfNeeded by proxy("scrollIntoViewIfNeeded")
    val scrollTo by proxy("scrollTo")
    val setAttribute by proxy("setAttribute")
    val setAttributeNode by proxy("setAttributeNode")
    val setAttributeNodeNS by proxy("setAttributeNodeNS")
    val setAttributeNS by proxy("setAttributeNS")
    val setCapture by proxy("setCapture")
    val setHTML by proxy("setHTML")
    val setHTMLUnsafe by proxy("setHTMLUnsafe")
    val setPointerCapture by proxy("setPointerCapture")
    val startViewTransition by proxy("startViewTransition")
    val toggleAttribute by proxy("toggleAttribute")

    fun after(vararg param: JsExpression): JsCall {
        return (after)(*param)
    }

    fun afterHTML(input: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (afterHTML)(input, options)
    }

    fun afterHTMLUnsafe(input: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (afterHTMLUnsafe)(input, options)
    }

    fun animate(keyframes: JsExpression, options: JsExpression): JsCall {
        return (animate)(keyframes, options)
    }

    fun append(vararg param: JsExpression): JsCall {
        return (append)(*param)
    }

    fun appendHTML(input: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (appendHTML)(input, options)
    }

    fun appendHTMLUnsafe(input: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (appendHTMLUnsafe)(input, options)
    }

    fun ariaNotify(announcement: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (ariaNotify)(announcement, options)
    }

    fun attachShadow(options: JsExpression): JsCall {
        return (attachShadow)(options)
    }

    fun before(vararg param: JsExpression): JsCall {
        return (before)(*param)
    }

    fun beforeHTML(input: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (beforeHTML)(input, options)
    }

    fun beforeHTMLUnsafe(input: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (beforeHTMLUnsafe)(input, options)
    }

    fun checkVisibility(options: JsExpression): JsCall {
        return (checkVisibility)(options)
    }

    fun closest(selectors: JsExpression): JsCall {
        return (closest)(selectors)
    }

    fun computedStyleMap(): JsCall {
        return (computedStyleMap)()
    }

    fun getAnimations(options: JsExpression = JsUndefined): JsCall {
        return (getAnimations)(options)
    }

    fun getAttribute(attrName: String): JsCall {
        return (getAttribute)(JsString(attrName))
    }

    fun getAttribute(attrName: JsExpression): JsCall {
        return (getAttribute)(attrName)
    }

    fun getAttributeNames(): JsCall {
        return (getAttributeNames)()
    }

    fun getAttributeNode(attrName: String): JsCall {
        return (getAttributeNode)(JsString(attrName))
    }

    fun getAttributeNode(attrName: JsExpression): JsCall {
        return (getAttributeNode)(attrName)
    }

    fun getAttributeNodeNS(namespace: JsExpression, localName: JsExpression): JsCall {
        return (getAttributeNodeNS)(namespace, localName)
    }

    fun getAttributeNS(namespace: JsExpression, localName: JsExpression): JsCall {
        return (getAttributeNS)(namespace, localName)
    }

    fun getBoundingClientRect(): JsCall {
        return (getBoundingClientRect)()
    }

    fun getClientRects(): JsCall {
        return (getClientRects)()
    }

    fun getElementsByClassName(names: String): JsCall {
        return (getElementsByClassName)(JsString(names))
    }

    fun getElementsByClassName(names: JsExpression): JsCall {
        return (getElementsByClassName)(names)
    }

    fun getElementsByTagName(tagName: String): JsCall {
        return (getElementsByTagName)(JsString(tagName))
    }

    fun getElementsByTagName(tagName: JsExpression): JsCall {
        return (getElementsByTagName)(tagName)
    }

    fun getElementsByTagNameNS(namespaceURI: JsExpression, localName: JsExpression): JsCall {
        return (getElementsByTagNameNS)(namespaceURI, localName)
    }

    fun getHTML(options: JsExpression): JsCall {
        return (getHTML)(options)
    }

    fun hasAttribute(name: JsExpression): JsCall {
        return (hasAttribute)(name)
    }

    fun hasAttributeNS(namespace: JsExpression, localName: JsExpression): JsCall {
        return (hasAttributeNS)(namespace, localName)
    }

    fun hasAttributes(): JsCall {
        return (hasAttributes)()
    }

    fun hasPointerCapture(pointerId: JsExpression): JsCall {
        return (hasPointerCapture)(pointerId)
    }

    fun insertAdjacentElement(position: JsExpression, element: JsExpression): JsCall {
        return (insertAdjacentElement)(position, element)
    }

    fun insertAdjacentHTML(position: JsExpression, input: JsExpression): JsCall {
        return (insertAdjacentHTML)(position, input)
    }

    fun insertAdjacentText(where: JsExpression, data: JsExpression): JsCall {
        return (insertAdjacentText)(where, data)
    }

    fun matches(selectors: JsExpression): JsCall {
        return (matches)(selectors)
    }

    fun moveBefore(movedNode: JsExpression, referenceNode: JsExpression): JsCall {
        return (moveBefore)(movedNode, referenceNode)
    }

    fun prepend(vararg param: JsExpression): JsCall {
        return (prepend)(*param)
    }

    fun prependHTML(input: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (prependHTML)(input, options)
    }

    fun prependHTMLUnsafe(input: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (prependHTMLUnsafe)(input, options)
    }

    fun pseudo(type: JsExpression): JsCall {
        return (pseudo)(type)
    }

    fun querySelector(selectors: String): JsCall {
        return (querySelector)(JsString(selectors))
    }

    fun querySelector(selectors: JsExpression): JsCall {
        return (querySelector)(selectors)
    }

    fun querySelectorAll(selectors: String): JsCall {
        return (querySelectorAll)(JsString(selectors))
    }

    fun querySelectorAll(selectors: JsExpression): JsCall {
        return (querySelectorAll)(selectors)
    }

    fun releasePointerCapture(pointerId: JsExpression): JsCall {
        return (releasePointerCapture)(pointerId)
    }

    fun remove(): JsCall {
        return (remove)()
    }

    fun removeAttribute(attrName: String): JsCall {
        return (removeAttribute)(JsString(attrName))
    }

    fun removeAttribute(attrName: JsExpression): JsCall {
        return (removeAttribute)(attrName)
    }

    fun removeAttributeNode(attributeNode: JsExpression): JsCall {
        return (removeAttributeNode)(attributeNode)
    }

    fun removeAttributeNS(namespace: JsExpression, attrName: JsExpression): JsCall {
        return (removeAttributeNS)(namespace, attrName)
    }

    fun replaceChildren(vararg param: JsExpression): JsCall {
        return (replaceChildren)(*param)
    }

    fun replaceWith(vararg param: JsExpression): JsCall {
        return (replaceWith)(*param)
    }

    fun replaceWithHTML(input: JsExpression, option: JsExpression = JsUndefined): JsCall {
        return (replaceWithHTML)(input, option)
    }

    fun replaceWithHTMLUnsafe(input: JsExpression, option: JsExpression = JsUndefined): JsCall {
        return (replaceWithHTMLUnsafe)(input, option)
    }

    fun requestFullscreen(options: JsExpression = JsUndefined): JsCall {
        return (requestFullscreen)(options)
    }

    fun requestPointerLock(options: JsExpression = JsUndefined): JsCall {
        return (requestPointerLock)(options)
    }

    fun scroll(xCoord: JsExpression, yCoord: JsExpression): JsCall {
        return (scroll)(xCoord, yCoord)
    }

    fun scroll(options: JsExpression): JsCall {
        return (scroll)(options)
    }

    fun scrollBy(xCoord: JsExpression, yCoord: JsExpression): JsCall {
        return (scrollBy)(xCoord, yCoord)
    }

    fun scrollBy(options: JsExpression): JsCall {
        return (scrollBy)(options)
    }

    fun scrollIntoView(alignToTop: Boolean): JsCall {
        return (scrollIntoView)(JsBoolean(alignToTop))
    }

    fun scrollIntoView(options: JsExpression = JsUndefined): JsCall {
        return (scrollIntoView)(options)
    }

    fun scrollIntoViewIfNeeded(centerIfNeeded: Boolean): JsCall {
        return (scrollIntoViewIfNeeded)(JsBoolean(centerIfNeeded))
    }

    fun scrollIntoViewIfNeeded(centerIfNeeded: JsExpression = JsUndefined): JsCall {
        return (scrollIntoViewIfNeeded)(centerIfNeeded)
    }

    fun scrollTo(xCoord: JsExpression, yCoord: JsExpression): JsCall {
        return (scrollTo)(xCoord, yCoord)
    }

    fun scrollTo(options: JsExpression): JsCall {
        return (scrollTo)(options)
    }

    fun setAttribute(qualifiedName: JsExpression, value: JsExpression): JsCall {
        return (setAttribute)(qualifiedName, value)
    }

    fun setAttributeNode(attribute: JsExpression): JsCall {
        return (setAttributeNode)(attribute)
    }

    fun setAttributeNodeNS(attributeNode: JsExpression): JsCall {
        return (setAttributeNodeNS)(attributeNode)
    }

    fun setAttributeNS(namespaceURI: JsExpression, qualifiedName: JsExpression, value: JsExpression): JsCall {
        return (setAttributeNS)(namespaceURI, qualifiedName, value)
    }

    fun setCapture(retargetToElement: JsExpression): JsCall {
        return (setCapture)(retargetToElement)
    }

    fun setHTML(input: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (setHTML)(input, options)
    }

    fun setHTMLUnsafe(input: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (setHTMLUnsafe)(input, options)
    }

    fun setPointerCapture(pointerId: JsExpression): JsCall {
        return (setPointerCapture)(pointerId)
    }

    fun startViewTransition(options: JsExpression = JsUndefined): JsCall {
        return (startViewTransition)(options)
    }

    fun toggleAttribute(name: String): JsCall {
        return (toggleAttribute)(JsString(name))
    }

    fun toggleAttribute(name: String, force: Boolean): JsCall {
        return (toggleAttribute)(JsString(name), JsBoolean(force))
    }

    fun toggleAttribute(name: JsExpression, force: JsExpression = JsUndefined): JsCall {
        return (toggleAttribute)(name, force)
    }
}
