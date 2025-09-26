package com.example.infoquest.data

import kotlinx.serialization.Serializable

@Serializable
data class HistoryTopic(
    val id: String,
    val title: String,
    val duration: String,
    val rating: Float,
    val type: String, // "Video", "Audio", "Article"
    val imageUrl: String
)
