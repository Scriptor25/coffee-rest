package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.*
import dev.scriptor.ui.js.builder.JsFunctionBuilder

class DocumentProxy(value: JsExpression) : NodeProxy(value), DocumentClassProxy {

    override val parseHTML by proxy("parseHTML")
    override val parseHTMLUnsafe by proxy("parseHTMLUnsafe")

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

    val adoptNode by proxy("adoptNode")
    val append by proxy("append")
    val ariaNotify by proxy("ariaNotify")
    val browsingTopics by proxy("browsingTopics")
    val caretPositionFromPoint by proxy("caretPositionFromPoint")
    val caretRangeFromPoint by proxy("caretRangeFromPoint")
    val clear by proxy("clear")
    val close by proxy("close")
    val createAttribute by proxy("createAttribute")
    val createAttributeNS by proxy("createAttributeNS")
    val createCDATASection by proxy("createCDATASection")
    val createComment by proxy("createComment")
    val createDocumentFragment by proxy("createDocumentFragment")
    val createElement by proxy("createElement")
    val createElementNS by proxy("createElementNS")
    val createEvent by proxy("createEvent")
    val createExpression by proxy("createExpression")
    val createNodeIterator by proxy("createNodeIterator")
    val createNSResolver by proxy("createNSResolver")
    val createProcessingInstruction by proxy("createProcessingInstruction")
    val createRange by proxy("createRange")
    val createTextNode by proxy("createTextNode")
    val createTouch by proxy("createTouch")
    val createTouchList by proxy("createTouchList")
    val createTreeWalker by proxy("createTreeWalker")
    val elementFromPoint by proxy("elementFromPoint")
    val elementsFromPoint by proxy("elementsFromPoint")
    val enableStyleSheetsForSet by proxy("enableStyleSheetsForSet")
    val evaluate by proxy("evaluate")
    val execCommand by proxy("execCommand")
    val exitFullscreen by proxy("exitFullscreen")
    val exitPictureInPicture by proxy("exitPictureInPicture")
    val exitPointerLock by proxy("exitPointerLock")
    val getAnimations by proxy("getAnimations")
    val getElementById by proxy("getElementById")
    val getElementsByClassName by proxy("getElementsByClassName")
    val getElementsByName by proxy("getElementsByName")
    val getElementsByTagName by proxy("getElementsByTagName")
    val getElementsByTagNameNS by proxy("getElementsByTagNameNS")
    val getSelection by proxy("getSelection")
    val hasFocus by proxy("hasFocus")
    val hasPrivateToken by proxy("hasPrivateToken")
    val hasRedemptionRecord by proxy("hasRedemptionRecord")
    val hasStorageAccess by proxy("hasStorageAccess")
    val hasUnpartitionedCookieAccess by proxy("hasUnpartitionedCookieAccess")
    val importNode by proxy("importNode")
    val moveBefore by proxy("moveBefore")
    val mozSetImageElement by proxy("mozSetImageElement")
    val open by proxy("open")
    val prepend by proxy("prepend")
    val queryCommandEnabled by proxy("queryCommandEnabled")
    val queryCommandState by proxy("queryCommandState")
    val queryCommandSupported by proxy("queryCommandSupported")
    val querySelector by proxy("querySelector")
    val querySelectorAll by proxy("querySelectorAll")
    val releaseCapture by proxy("releaseCapture")
    val replaceChildren by proxy("replaceChildren")
    val requestStorageAccess by proxy("requestStorageAccess")
    val requestStorageAccessFor by proxy("requestStorageAccessFor")
    val startViewTransition by proxy("startViewTransition")
    val write by proxy("write")
    val writeln by proxy("writeln")

    fun adoptNode(externalNode: JsExpression): NodeProxy {
        return NodeProxy((adoptNode)(externalNode))
    }

    fun append(vararg param: JsExpression): JsCall {
        return (append)(*param)
    }

    fun ariaNotify(announcement: String, options: JsExpression = JsUndefined): JsCall {
        return (ariaNotify)(JsString(announcement), options)
    }

    fun ariaNotify(announcement: JsExpression, options: JsExpression = JsUndefined): JsCall {
        return (ariaNotify)(announcement, options)
    }

    fun browsingTopics(options: JsExpression = JsUndefined): PromiseProxy {
        return PromiseProxy((browsingTopics)(options))
    }

    fun caretPositionFromPoint(
        x: JsExpression,
        y: JsExpression,
        options: JsExpression = JsUndefined,
    ): CaretPositionProxy {
        return CaretPositionProxy((caretPositionFromPoint)(x, y, options))
    }

    fun caretRangeFromPoint(x: JsExpression, y: JsExpression): JsCall {
        return (caretRangeFromPoint)(x, y)
    }

    fun clear(): JsCall {
        return (clear)()
    }

    fun close(): JsCall {
        return (close)()
    }

    fun createAttribute(localName: String): JsCall {
        return (createAttribute)(JsString(localName))
    }

    fun createAttribute(localName: JsExpression): JsCall {
        return (createAttribute)(localName)
    }

    fun createAttributeNS(namespaceURI: JsExpression, qualifiedName: JsExpression): JsCall {
        return (createAttributeNS)(namespaceURI, qualifiedName)
    }

    fun createCDATASection(data: String): JsCall {
        return (createCDATASection)(JsString(data))
    }

    fun createCDATASection(data: JsExpression): JsCall {
        return (createCDATASection)(data)
    }

    fun createComment(data: String): JsCall {
        return (createComment)(JsString(data))
    }

    fun createComment(data: JsExpression): JsCall {
        return (createComment)(data)
    }

    fun createDocumentFragment(): JsCall {
        return (createDocumentFragment)()
    }

    fun createElement(localName: String, options: JsExpression = JsUndefined): ElementProxy {
        return ElementProxy((createElement)(JsString(localName), options))
    }

    fun createElement(localName: JsExpression, options: JsExpression = JsUndefined): ElementProxy {
        return ElementProxy((createElement)(localName, options))
    }

    fun createElementNS(
        namespaceURI: JsExpression,
        qualifiedName: JsExpression,
        options: JsExpression = JsUndefined,
    ): ElementProxy {
        return ElementProxy((createElementNS)(namespaceURI, qualifiedName, options))
    }

    fun createEvent(type: String): JsCall {
        return (createEvent)(JsString(type))
    }

    fun createEvent(type: JsExpression): JsCall {
        return (createEvent)(type)
    }

    fun createExpression(xpathText: JsExpression, namespaceURLMapper: JsExpression): JsCall {
        return (createExpression)(xpathText, namespaceURLMapper)
    }

    fun createNodeIterator(
        root: JsExpression,
        whatToShow: JsExpression = JsUndefined,
        filter: JsExpression = JsUndefined,
    ): JsCall {
        return (createNodeIterator)(root, whatToShow, filter)
    }

    fun createNSResolver(nodeResolver: JsExpression): NodeProxy {
        return NodeProxy((createNSResolver)(nodeResolver))
    }

    fun createProcessingInstruction(target: String, data: String): JsCall {
        return (createProcessingInstruction)(JsString(target), JsString(data))
    }

    fun createProcessingInstruction(target: JsExpression, data: JsExpression): JsCall {
        return (createProcessingInstruction)(target, data)
    }

    fun createRange(): JsCall {
        return (createRange)()
    }

    fun createTextNode(data: String): JsCall {
        return (createTextNode)(JsString(data))
    }

    fun createTextNode(data: JsExpression): JsCall {
        return (createTextNode)(data)
    }

    fun createTouch(
        view: JsExpression,
        target: JsExpression,
        identifier: JsExpression,
        pageX: JsExpression,
        pageY: JsExpression,
        screenX: JsExpression,
        screenY: JsExpression,
    ): JsCall {
        return (createTouch)(view, target, identifier, pageX, pageY, screenX, screenY)
    }

    fun createTouchList(vararg touch: JsExpression): JsCall {
        return (createTouchList)(*touch)
    }

    fun createTreeWalker(root: JsExpression, whatToShow: JsExpression, filter: JsExpression): JsCall {
        return (createTreeWalker)(root, whatToShow, filter)
    }

    fun elementFromPoint(x: JsExpression, y: JsExpression): ElementProxy {
        return ElementProxy((elementFromPoint)(x, y))
    }

    fun elementsFromPoint(x: JsExpression, y: JsExpression): JsCall {
        return (elementsFromPoint)(x, y)
    }

    fun enableStyleSheetsForSet(name: JsExpression): JsCall {
        return (enableStyleSheetsForSet)(name)
    }

    fun evaluate(
        xpathExpression: JsExpression,
        contextNode: JsExpression,
        namespaceResolver: JsExpression,
        resultType: JsExpression,
        result: JsExpression,
    ): JsCall {
        return (evaluate)(xpathExpression, contextNode, namespaceResolver, resultType, result)
    }

    fun execCommand(commandName: JsExpression, showDefaultUI: JsExpression, valueArgument: JsExpression): JsCall {
        return (execCommand)(commandName, showDefaultUI, valueArgument)
    }

    fun exitFullscreen(): PromiseProxy {
        return PromiseProxy((exitFullscreen)())
    }

    fun exitPictureInPicture(): PromiseProxy {
        return PromiseProxy((exitPictureInPicture)())
    }

    fun exitPointerLock(): JsCall {
        return (exitPointerLock)()
    }

    fun getAnimations(): JsCall {
        return (getAnimations)()
    }

    fun getElementById(id: String): ElementProxy {
        return ElementProxy((getElementById)(JsString(id)))
    }

    fun getElementById(id: JsExpression): ElementProxy {
        return ElementProxy((getElementById)(id))
    }

    fun getElementsByClassName(names: String): JsCall {
        return (getElementsByClassName)(JsString(names))
    }

    fun getElementsByClassName(names: JsExpression): JsCall {
        return (getElementsByClassName)(names)
    }

    fun getElementsByName(name: String): JsCall {
        return (getElementsByName)(JsString(name))
    }

    fun getElementsByName(name: JsExpression): JsCall {
        return (getElementsByName)(name)
    }

    fun getElementsByTagName(name: String): JsCall {
        return (getElementsByTagName)(JsString(name))
    }

    fun getElementsByTagName(name: JsExpression): JsCall {
        return (getElementsByTagName)(name)
    }

    fun getElementsByTagNameNS(namespace: JsExpression, name: JsExpression): JsCall {
        return (getElementsByTagNameNS)(namespace, name)
    }

    fun getSelection(): JsCall {
        return (getSelection)()
    }

    fun hasFocus(): JsCall {
        return (hasFocus)()
    }

    fun hasPrivateToken(issuer: String): PromiseProxy {
        return PromiseProxy((hasPrivateToken)(JsString(issuer)))
    }

    fun hasPrivateToken(issuer: JsExpression): PromiseProxy {
        return PromiseProxy((hasPrivateToken)(issuer))
    }

    fun hasRedemptionRecord(issuer: String): PromiseProxy {
        return PromiseProxy((hasRedemptionRecord)(JsString(issuer)))
    }

    fun hasRedemptionRecord(issuer: JsExpression): PromiseProxy {
        return PromiseProxy((hasRedemptionRecord)(issuer))
    }

    fun hasStorageAccess(): PromiseProxy {
        return PromiseProxy((hasStorageAccess)())
    }

    fun hasUnpartitionedCookieAccess(): PromiseProxy {
        return PromiseProxy((hasUnpartitionedCookieAccess)())
    }

    fun importNode(externalNode: JsExpression, deep: Boolean): NodeProxy {
        return NodeProxy((importNode)(externalNode, JsBoolean(deep)))
    }

    fun importNode(externalNode: JsExpression, deep: JsExpression = JsUndefined): NodeProxy {
        return NodeProxy((importNode)(externalNode, deep))
    }

    fun moveBefore(movedNode: JsExpression, referenceNode: JsExpression): JsCall {
        return (moveBefore)(movedNode, referenceNode)
    }

    fun mozSetImageElement(imageElementId: JsExpression, imageElement: JsExpression): JsCall {
        return (mozSetImageElement)(imageElementId, imageElement)
    }

    fun open(): DocumentProxy {
        return DocumentProxy((open)())
    }

    fun prepend(vararg param: JsExpression): JsCall {
        return (prepend)(*param)
    }

    fun queryCommandEnabled(command: String): JsCall {
        return (queryCommandEnabled)(JsString(command))
    }

    fun queryCommandEnabled(command: JsExpression): JsCall {
        return (queryCommandEnabled)(command)
    }

    fun queryCommandState(command: String): JsCall {
        return (queryCommandState)(JsString(command))
    }

    fun queryCommandState(command: JsExpression): JsCall {
        return (queryCommandState)(command)
    }

    fun queryCommandSupported(command: String): JsCall {
        return (queryCommandSupported)(JsString(command))
    }

    fun queryCommandSupported(command: JsExpression): JsCall {
        return (queryCommandSupported)(command)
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

    fun releaseCapture(): JsCall {
        return (releaseCapture)()
    }

    fun replaceChildren(vararg param: JsExpression): JsCall {
        return (replaceChildren)(*param)
    }

    fun requestStorageAccess(types: JsExpression = JsUndefined): PromiseProxy {
        return PromiseProxy((requestStorageAccess)(types))
    }

    fun requestStorageAccessFor(requestedOrigin: String): PromiseProxy {
        return PromiseProxy((requestStorageAccessFor)(JsString(requestedOrigin)))
    }

    fun requestStorageAccessFor(requestedOrigin: JsExpression): PromiseProxy {
        return PromiseProxy((requestStorageAccessFor)(requestedOrigin))
    }

    fun startViewTransition(updateCallbackBlock: JsFunctionBuilder.() -> Unit): JsCall {
        val updateCallback = JsFunctionBuilder(
            async = true,
        )
            .apply { updateCallbackBlock() }
            .build()

        return (startViewTransition)(updateCallback)
    }

    fun startViewTransition(options: JsExpression = JsUndefined): JsCall {
        return (startViewTransition)(options)
    }

    fun write(vararg markup: JsExpression): JsCall {
        return (write)(*markup)
    }

    fun writeln(vararg markup: JsExpression): JsCall {
        return (writeln)(*markup)
    }
}
