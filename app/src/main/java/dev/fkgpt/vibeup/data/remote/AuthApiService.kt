package dev.fkgpt.vibeup.data.remote

import dev.fkgpt.vibeup.data.model.Person
import kotlinx.serialization.Serializable
import retrofit2.Response
import retrofit2.http.*

interface AuthApiService {
    
    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
    
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
    
    @POST("api/auth/refresh")
    suspend fun refreshToken(@Body request: RefreshTokenRequest): Response<AuthResponse>
    
    @POST("api/auth/logout")
    suspend fun logout(): Response<Unit>
    
    @GET("api/auth/me")
    suspend fun getCurrentUser(): Response<Person>
}

@Serializable
data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String,
    val role: String = "PARTICIPANT"
)

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class RefreshTokenRequest(
    val refreshToken: String
)

@Serializable
data class AuthResponse(
    val person: Person,
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Long
)