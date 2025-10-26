package com.houvven.cilicili.network.serializer

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

open class EmptyStringAsNullSerializer<T>(
    private val serializer: KSerializer<T>
) : KSerializer<T?> {

    override val descriptor: SerialDescriptor = serializer.descriptor

    override fun deserialize(decoder: Decoder): T? {
        val jsonDecoder =
            decoder as? JsonDecoder ?: return decoder.decodeSerializableValue(serializer)
        val element = jsonDecoder.decodeJsonElement()

        return when {
            element is JsonNull -> null
            element is JsonPrimitive && element.isString -> null
            element is JsonObject -> jsonDecoder.json.decodeFromJsonElement(serializer, element)
            else -> null
        }
    }

    @OptIn(ExperimentalSerializationApi::class)
    override fun serialize(encoder: Encoder, value: T?) {
        if (value == null) {
            encoder.encodeNull()
        } else {
            encoder.encodeSerializableValue(serializer, value)
        }
    }
}
