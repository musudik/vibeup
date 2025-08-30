package dev.fkgpt.vibeup.data.model

import kotlinx.serialization.Serializable

@Serializable
data class SongRequest(
    val id: String,
    val eventId: String,
    val requestedBy: String,
    val songTitle: String,
    val artist: String,
    val album: String? = null,
    val duration: String? = null,
    val spotifyUrl: String? = null,
    val youtubeUrl: String? = null,
    val status: RequestStatus,
    val likes: Int = 0,
    val isLikedByCurrentUser: Boolean = false,
    val requestedAt: String,
    val approvedAt: String? = null,
    val rejectedAt: String? = null,
    val playedAt: String? = null,
    val priority: Int = 0,
    val isTimeBomb: Boolean = false,
    val timeBombTime: String? = null
)

@Serializable
enum class RequestStatus {
    PENDING,
    APPROVED,
    REJECTED,
    PLAYED,
    SKIPPED
}

@Serializable
data class QueueItem(
    val id: String,
    val songRequest: SongRequest,
    val position: Int,
    val isCurrentlyPlaying: Boolean = false
)

@Serializable
data class EventStats(
    val totalRequests: Int,
    val approvedRequests: Int,
    val rejectedRequests: Int,
    val playedRequests: Int,
    val totalLikes: Int,
    val activeParticipants: Int,
    val timeBombRequests: Int
)