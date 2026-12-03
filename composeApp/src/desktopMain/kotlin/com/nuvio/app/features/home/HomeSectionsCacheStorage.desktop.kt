package com.nuvio.app.features.home

import com.nuvio.app.core.storage.DesktopStorage
import java.nio.file.Files
import java.nio.file.StandardCopyOption

// Under the app data root, not the cache dir, so signing out (DesktopStorage.wipe) removes it.
internal actual object HomeSectionsCacheStorage {
    private val dir by lazy { DesktopStorage.rootDir.resolve("home-cache").also(Files::createDirectories) }

    actual fun load(key: String): String? {
        val file = dir.resolve("$key.json")
        return if (Files.exists(file)) Files.readString(file) else null
    }

    actual fun save(key: String, payload: String) {
        val file = dir.resolve("$key.json")
        val tmp = dir.resolve("$key.json.tmp")
        Files.writeString(tmp, payload)
        Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE)
    }
}
