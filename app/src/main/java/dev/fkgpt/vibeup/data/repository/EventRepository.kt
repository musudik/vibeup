package dev.fkgpt.vibeup.data.repository

import dev.fkgpt.vibeup.data.remote.EventApiService
import dev.fkgpt.vibeup.data.remote.CreateEventRequest
import dev.fkgpt.vibeup.data.remote.UpdateEventRequest
import dev.fkgpt.vibeup.data.remote.JoinEventRequest
import dev.fkgpt.vibeup.data.model.Event
import dev.fkgpt.vibeup.data.model.EventParticipant
import dev.fkgpt.vibeup.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventRepository @Inject constructor(
    private val eventApiService: EventApiService
) {
    
    suspend fun getAllEvents(): Flow<Resource<List<Event>>> = flow {
        emit(Resource.Loading())
        try {
            val response = eventApiService.getAllEvents()
            if (response.isSuccessful) {
                response.body()?.let { events ->
                    emit(Resource.Success(events))
                } ?: emit(Resource.Error("Failed to get events: Empty response"))
            } else {
                emit(Resource.Error("Failed to get events: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Failed to get events: ${e.localizedMessage}"))
        }
    }
    
    suspend fun getEventById(eventId: String): Flow<Resource<Event>> = flow {
        emit(Resource.Loading())
        try {
            val response = eventApiService.getEventById(eventId)
            if (response.isSuccessful) {
                response.body()?.let { event ->
                    emit(Resource.Success(event))
                } ?: emit(Resource.Error("Failed to get event: Empty response"))
            } else {
                emit(Resource.Error("Failed to get event: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Failed to get event: ${e.localizedMessage}"))
        }
    }
    
    suspend fun createEvent(
        name: String,
        description: String,
        maxParticipants: Int? = null,
        startTime: String? = null,
        endTime: String? = null,
        location: String? = null
    ): Flow<Resource<Event>> = flow {
        emit(Resource.Loading())
        try {
            val response = eventApiService.createEvent(
                CreateEventRequest(name, description, maxParticipants, startTime, endTime, location)
            )
            if (response.isSuccessful) {
                response.body()?.let { event ->
                    emit(Resource.Success(event))
                } ?: emit(Resource.Error("Failed to create event: Empty response"))
            } else {
                emit(Resource.Error("Failed to create event: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Failed to create event: ${e.localizedMessage}"))
        }
    }
    
    suspend fun joinEvent(eventId: String, qrCode: String? = null): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading())
        try {
            val response = eventApiService.joinEvent(eventId, JoinEventRequest(qrCode))
            if (response.isSuccessful) {
                emit(Resource.Success(Unit))
            } else {
                emit(Resource.Error("Failed to join event: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Failed to join event: ${e.localizedMessage}"))
        }
    }
    
    suspend fun leaveEvent(eventId: String): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading())
        try {
            val response = eventApiService.leaveEvent(eventId)
            if (response.isSuccessful) {
                emit(Resource.Success(Unit))
            } else {
                emit(Resource.Error("Failed to leave event: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Failed to leave event: ${e.localizedMessage}"))
        }
    }
    
    suspend fun getEventParticipants(eventId: String): Flow<Resource<List<EventParticipant>>> = flow {
        emit(Resource.Loading())
        try {
            val response = eventApiService.getEventParticipants(eventId)
            if (response.isSuccessful) {
                response.body()?.let { participants ->
                    emit(Resource.Success(participants))
                } ?: emit(Resource.Error("Failed to get participants: Empty response"))
            } else {
                emit(Resource.Error("Failed to get participants: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Failed to get participants: ${e.localizedMessage}"))
        }
    }
}