package com.houvven.cilicili.toolkit.format

import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.pow


class NumberFormat(private val locale: LocaleInfo) {

    fun simple(number: Number): String {
        val value = number.toDouble()
        if (value == 0.0) return "0"

        val isEastAsian = locale.language in listOf("zh", "ja")
        val absValue = abs(value)
        val sign = if (value < 0) "-" else ""
        val d = 1

        return if (isEastAsian) {
            when {
                absValue >= 1e12 -> formatUnit(sign, absValue / 1e12, d, "兆")
                absValue >= 1e8 -> formatUnit(sign, absValue / 1e8, d, "亿")
                absValue >= 1e4 -> formatUnit(sign, absValue / 1e4, d, "万")
                absValue >= 1e3 -> formatUnit(sign, absValue / 1e3, d, "千")
                else -> sign + trunc(absValue, d)
            }
        } else {
            val kilo = 1000.0
            val m = (log10(absValue) / 3).toInt()
            when (m) {
                0 -> sign + trunc(absValue, d)
                1 -> formatUnit(sign, absValue / kilo, d, "K")
                2 -> formatUnit(sign, absValue / kilo.pow(2), d, "M")
                3 -> formatUnit(sign, absValue / kilo.pow(3), d, "B")
                4 -> formatUnit(sign, absValue / kilo.pow(4), d, "T")
                5 -> formatUnit(sign, absValue / kilo.pow(5), d, "Q")
                else -> if (m > 5)
                    "$sign${trunc(absValue, 2)}E${m * 3}"
                else sign + trunc(absValue, d)
            }
        }
    }

    private fun formatUnit(sign: String, v: Double, d: Int, u: String) = sign + trunc(v, d) + u

    private fun trunc(v: Double, d: Int): String {
        val f = 10.0.pow(d)
        val t = floor(v * f) / f
        val s = t.toString()

        return if (d == 0) {
            s.substringBefore(".")
        } else {
            val parts = s.split(".")
            val intPart = parts[0]
            val fracPart = (parts.getOrElse(1) { "" } + "0".repeat(d)).take(d)
            if (fracPart.all { it == '0' }) intPart else "$intPart.$fracPart"
        }
    }

}
