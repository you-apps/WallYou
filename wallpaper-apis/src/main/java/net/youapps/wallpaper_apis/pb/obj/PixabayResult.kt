package net.youapps.wallpaper_apis.pb.obj

import kotlinx.serialization.Serializable

@Serializable
data class PixabayResult(
    val alt: String = "",
    val attributionHtml: String = "",
    val canvaRetouchUrl: String = "",
    val commentCount: Int = 0,
    val commentHref: String = "",
    val description: String = "",
    val downloadCount: Int = 0,
    val height: Int = 0,
    val href: String = "",
    val id: Int = 0,
    val isAiGenerated: Boolean = false,
    val isEditorsChoice: Boolean = false,
    val isLowQuality: Boolean = false,
    val likeCount: Int = 0,
    val likeHref: String = "",
    val mediaDescriptiveType: String = "",
    val mediaSubType: Int = 0,
    val mediaType: String = "",
    val name: String = "",
    val nsfw: Boolean = false,
    val qualityStatus: Int = 0,
    val sources: Map<String, String> = emptyMap(),
    val tagLinks: String = "",
    val tagList: List<List<String>> = emptyList(),
    val title: String = "",
    val uploadDate: String = "",
    val user: PixabayUser = PixabayUser(),
    val vector: Boolean = false,
    val viewCount: Int = 0,
    val width: Int = 0
)
