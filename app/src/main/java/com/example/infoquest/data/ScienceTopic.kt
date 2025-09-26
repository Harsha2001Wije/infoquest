package com.example.infoquest.data

import android.annotation.SuppressLint
import kotlinx.serialization.Serializable

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class ScienceTopic(
    val id: String,
    val title: String,
    val duration: String,
    val rating: Float,
    val type: String, // Video, Article, Audio, Interactive
    val imageUrl: String
)
