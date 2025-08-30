package dev.fkgpt.vibeup.data.remote

import dev.fkgpt.vibeup.data.model.Event
import dev.fkgpt.vibeup.data.model.EventParticipant
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface EventApiService {
    
    @GET("api/events")
    suspend fun getAllEvents(): Response<List<Event>>
    
    @GET("api/events/{id}")
    suspend fun getEventById(@Path("id") eventId: String): Response<Event>
    
    @POST("api/events")
    suspend fun createEvent(@Body request: CreateEventRequest): Response<Event>
    
    @PUT("api/events/{id}")
    suspend fun updateEvent(
        @Path("id") eventId: String,
        @Body request: UpdateEventRequest
    ): Response<Event>
    
    @DELETE("api/events/{id}")
    suspend fun deleteEvent(@Path("id") eventId: String): Response<Unit>
    
    @POST("api/events/{id}/join")
    suspend fun joinEvent(
        @Path("id") eventId: String,
        @Body request: JoinEventRequest
    ): Response<Unit>
    
    @POST("api/events/{id}/leave")
    suspend fun leaveEvent(@Path("id") eventId: String): Response<Unit>
    
    // Participant Management
    @GET("api/events/{eventId}/participants")
    suspend fun getEventParticipants(
        @Path("eventId") eventId: String
    ): Response<List<EventParticipant>>
    
    @POST("api/events/{eventId}/participants")
    suspend fun addParticipant(
        @Path("eventId") eventId: String,
        @Body request: AddParticipantRequest
    ): Response<EventParticipant>
    
    @PUT("api/events/{eventId}/participants/{personId}")
    suspend fun updateParticipant(
        @Path("eventId") eventId: String,
        @Path("personId") personId: String,
        @Body request: UpdateParticipantRequest
    ): Response<EventParticipant>
    
    @DELETE("api/events/{eventId}/participants/{personId}")
    suspend fun removeParticipant(
        @Path("eventId") eventId: String,
        @Path("personId") personId: String
    ): Response<Unit>
}

@Serializable
data class CreateEventRequest(
    val name: String,
    val description: String,
    val maxParticipants: Int?,
    val startTime: String?,
    val endTime: String?,
    val location: String?
)

@Serializable
data class UpdateEventRequest(
    val name: String?,
    val description: String?,
    val maxParticipants: Int?,
    val startTime: String?,
    val endTime: String?,
    val location: String?,
    val isActive: Boolean?
)

@Serializable
data class JoinEventRequest(
    val qrCode: String? = null
)

@Serializable
data class AddParticipantRequest(
    val personId: String
)

@Serializable
data class UpdateParticipantRequest(
    val role: String? = null
)