package net.youapps.wallpaper_apis.pb.obj

import kotlinx.serialization.Serializable

// Defaults: Pixabay's JSON drops keys (e.g. orientation), missing keys must not fail decoding.
@Serializable
data class PixabayPage(
    val mediaType: String = "",
    val minHeight: Int = 0,
    val minWidth: Int = 0,
    val order: String = "",
    val orientation: String = "",
    val page: Int = 0,
    val pageType: String = "",
    val pages: Int = 0,
    val perPage: Int = 0,
    val query: String = "",
    val results: List<PixabayResult> = emptyList(),
    val retouchInCanvaMobileVariant: Int = 0,
    val safesearch: String = "",
    val searchType: String = "",
    val showAds: String = "",
    val sponsorLinkHref: String = "",
    val sponsorViewMoreHref: String = "",
    val suggest: String = "",
    val total: Int = 0,
)
