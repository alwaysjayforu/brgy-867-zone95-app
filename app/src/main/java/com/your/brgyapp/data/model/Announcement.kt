package com.your.brgyapp.data.model

import java.util.Date

data class Announcement(
    val id: String = "",
    val title: String = "",
    val content: String = "",
    val type: AnnouncementType = AnnouncementType.GENERAL,
    val priority: Priority = Priority.NORMAL,
    val authorId: String = "",
    val authorName: String = "",
    val createdAt: Date = Date(),
    val updatedAt: Date = Date(),
    val isActive: Boolean = true,
    val imageUrl: String? = null
)

enum class AnnouncementType {
    GENERAL,
    EMERGENCY,
    EVENT,
    NOTICE
}

enum class Priority {
    LOW,
    NORMAL,
    HIGH,
    URGENT
}

