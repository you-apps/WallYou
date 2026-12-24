package net.youapps.wallpaper_apis.pb.obj

import kotlinx.serialization.Serializable

@Serializable
data class PixabayUser(
    val aboutMe: String = "",
    val avatarSrc: String = "",
    val firstName: String = "",
    val followerCount: Int = 0,
    val id: Int = 0,
    val isActive: Boolean = false,
    val isAvailableForHire: Boolean = false,
    val lastName: String = "",
    val profileUrl: String = "",
    val username: String = ""
)
