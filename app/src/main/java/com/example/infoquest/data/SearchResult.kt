package com.example.infoquest.data

data class SearchResult(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val contentType: String, // Video, Audio, Text
    val duration: String,
    val imageUrl: String,
    var isBookmarked: Boolean = false
)
