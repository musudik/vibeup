package dev.fkgpt.vibeup.data.remote

import dev.fkgpt.vibeup.data.model.Person
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface PersonApiService {
    
    @GET("api/persons")
    suspend fun getAllPersons(): Response<List<Person>>
    
    @POST("api/persons")
    suspend fun createPerson(@Body request: CreatePersonRequest): Response<Person>
    
    @GET("api/persons/{id}")
    suspend fun getPersonById(@Path("id") personId: String): Response<Person>
    
    @PUT("api/persons/{id}")
    suspend fun updatePerson(
        @Path("id") personId: String,
        @Body request: UpdatePersonRequest
    ): Response<Person>
    
    @DELETE("api/persons/{id}")
    suspend fun deletePerson(@Path("id") personId: String): Response<Unit>
    
    @POST("api/persons/{id}/activate")
    suspend fun activatePerson(@Path("id") personId: String): Response<Person>
    
    @POST("api/persons/{id}/deactivate")
    suspend fun deactivatePerson(@Path("id") personId: String): Response<Person>
}

@Serializable
data class CreatePersonRequest(
    val username: String,
    val email: String,
    val password: String,
    val role: String
)

@Serializable
data class UpdatePersonRequest(
    val username: String?,
    val email: String?,
    val role: String?
)