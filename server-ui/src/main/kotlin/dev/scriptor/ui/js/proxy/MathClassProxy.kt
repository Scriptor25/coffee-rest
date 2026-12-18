package dev.scriptor.ui.js.proxy

import dev.scriptor.ui.js.JsCall
import dev.scriptor.ui.js.JsExpression

class MathClassProxy(value: JsExpression) : JsProxy(value) {

    val E by proxy("E")
    val LN2 by proxy("LN2")
    val LN10 by proxy("LN10")
    val LOG2E by proxy("LOG2E")
    val LOG10E by proxy("LOG10E")
    val PI by proxy("PI")
    val SQRT1_2 by proxy("SQRT1_2")
    val SQRT2 by proxy("SQRT2")

    val abs by proxy("abs")
    val acos by proxy("acos")
    val acosh by proxy("acosh")
    val asin by proxy("asin")
    val asinh by proxy("asinh")
    val atan by proxy("atan")
    val atan2 by proxy("atan2")
    val atanh by proxy("atanh")
    val cbrt by proxy("cbrt")
    val ceil by proxy("ceil")
    val clz32 by proxy("clz32")
    val cos by proxy("cos")
    val cosh by proxy("cosh")
    val jsExp by proxy("exp")
    val expm1 by proxy("expm1")
    val f16round by proxy("f16round")
    val floor by proxy("floor")
    val fround by proxy("fround")
    val hypot by proxy("hypot")
    val imul by proxy("imul")
    val log by proxy("log")
    val log1p by proxy("log1p")
    val log2 by proxy("log2")
    val log10 by proxy("log10")
    val max by proxy("max")
    val min by proxy("min")
    val pow by proxy("pow")
    val random by proxy("random")
    val round by proxy("round")
    val sign by proxy("sign")
    val sin by proxy("sin")
    val sinh by proxy("sinh")
    val sqrt by proxy("sqrt")
    val sumPrecise by proxy("sumPrecise")
    val tan by proxy("tan")
    val tanh by proxy("tanh")
    val trunc by proxy("trunc")

    fun abs(x: JsExpression): JsCall {
        return (abs)(x)
    }

    fun acos(x: JsExpression): JsCall {
        return (acos)(x)
    }

    fun acosh(x: JsExpression): JsCall {
        return (acosh)(x)
    }

    fun asin(x: JsExpression): JsCall {
        return (asin)(x)
    }

    fun asinh(x: JsExpression): JsCall {
        return (asinh)(x)
    }

    fun atan(x: JsExpression): JsCall {
        return (atan)(x)
    }

    fun atan2(y: JsExpression, x: JsExpression): JsCall {
        return (atan2)(y, x)
    }

    fun atanh(x: JsExpression): JsCall {
        return (atanh)(x)
    }

    fun cbrt(x: JsExpression): JsCall {
        return (cbrt)(x)
    }

    fun ceil(x: JsExpression): JsCall {
        return (ceil)(x)
    }

    fun clz32(x: JsExpression): JsCall {
        return (clz32)(x)
    }

    fun cos(x: JsExpression): JsCall {
        return (cos)(x)
    }

    fun cosh(x: JsExpression): JsCall {
        return (cosh)(x)
    }

    fun jsExp(x: JsExpression): JsCall {
        return (jsExp)(x)
    }

    fun expm1(x: JsExpression): JsCall {
        return (expm1)(x)
    }

    fun f16round(doubleFloat: JsExpression): JsCall {
        return (f16round)(doubleFloat)
    }

    fun floor(x: JsExpression): JsCall {
        return (floor)(x)
    }

    fun fround(doubleFloat: JsExpression): JsCall {
        return (fround)(doubleFloat)
    }

    fun hypot(vararg value: JsExpression): JsCall {
        return (hypot)(*value)
    }

    fun imul(a: JsExpression, b: JsExpression): JsCall {
        return (imul)(a, b)
    }

    fun log(x: JsExpression): JsCall {
        return (log)(x)
    }

    fun log1p(x: JsExpression): JsCall {
        return (log1p)(x)
    }

    fun log2(x: JsExpression): JsCall {
        return (log2)(x)
    }

    fun log10(x: JsExpression): JsCall {
        return (log10)(x)
    }

    fun max(vararg value: JsExpression): JsCall {
        return (max)(*value)
    }

    fun min(vararg value: JsExpression): JsCall {
        return (min)(*value)
    }

    fun pow(base: JsExpression, exponent: JsExpression): JsCall {
        return (pow)(base, exponent)
    }

    fun random(): JsCall {
        return (random)()
    }

    fun round(x: JsExpression): JsCall {
        return (round)(x)
    }

    fun sign(x: JsExpression): JsCall {
        return (sign)(x)
    }

    fun sin(x: JsExpression): JsCall {
        return (sin)(x)
    }

    fun sinh(x: JsExpression): JsCall {
        return (sinh)(x)
    }

    fun sqrt(x: JsExpression): JsCall {
        return (sqrt)(x)
    }

    fun sumPrecise(numbers: JsExpression): JsCall {
        return (sumPrecise)(numbers)
    }

    fun tan(x: JsExpression): JsCall {
        return (tan)(x)
    }

    fun tanh(x: JsExpression): JsCall {
        return (tanh)(x)
    }

    fun trunc(x: JsExpression): JsCall {
        return (trunc)(x)
    }
}
