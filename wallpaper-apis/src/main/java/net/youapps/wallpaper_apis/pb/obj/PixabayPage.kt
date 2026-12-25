package net.youapps.wallpaper_apis.pb.obj

import kotlinx.serialization.Serializable

@Serializable
data class PixabayPage(
    val page: Int,
    val pages: Int,
    val query: String,
    val results: List<PixabayResult>,
    val total: Int,
)