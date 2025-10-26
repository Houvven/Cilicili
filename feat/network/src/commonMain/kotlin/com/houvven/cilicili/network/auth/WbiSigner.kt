package com.houvven.cilicili.network.auth

import com.diamondedge.logging.logging
import com.houvven.cilicili.generated.WbiAuthUrls
import com.houvven.cilicili.network.api.createLoginInfoApi
import com.houvven.cilicili.network.createKtorfit
import com.houvven.cilicili.network.model.NavUserInfo
import com.russhwolf.settings.ExperimentalSettingsApi
import com.russhwolf.settings.serialization.decodeValueOrNull
import com.russhwolf.settings.serialization.encodeValue
import com.russhwolf.settings.set
import dev.whyoleg.cryptography.CryptographyProvider
import dev.whyoleg.cryptography.DelicateCryptographyApi
import dev.whyoleg.cryptography.algorithms.MD5
import io.ktor.http.ParametersBuilder
import io.ktor.http.encodeURLParameter
import io.ktor.utils.io.core.toByteArray
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.plus
import kotlinx.datetime.toLocalDateTime
import kotlinx.serialization.ExperimentalSerializationApi
import settingsFactory
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

object WbiSigner {

    private const val WBI_IMG_KEY = "wbi_img"
    private const val WBI_IMG_EXPIRE_KEY = "wbi_image_expire"

    private val mixinKeyEncTab = intArrayOf(
        46, 47, 18, 2, 53, 8, 23, 32, 15, 50, 10, 31, 58, 3, 45, 35,
        27, 43, 5, 49, 33, 9, 42, 19, 29, 28, 14, 39, 12, 38, 41, 13,
        37, 48, 7, 16, 24, 55, 40, 61, 26, 17, 0, 1, 60, 51, 30, 4,
        22, 25, 54, 21, 56, 59, 6, 63, 57, 62, 11, 36, 20, 34, 44, 52
    )

    private val log by lazy { logging() }

    private val loginInfoApi by lazy { createKtorfit().createLoginInfoApi() }

    private val settings by lazy { settingsFactory.create("network_wbi") }

    private fun getMixinKey(imgKey: String, subKey: String): String {
        val s = imgKey + subKey
        return buildString {
            repeat(32) {
                append(s[mixinKeyEncTab[it]])
            }
        }
    }

    @OptIn(DelicateCryptographyApi::class, ExperimentalTime::class)
    fun sign(imgKey: String, subKey: String, params: ParametersBuilder) {
        val mixinKey = getMixinKey(imgKey, subKey)

        params.append("wts", Clock.System.now().toEpochMilliseconds().toString())

        val paramString = params.build()
            .entries()
            .sortedBy { it.key }
            .joinToString("&") { (key, value) ->
                "$key=${value.joinToString().encodeURLParameter()}"
            }

        val wbiSign = CryptographyProvider.Companion.Default
            .get(MD5)
            .hasher()
            .hashBlocking((paramString + mixinKey).toByteArray())
            .toHexString()

        params.append("w_rid", wbiSign)
    }

    fun sign(wbiImg: NavUserInfo.WbiImg, params: ParametersBuilder) {
        sign(wbiImg.imgUrl, wbiImg.subUrl, params)
    }

    @OptIn(ExperimentalTime::class)
    suspend fun sign(params: ParametersBuilder) {
        get()?.let { sign(it, params) }
    }

    fun requiresWbiAuth(url: String): Boolean {
        return WbiAuthUrls.urls.any { wbiUrl ->
            url.contains(wbiUrl, ignoreCase = true)
        }
    }

    @OptIn(ExperimentalTime::class, ExperimentalSerializationApi::class,
        ExperimentalSettingsApi::class
    )
    private fun set(data: NavUserInfo.WbiImg) {
        val expire = Clock.System.now()
            .toLocalDateTime(TimeZone.currentSystemDefault())
            .date
            .plus(1, DateTimeUnit.DAY)
            .atStartOfDayIn(TimeZone.currentSystemDefault())
            .toEpochMilliseconds()

        settings.encodeValue(WBI_IMG_KEY, data)
        settings[WBI_IMG_EXPIRE_KEY] = expire
    }

    @OptIn(ExperimentalTime::class, ExperimentalSerializationApi::class,
        ExperimentalSettingsApi::class
    )
    private suspend fun get(): NavUserInfo.WbiImg? {
        val expire = settings.getLong(WBI_IMG_EXPIRE_KEY, 0L)
        if (Clock.System.now().toEpochMilliseconds() >= expire) {
            log.info { "wbi image expired, refetch!" }
            return loginInfoApi.getNavUserInfo().data?.wbiImg?.also(::set)
        }
        return settings.decodeValueOrNull(NavUserInfo.WbiImg.serializer(), WBI_IMG_KEY)
    }
}