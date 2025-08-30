package dev.fkgpt.vibeup.data.remote

import dev.fkgpt.vibeup.data.model.SongRequest
import dev.fkgpt.vibeup.data.model.QueueItem
import dev.fkgpt.vibeup.data.model.EventStats
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface SongRequestApiService {
    
    @GET("api/events/{eventId}/song-requests")
    suspend fun getSongRequests(
        @Path("eventId") eventId: String,
        @Query("status") status: String? = null
    ): Response<List<SongRequest>>
    
    @POST("api/events/{eventId}/song-requests")
    suspend fun createSongRequest(
        @Path("eventId") eventId: String,
        @Body request: CreateSongRequestRequest
    ): Response<SongRequest>
    
    @GET("api/events/{eventId}/song-requests/{id}")
    suspend fun getSongRequestById(
        @Path("eventId") eventId: String,
        @Path("id") requestId: String
    ): Response<SongRequest>
    
    @PUT("api/events/{eventId}/song-requests/{id}")
    suspend fun updateSongRequest(
        @Path("eventId") eventId: String,
        @Path("id") requestId: String,
        @Body request: UpdateSongRequestRequest
    ): Response<SongRequest>
    
    @DELETE("api/events/{eventId}/song-requests/{id}")
    suspend fun deleteSongRequest(
        @Path("eventId") eventId: String,
        @Path("id") requestId: String
    ): Response<Unit>
    
    @POST("api/events/{eventId}/song-requests/{id}/like")
    suspend fun toggleLikeSongRequest(
        @Path("eventId") eventId: String,
        @Path("id") requestId: String
    ): Response<SongRequest>
    
    @POST("api/events/{eventId}/song-requests/{id}/approve")
    suspend fun approveSongRequest(
        @Path("eventId") eventId: String,
        @Path("id") requestId: String
    ): Response<SongRequest>
    
    @POST("api/events/{eventId}/song-requests/{id}/reject")
    suspend fun rejectSongRequest(
        @Path("eventId") eventId: String,
        @Path("id") requestId: String,
        @Body request: RejectSongRequestRequest
    ): Response<SongRequest>
    
    @GET("api/events/{eventId}/queue")
    suspend fun getEventQueue(
        @Path("eventId") eventId: String
    ): Response<List<QueueItem>>
    
    @GET("api/events/{eventId}/timebombs")
    suspend fun getTimeBombRequests(
        @Path("eventId") eventId: String
    ): Response<List<SongRequest>>
    
    @GET("api/events/{eventId}/stats")
    suspend fun getEventStats(
        @Path("eventId") eventId: String
    ): Response<EventStats>
}

@Serializable
data class CreateSongRequestRequest(
    val songTitle: String,
    val artist: String,
    val album: String? = null,
    val duration: String? = null,
    val spotifyUrl: String? = null,
    val youtubeUrl: String? = null,
    val isTimeBomb: Boolean = false,
    val timeBombTime: String? = null
)

@Serializable
data class UpdateSongRequestRequest(
    val songTitle: String?,
    val artist: String?,
    val album: String?,
    val duration: String?,
    val spotifyUrl: String?,
    val youtubeUrl: String?
)

@Serializable
data class RejectSongRequestRequest(
    val reason: String? = null
)