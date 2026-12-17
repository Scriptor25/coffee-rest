package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsCall
import dev.scriptor.ui.js.JsExpression
import dev.scriptor.ui.js.JsString

class LocationProxy(value: JsExpression) : JsProxy(value) {

    val ancestorOrigins by proxy("ancestorOrigins")
    var hash by proxy("hash")
    var host by proxy("host")
    var hostname by proxy("hostname")
    var href by proxy("href")
    val origin by proxy("origin")
    var pathname by proxy("pathname")
    var port by proxy("port")
    var protocol by proxy("protocol")
    var search by proxy("search")

    val jsAssign by proxy("assign")
    val reload by proxy("reload")
    val replace by proxy("replace")
    val jsToString by proxy("toString")

    fun jsAssign(url: String): JsCall {
        return (jsAssign)(JsString(url))
    }

    fun jsAssign(url: JsExpression): JsCall {
        return (jsAssign)(url)
    }

    fun reload(): JsCall {
        return (reload)()
    }

    fun replace(url: String): JsCall {
        return (replace)(JsString(url))
    }

    fun replace(url: JsExpression): JsCall {
        return (replace)(url)
    }

    fun jsToString(): JsCall {
        return (jsToString)()
    }
}
