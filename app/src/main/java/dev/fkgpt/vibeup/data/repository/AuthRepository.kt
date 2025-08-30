package dev.fkgpt.vibeup.data.repository

import dev.fkgpt.vibeup.data.remote.AuthApiService
import dev.fkgpt.vibeup.data.remote.LoginRequest
import dev.fkgpt.vibeup.data.remote.RegisterRequest
import dev.fkgpt.vibeup.data.model.Person
import dev.fkgpt.vibeup.util.Resource
import dev.fkgpt.vibeup.util.TokenManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val authApiService: AuthApiService,
    private val tokenManager: TokenManager
) {
    
    suspend fun login(email: String, password: String): Flow<Resource<Person>> = flow {
        emit(Resource.Loading())
        try {
            val response = authApiService.login(LoginRequest(email, password))
            if (response.isSuccessful) {
                response.body()?.let { authResponse ->
                    // Save tokens
                    tokenManager.saveTokens(
                        accessToken = authResponse.accessToken,
                        refreshToken = authResponse.refreshToken
                    )
                    
                    emit(Resource.Success(authResponse.person))
                } ?: emit(Resource.Error("Login failed: Empty response"))
            } else {
                emit(Resource.Error("Login failed: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Login failed: ${e.localizedMessage}"))
        }
    }
    
    suspend fun register(
        username: String,
        email: String,
        password: String,
        role: String = "PARTICIPANT"
    ): Flow<Resource<Person>> = flow {
        emit(Resource.Loading())
        try {
            val response = authApiService.register(
                RegisterRequest(username, email, password, role)
            )
            if (response.isSuccessful) {
                response.body()?.let { authResponse ->
                    // Save tokens
                    tokenManager.saveTokens(
                        accessToken = authResponse.accessToken,
                        refreshToken = authResponse.refreshToken
                    )
                    
                    emit(Resource.Success(authResponse.person))
                } ?: emit(Resource.Error("Registration failed: Empty response"))
            } else {
                emit(Resource.Error("Registration failed: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Registration failed: ${e.localizedMessage}"))
        }
    }
    
    suspend fun getCurrentUser(): Flow<Resource<Person>> = flow {
        emit(Resource.Loading())
        try {
            val response = authApiService.getCurrentUser()
            if (response.isSuccessful) {
                response.body()?.let { person ->
                    emit(Resource.Success(person))
                } ?: emit(Resource.Error("Failed to get user: Empty response"))
            } else {
                emit(Resource.Error("Failed to get user: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Failed to get user: ${e.localizedMessage}"))
        }
    }
    
    suspend fun logout(): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading())
        try {
            authApiService.logout()
            tokenManager.clearTokens()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            // Even if API call fails, clear local tokens
            tokenManager.clearTokens()
            emit(Resource.Success(Unit))
        }
    }
    
    suspend fun refreshToken(): Flow<Resource<String>> = flow {
        emit(Resource.Loading())
        try {
            val refreshToken = tokenManager.getRefreshToken()
            if (refreshToken != null) {
                val response = authApiService.refreshToken(
                    dev.fkgpt.vibeup.data.remote.RefreshTokenRequest(refreshToken)
                )
                if (response.isSuccessful) {
                    response.body()?.let { authResponse ->
                        tokenManager.saveTokens(
                            accessToken = authResponse.accessToken,
                            refreshToken = authResponse.refreshToken
                        )
                        emit(Resource.Success(authResponse.accessToken))
                    } ?: emit(Resource.Error("Token refresh failed: Empty response"))
                } else {
                    emit(Resource.Error("Token refresh failed: ${response.message()}"))
                }
            } else {
                emit(Resource.Error("No refresh token available"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Token refresh failed: ${e.localizedMessage}"))
        }
    }
    
    fun isLoggedIn(): Boolean {
        return tokenManager.getAccessTokenSync() != null
    }
}