package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsCall
import dev.scriptor.ui.js.JsExpression
import dev.scriptor.ui.js.JsString

class DocumentProxy(value: JsExpression) : EventTargetProxy(value) {

    val activeElement by proxy("activeElement")
    val activeViewTransition by proxy("activeViewTransition")
    var adoptedStyleSheets by proxy("adoptedStyleSheets")
    var alinkColor by proxy("alinkColor")
    val all by proxy("all")
    val anchors by proxy("anchors")
    val applets by proxy("applets")
    var bgColor by proxy("bgColor")
    var body by proxy("body", ::ElementProxy, JsProxy::value)
    val characterSet by proxy("characterSet")
    val childElementCount by proxy("childElementCount")
    val children by proxy("children")
    val compatMode by proxy("compatMode")
    val contentType by proxy("contentType")
    var cookie by proxy("cookie")
    val currentScript by proxy("currentScript")
    val customElementRegistry by proxy("customElementRegistry")
    val defaultView by proxy("defaultView")
    var designMode by proxy("designMode")
    var dir by proxy("dir")
    val doctype by proxy("doctype")
    val documentElement by proxy("documentElement", ::ElementProxy)
    val documentURI by proxy("documentURI")
    var domain by proxy("domain")
    val embeds by proxy("embeds")
    val featurePolicy by proxy("featurePolicy")
    var fgColor by proxy("fgColor")
    val firstElementChild by proxy("firstElementChild")
    val fonts by proxy("fonts")
    val forms by proxy("forms")
    val fragmentDirective by proxy("fragmentDirective")
    val fullscreen by proxy("fullscreen")
    val fullscreenElement by proxy("fullscreenElement")
    val fullscreenEnabled by proxy("fullscreenEnabled")
    val head by proxy("head")
    val hidden by proxy("hidden")
    val images by proxy("images")
    val implementation by proxy("implementation")
    val lastElementChild by proxy("lastElementChild")
    val lastModified by proxy("lastModified")
    val lastStyleSheetSet by proxy("lastStyleSheetSet")
    var linkColor by proxy("linkColor")
    val links by proxy("links")
    val location by proxy("location")
    val pictureInPictureElement by proxy("pictureInPictureElement")
    val pictureInPictureEnabled by proxy("pictureInPictureEnabled")
    val plugins by proxy("plugins")
    val pointerLockElement by proxy("pointerLockElement")
    val preferredStyleSheetSet by proxy("preferredStyleSheetSet")
    val prerendering by proxy("prerendering")
    val readyState by proxy("readyState")
    val referrer by proxy("referrer")
    val rootElement by proxy("rootElement")
    val scripts by proxy("scripts")
    val scrollingElement by proxy("scrollingElement")
    var selectedStyleSheetSet by proxy("selectedStyleSheetSet")
    val styleSheets by proxy("styleSheets")
    val styleSheetSets by proxy("styleSheetSets")
    val timeline by proxy("timeline")
    var title by proxy("title")
    val url by proxy("URL")
    val visibilityState by proxy("visibilityState")
    var vlinkColor by proxy("vlinkColor")
    val xmlEncoding by proxy("xmlEncoding")
    val xmlVersion by proxy("xmlVersion")

    val getElementById by proxy("getElementById")
    val querySelector by proxy("querySelector")
    val querySelectorAll by proxy("querySelectorAll")

    fun getElementById(id: String): ElementProxy {
        return ElementProxy((getElementById)(JsString(id)))
    }

    fun getElementById(id: JsExpression): ElementProxy {
        return ElementProxy((getElementById)(id))
    }

    fun querySelector(selectors: String): ElementProxy {
        return ElementProxy((querySelector)(JsString(selectors)))
    }

    fun querySelector(selectors: JsExpression): ElementProxy {
        return ElementProxy((querySelector)(selectors))
    }

    fun querySelectorAll(selectors: String): JsCall {
        return (querySelectorAll)(JsString(selectors))
    }

    fun querySelectorAll(selectors: JsExpression): JsCall {
        return (querySelectorAll)(selectors)
    }
}
