package com.example.capsulechat

data class CapsuleTag(
    val id: Int,
    val label: String,
    val isSelected: Boolean = false,
    val type: TagType = TagType.TEXT
)

enum class TagType {
    TEXT, ICON
}