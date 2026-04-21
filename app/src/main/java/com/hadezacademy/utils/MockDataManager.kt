package com.hadezacademy.utils

// Mock Data untuk demo
object MockDataManager {
    
    fun getNewsList() = listOf(
        com.hadezacademy.models.News(
            id = "1",
            title = "Bitcoin Menembus Level $50,000",
            content = "Bitcoin berhasil menembus level $50,000 untuk pertama kalinya...",
            imageUrl = "",
            author = "Admin",
            createdAt = System.currentTimeMillis(),
            category = "Cryptocurrency"
        ),
        com.hadezacademy.models.News(
            id = "2",
            title = "Analisis Teknikal Ethereum",
            content = "Ethereum menunjukkan sinyal bullish dalam timeframe harian...",
            imageUrl = "",
            author = "Admin",
            createdAt = System.currentTimeMillis() - 86400000,
            category = "Analysis"
        ),
        com.hadezacademy.models.News(
            id = "3",
            title = "Update Regulasi Forex di Indonesia",
            content = "OJK mengeluarkan peraturan terbaru tentang trading forex...",
            imageUrl = "",
            author = "Admin",
            createdAt = System.currentTimeMillis() - 172800000,
            category = "Forex"
        )
    )

    fun getResearchList() = listOf(
        com.hadezacademy.models.Research(
            id = "1",
            title = "Riset: Bitcoin 2024",
            coinName = "Bitcoin",
            coinSymbol = "BTC",
            content = "Analisis mendalam tentang pergerakan Bitcoin di tahun 2024...",
            imageUrl = "",
            author = "Admin",
            createdAt = System.currentTimeMillis(),
            analysis = "Bullish"
        ),
        com.hadezacademy.models.Research(
            id = "2",
            title = "Riset: Ethereum Smart Contracts",
            coinName = "Ethereum",
            coinSymbol = "ETH",
            content = "Perkembangan smart contracts di ekosistem Ethereum...",
            imageUrl = "",
            author = "Admin",
            createdAt = System.currentTimeMillis() - 86400000,
            analysis = "Neutral"
        )
    )

    fun getModuleList() = listOf(
        com.hadezacademy.models.Module(
            id = "1",
            title = "Dasar-dasar Trading Crypto",
            description = "Modul lengkap untuk pemula yang ingin memulai trading cryptocurrency",
            imageUrl = "",
            author = "Admin",
            fileUrl = "",
            createdAt = System.currentTimeMillis(),
            category = "Beginner",
            isPremium = false
        ),
        com.hadezacademy.models.Module(
            id = "2",
            title = "Analisis Teknikal Lanjutan",
            description = "Teknik-teknik analisis teknikal profesional untuk trading yang lebih menguntungkan",
            imageUrl = "",
            author = "Admin",
            fileUrl = "",
            createdAt = System.currentTimeMillis() - 86400000,
            category = "Advanced",
            isPremium = true
        ),
        com.hadezacademy.models.Module(
            id = "3",
            title = "Money Management & Risk",
            description = "Strategi manajemen uang dan kontrol risiko dalam trading",
            imageUrl = "",
            author = "Admin",
            fileUrl = "",
            createdAt = System.currentTimeMillis() - 172800000,
            category = "Intermediate",
            isPremium = true
        )
    )
}
