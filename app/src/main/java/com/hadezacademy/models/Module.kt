package com.hadezacademy.models

data class Module(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val author: String = "",
    val fileUrl: String = "",
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L,
    val category: String = "",
    val isPremium: Boolean = false
)
