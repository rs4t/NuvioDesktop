package com.nuvio.app.features.home

import com.nuvio.app.core.storage.ProfileScopedKey
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

/** Raw payload storage for [HomeSectionsDiskCache]; a no-op on platforms that don't keep one. */
internal expect object HomeSectionsCacheStorage {
    fun load(key: String): String?
    fun save(key: String, payload: String)
}

/**
 * The last loaded home rows of the active profile, kept between app runs so the home can show
 * them at once on launch while every catalog is fetched again in the background.
 */
internal object HomeSectionsDiskCache {
    // Bump when HomeCatalogSection's shape changes; an older payload is then simply ignored.
    private const val KEY = "home_sections_v1"
    private val json = Json { ignoreUnknownKeys = true }

    fun load(): Map<String, HomeCatalogSection> = runCatching {
        HomeSectionsCacheStorage.load(ProfileScopedKey.of(KEY))
            ?.let { json.decodeFromString<Map<String, HomeCatalogSection>>(it) }
    }.getOrNull().orEmpty()

    fun save(sections: Map<String, HomeCatalogSection>) {
        runCatching { HomeSectionsCacheStorage.save(ProfileScopedKey.of(KEY), json.encodeToString(sections)) }
    }
}
