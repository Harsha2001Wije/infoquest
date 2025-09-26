package com.example.infoquest.data

import android.annotation.SuppressLint
import kotlinx.serialization.Serializable

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class Category(
    val id: String,
    val name: String,
    val description: String?,
    val icon_url: String?,
    val created_at: String
)
