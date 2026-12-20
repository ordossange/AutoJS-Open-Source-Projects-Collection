package com.autojs6.plugin.protocol

import com.google.gson.Gson
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import com.google.gson.reflect.TypeToken

data class Message(
    val id: Int,
    val type: MessageType,
    val data: Map<String, Any?>
) {
    fun toJson(): String {
        val obj = JsonObject()
        obj.addProperty("id", id)
        obj.addProperty("type", type.value)
        obj.add("data", mapToJsonElement(data))
        return obj.toString()
    }

    private fun mapToJsonElement(map: Map<String, Any?>): JsonElement {
        val obj = JsonObject()
        map.forEach { (k, v) ->
            when (v) {
                null -> obj.add(k, com.google.gson.JsonNull.INSTANCE)
                is String -> obj.addProperty(k, v)
                is Number -> obj.addProperty(k, v)
                is Boolean -> obj.addProperty(k, v)
                is Map<*, *> -> @Suppress("UNCHECKED_CAST") obj.add(k, mapToJsonElement(v as Map<String, Any?>))
                is List<*> -> obj.add(k, listToJsonElement(v))
                else -> obj.addProperty(k, v.toString())
            }
        }
        return obj
    }

    private fun listToJsonElement(list: List<*>): JsonElement {
        val arr = com.google.gson.JsonArray()
        list.forEach { v ->
            when (v) {
                null -> arr.add(com.google.gson.JsonNull.INSTANCE)
                is String -> arr.add(v)
                is Number -> arr.add(v)
                is Boolean -> arr.add(v)
                is Map<*, *> -> @Suppress("UNCHECKED_CAST") arr.add(mapToJsonElement(v as Map<String, Any?>))
                is List<*> -> arr.add(listToJsonElement(v))
                else -> arr.add(v.toString())
            }
        }
        return arr
    }

    companion object {
        private val gson = Gson()

        fun fromJson(json: String): Message {
            val obj = JsonParser.parseString(json).asJsonObject
            val id = obj.get("id")?.asInt ?: 0
            val type = obj.get("type")?.let { MessageType.fromValue(it.asString) } ?: MessageType.COMMAND
            val data = obj.get("data")?.let { jsonElementToMap(it.asJsonObject) } ?: emptyMap()
            return Message(id, type, data)
        }

        private fun jsonElementToMap(obj: JsonObject): Map<String, Any?> {
            val map = mutableMapOf<String, Any?>()
            obj.entrySet().forEach { (key, value) ->
                map[key] = when {
                    value.isJsonNull -> null
                    value.isJsonObject -> jsonElementToMap(value.asJsonObject)
                    value.isJsonArray -> jsonElementToList(value.asJsonArray)
                    else -> when {
                        value.isJsonPrimitive && value.asJsonPrimitive.isString -> value.asString
                        value.isJsonPrimitive && value.asJsonPrimitive.isNumber -> value.asNumber
                        value.isJsonPrimitive && value.asJsonPrimitive.isBoolean -> value.asBoolean
                        else -> value.toString()
                    }
                }
            }
            return map
        }

        private fun jsonElementToList(arr: com.google.gson.JsonArray): List<Any?> {
            return (0 until arr.size()).map { i ->
                val value = arr.get(i)
                when {
                    value.isJsonNull -> null
                    value.isJsonObject -> jsonElementToMap(value.asJsonObject)
                    value.isJsonArray -> jsonElementToList(value.asJsonArray)
                    else -> when {
                        value.isJsonPrimitive && value.asJsonPrimitive.isString -> value.asString
                        value.isJsonPrimitive && value.asJsonPrimitive.isNumber -> value.asNumber
                        value.isJsonPrimitive && value.asJsonPrimitive.isBoolean -> value.asBoolean
                        else -> value.toString()
                    }
                }
            }
        }
    }
}
