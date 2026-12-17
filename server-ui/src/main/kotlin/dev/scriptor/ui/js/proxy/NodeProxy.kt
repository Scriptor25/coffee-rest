package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsBoolean
import dev.scriptor.ui.js.JsCall
import dev.scriptor.ui.js.JsExpression
import dev.scriptor.ui.js.JsUndefined

open class NodeProxy(value: JsExpression) : EventTargetProxy(value) {

    val baseURI by proxy("baseURI")
    val childNodes by proxy("childNodes")
    val firstChild by proxy("firstChild")
    val isConnected by proxy("isConnected")
    val lastChild by proxy("lastChild")
    val nextSibling by proxy("nextSibling")
    val nodeName by proxy("nodeName")
    val nodeType by proxy("nodeType")
    var nodeValue by proxy("nodeValue")
    val ownerDocument by proxy("ownerDocument")
    val parentElement by proxy("parentElement")
    val parentNode by proxy("parentNode")
    val previousSibling by proxy("previousSibling")
    var textContent by proxy("textContent")

    val appendChild by proxy("appendChild")
    val cloneNode by proxy("cloneNode")
    val compareDocumentPosition by proxy("compareDocumentPosition")
    val contains by proxy("contains")
    val getRootNode by proxy("getRootNode")
    val hasChildNodes by proxy("hasChildNodes")
    val insertBefore by proxy("insertBefore")
    val isDefaultNamespace by proxy("isDefaultNamespace")
    val isEqualNode by proxy("isEqualNode")
    val isSameNode by proxy("isSameNode")
    val lookupNamespaceURI by proxy("lookupNamespaceURI")
    val lookupPrefix by proxy("lookupPrefix")
    val normalize by proxy("normalize")
    val removeChild by proxy("removeChild")
    val replaceChild by proxy("replaceChild")

    fun appendChild(child: JsExpression): JsCall {
        return (appendChild)(child)
    }

    fun cloneNode(deep: Boolean): JsCall {
        return (cloneNode)(JsBoolean(deep))
    }

    fun cloneNode(deep: JsExpression = JsUndefined): JsCall {
        return (cloneNode)(deep)
    }

    fun compareDocumentPosition(otherNode: JsExpression): JsCall {
        return (compareDocumentPosition)(otherNode)
    }

    fun contains(otherNode: JsExpression): JsCall {
        return (contains)(otherNode)
    }

    fun getRootNode(options: JsExpression = JsUndefined): JsCall {
        return (getRootNode)(options)
    }

    fun hasChildNodes(): JsCall {
        return (hasChildNodes)()
    }

    fun insertBefore(newNode: JsExpression, referenceNode: JsExpression): JsCall {
        return (insertBefore)(newNode, referenceNode)
    }

    fun isDefaultNamespace(namespaceURI: JsExpression): JsCall {
        return (isDefaultNamespace)(namespaceURI)
    }

    fun isEqualNode(otherNode: JsExpression): JsCall {
        return (isEqualNode)(otherNode)
    }

    fun isSameNode(otherNode: JsExpression): JsCall {
        return (isSameNode)(otherNode)
    }

    fun lookupNamespaceURI(prefix: JsExpression): JsCall {
        return (lookupNamespaceURI)(prefix)
    }

    fun lookupPrefix(namespace: JsExpression): JsCall {
        return (lookupPrefix)(namespace)
    }

    fun normalize(): JsCall {
        return (normalize)()
    }

    fun removeChild(child: JsExpression): JsCall {
        return (removeChild)(child)
    }

    fun replaceChild(newChild: JsExpression, oldChild: JsExpression): JsCall {
        return (replaceChild)(newChild, oldChild)
    }
}
