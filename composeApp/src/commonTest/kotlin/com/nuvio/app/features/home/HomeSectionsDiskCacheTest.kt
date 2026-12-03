package com.nuvio.app.features.home

import com.nuvio.app.features.catalog.CatalogTarget
import com.nuvio.app.features.details.MetaExternalRating
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

class HomeSectionsDiskCacheTest {
    @Test
    fun savedHomeRowsRoundTripForEveryCatalogTargetKind() {
        val item = MetaPreview(
            id = "tt1", type = "movie", name = "A", poster = "p", posterShape = PosterShape.Landscape,
            genres = listOf("Drama"), externalRatings = listOf(MetaExternalRating("imdb", 7.5)),
        )
        fun section(key: String, target: CatalogTarget) =
            HomeCatalogSection(key, "T", "S", "Addon", target, listOf(item), availableItemCount = 3, hasMore = true)
        val sections = mapOf(
            "a" to section("a", CatalogTarget.Addon("https://x/manifest.json", "movie", "top", genre = "g")),
            "l" to section("l", CatalogTarget.Library("movie", "watchlist")),
            "s" to section("s", CatalogTarget.Server("c", null, "movie", collectionId = "k")),
            "c" to section("c", CatalogTarget.CollectionSource("col", "f", "src", "series")),
        )
        val json = Json { ignoreUnknownKeys = true }
        assertEquals(sections, json.decodeFromString<Map<String, HomeCatalogSection>>(json.encodeToString(sections)))
    }
}
