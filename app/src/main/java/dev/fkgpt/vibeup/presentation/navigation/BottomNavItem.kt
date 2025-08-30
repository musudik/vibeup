package dev.fkgpt.vibeup.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import dev.fkgpt.vibeup.data.model.PersonRole

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val allowedRoles: List<PersonRole>
) {
    object Dashboard : BottomNavItem(
        route = "dashboard",
        title = "Dashboard",
        icon = Icons.Default.Dashboard,
        allowedRoles = listOf(PersonRole.ADMIN, PersonRole.MANAGER)
    )
    
    object Events : BottomNavItem(
        route = "events",
        title = "Events",
        icon = Icons.Default.Event,
        allowedRoles = listOf(PersonRole.ADMIN, PersonRole.MANAGER, PersonRole.PARTICIPANT)
    )
    
    object Queue : BottomNavItem(
        route = "queue",
        title = "Queue",
        icon = Icons.Default.QueueMusic,
        allowedRoles = listOf(PersonRole.MANAGER, PersonRole.PARTICIPANT)
    )
    
    object Requests : BottomNavItem(
        route = "requests",
        title = "Requests",
        icon = Icons.Default.MusicNote,
        allowedRoles = listOf(PersonRole.MANAGER, PersonRole.PARTICIPANT)
    )
    
    object Management : BottomNavItem(
        route = "management",
        title = "Manage",
        icon = Icons.Default.AdminPanelSettings,
        allowedRoles = listOf(PersonRole.ADMIN)
    )
    
    object Profile : BottomNavItem(
        route = "profile",
        title = "Profile",
        icon = Icons.Default.Person,
        allowedRoles = listOf(PersonRole.ADMIN, PersonRole.MANAGER, PersonRole.PARTICIPANT)
    )
}

fun getBottomNavItems(): List<BottomNavItem> = listOf(
    BottomNavItem.Dashboard,
    BottomNavItem.Events,
    BottomNavItem.Queue,
    BottomNavItem.Requests,
    BottomNavItem.Management,
    BottomNavItem.Profile
)