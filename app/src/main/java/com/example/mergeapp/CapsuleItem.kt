package com.example.capsulechat

data class CapsuleItem(
    val id: Int,
    val title: String,
    val description: String,
    val imageId: Int,
    val members: Int,
    val tags: List<String>,
    val dateOfCreationUnix: Int //unix timestamp
)