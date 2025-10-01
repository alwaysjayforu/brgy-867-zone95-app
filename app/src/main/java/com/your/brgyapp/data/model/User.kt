package com.your.brgyapp.data.model

data class User(
    val id: String = "",
    val email: String = "",
    val name: String = "",
    val contactNumber: String = "",
    val address: String = "",
    val userType: UserType = UserType.RESIDENT,
    val isVerified: Boolean = false,
    val profileImageUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

enum class UserType {
    RESIDENT,
    OFFICIAL,
    ADMIN
}

