package dev.scriptor.server

import dev.scriptor.server.converter.AnyConverterFn
import dev.scriptor.server.converter.Conversion
import dev.scriptor.server.converter.ConversionStep
import dev.scriptor.server.converter.ConverterFn
import kotlin.reflect.KClass
import kotlin.reflect.KType
import kotlin.reflect.full.isSubtypeOf
import kotlin.reflect.full.starProjectedType
import kotlin.reflect.safeCast
import kotlin.reflect.typeOf

class Provider {

    private val converters = mutableMapOf<Pair<KType, KType>, AnyConverterFn>()
    private val conversions = mutableMapOf<Pair<KType, KType>, Conversion?>()
    private val contexts = mutableMapOf<KType, Any>()
    private val named = mutableMapOf<String, Any?>()

    private fun hasConversion(key: Pair<KType, KType>): Boolean {
        return getConversion(key) != null
    }

    private fun getConversion(key: Pair<KType, KType>): AnyConverterFn? {
        if (key in conversions) {
            when (val convert = conversions[key]) {
                null -> return null
                else -> return { convert(it) }
            }
        }

        data class Node(
            val type: KType,
            val path: List<ConversionStep>,
        )

        val queue = ArrayDeque<Node>()
        val visited = mutableSetOf<KType>()

        queue.add(Node(key.first, emptyList()))

        while (queue.isNotEmpty()) {

            val current = queue.removeFirst()

            if (!visited.add(current.type)) continue

            if (current.type.isSubtypeOf(key.second)) {
                val convert = Conversion(current.path)
                conversions[key] = convert
                return { convert(it) }
            }

            val edges = converters.filter { current.type.isSubtypeOf(it.key.first) }

            for ((key, value) in edges) {
                queue += Node(
                    key.second,
                    current.path + ConversionStep(
                        current.type,
                        key.second,
                        value,
                    )
                )
            }
        }

        conversions[key] = null
        return null
    }

    operator fun set(key: Pair<KType, KType>, value: AnyConverterFn) {
        converters[key] = value
        conversions.clear()
    }

    operator fun set(key: KType, value: Any) {
        contexts[key] = value
    }

    operator fun set(key: KClass<*>, value: Any) {
        val type = key.starProjectedType

        set(type, value)
    }

    operator fun set(key: String, value: Any?) {
        named[key] = value
    }

    operator fun contains(key: Pair<KType, KType>): Boolean {
        return hasConversion(key)
    }

    operator fun contains(key: KType): Boolean {
        return contexts.any { it.key.isSubtypeOf(key) }
    }

    operator fun contains(key: String): Boolean {
        return key in named
    }

    operator fun get(key: Pair<KType, KType>): AnyConverterFn? {
        return getConversion(key)
    }

    operator fun <T : Any> get(key: KType, klass: KClass<T>): T? {
        val value = contexts
            .filter { it.key.isSubtypeOf(key) }
            .values
            .firstOrNull()
        return klass.safeCast(value)
    }

    operator fun <T : Any> get(key: String, klass: KClass<T>): T? {
        val value = named[key]
        return klass.safeCast(value)
    }

    inline fun <reified S, reified D> set(noinline value: ConverterFn<S, D>) {
        val src = typeOf<S>()
        val dst = typeOf<D>()

        set(src to dst, value as AnyConverterFn)
    }

    inline fun <reified T : Any> set(value: T) {
        val type = typeOf<T>()

        set(type, value)
    }

    inline fun <reified T> contains(): Boolean {
        val type = typeOf<T>()

        return contains(type)
    }

    inline fun <reified T : Any> get(): T? {
        val key = typeOf<T>()

        return get(key, T::class)
    }

    inline operator fun <reified T : Any> get(key: String): T? {
        return get(key, T::class)
    }

    inline operator fun <reified S, reified D> invoke(value: S): D {
        val src = typeOf<S>()
        val dst = typeOf<D>()

        val convert = get(src to dst)
            ?: error("no conversion path from $src to $dst")

        return convert(value) as D
    }
}
