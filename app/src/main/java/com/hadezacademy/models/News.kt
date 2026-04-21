package com.hadezacademy.models

data class News(
    val id: String = "",
    val title: String = "",
    val content: String = "",
    val imageUrl: String = "",
    val author: String = "",
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L,
    val category: String = ""
)
