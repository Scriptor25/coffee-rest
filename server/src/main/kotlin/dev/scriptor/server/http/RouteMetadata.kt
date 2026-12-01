package dev.scriptor.server.http

import dev.scriptor.server.Parameter
import dev.scriptor.server.security.SecurityPolicy
import kotlin.reflect.KType

data class RouteMetadata(
    val method: Method,
    val pathname: Pathname,
    val accept: String?,
    val result: String?,
    val security: SecurityPolicy,
    val parameters: List<Parameter>,
    val returns: KType,
    val callee: (Map<Int, Any?>) -> Any?,
) : Comparable<RouteMetadata> {

    override fun compareTo(other: RouteMetadata): Int {
        return pathname.compareTo(other.pathname)
    }

    override fun toString(): String {
        return "$method $pathname : $accept -> $result"
    }
}