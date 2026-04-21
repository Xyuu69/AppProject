package com.hadezacademy.models

data class User(
    val id: String = "",
    val username: String = "",
    val email: String = "",
    val fullName: String = "",
    val role: String = "", // "admin" atau "member"
    val memberType: String = "", // "premium" atau "regular" (hanya untuk member)
    val profileImage: String = "",
    val createdAt: Long = 0L
)

enum class UserRole {
    ADMIN, MEMBER
}

enum class MemberType {
    PREMIUM, REGULAR
}
