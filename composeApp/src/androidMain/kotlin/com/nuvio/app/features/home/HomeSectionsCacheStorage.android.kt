package com.nuvio.app.features.home

internal actual object HomeSectionsCacheStorage {
    actual fun load(key: String): String? = null
    actual fun save(key: String, payload: String) = Unit
}
