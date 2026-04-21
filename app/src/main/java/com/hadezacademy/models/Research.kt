package com.hadezacademy.models

data class Research(
    val id: String = "",
    val title: String = "",
    val coinName: String = "",
    val coinSymbol: String = "",
    val content: String = "",
    val imageUrl: String = "",
    val author: String = "",
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L,
    val analysis: String = ""
)
