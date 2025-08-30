package dev.fkgpt.vibeup.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Person(
    val id: String,
    val username: String,
    val email: String,
    val role: PersonRole,
    val isActive: Boolean = true,
    val createdAt: String,
    val updatedAt: String
)

@Serializable
enum class PersonRole {
    ADMIN,
    MANAGER,
    PARTICIPANT
}