package dev.fkgpt.vibeup.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Event(
    val id: String,
    val name: String,
    val description: String,
    val managerId: String,
    val qrCode: String,
    val isActive: Boolean,
    val maxParticipants: Int? = null,
    val currentParticipants: Int = 0,
    val createdAt: String,
    val updatedAt: String,
    val startTime: String? = null,
    val endTime: String? = null,
    val location: String? = null
)

@Serializable
data class EventParticipant(
    val personId: String,
    val eventId: String,
    val joinedAt: String,
    val person: Person
)