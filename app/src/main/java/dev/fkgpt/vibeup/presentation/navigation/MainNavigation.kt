package dev.fkgpt.vibeup.presentation.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import dev.fkgpt.vibeup.data.model.PersonRole
import dev.fkgpt.vibeup.presentation.viewmodel.AuthViewModel
import dev.fkgpt.vibeup.ui.theme.*
import dev.fkgpt.vibeup.util.Resource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainNavigation(
    onLogout: () -> Unit,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val userState by authViewModel.userState.collectAsStateWithLifecycle()
    
    val currentUserRole = when (val state = userState) {
        is Resource.Success -> state.data?.role ?: PersonRole.PARTICIPANT
        else -> PersonRole.PARTICIPANT
    }
    
    val bottomNavItems = getBottomNavItems().filter { item ->
        item.allowedRoles.contains(currentUserRole)
    }
    
    Scaffold(
        bottomBar = {
            if (bottomNavItems.isNotEmpty()) {
                BottomNavigationBar(
                    navController = navController,
                    items = bottomNavItems
                )
            }
        },
        containerColor = DarkBackground
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = getStartDestination(currentUserRole),
            modifier = Modifier.padding(paddingValues)
        ) {
            // Dashboard (Admin, Manager)
            composable("dashboard") {
                DashboardScreen(userRole = currentUserRole)
            }
            
            // Events (All roles)
            composable("events") {
                EventsScreen(userRole = currentUserRole)
            }
            
            // Queue (Manager, Participant)
            composable("queue") {
                QueueScreen(userRole = currentUserRole)
            }
            
            // Requests (Manager, Participant)
            composable("requests") {
                RequestsScreen(userRole = currentUserRole)
            }
            
            // Management (Admin only)
            composable("management") {
                ManagementScreen()
            }
            
            // Profile (All roles)
            composable("profile") {
                ProfileScreen(
                    onLogout = onLogout,
                    userRole = currentUserRole
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    navController: NavHostController,
    items: List<BottomNavItem>
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    NavigationBar(
        containerColor = DarkSurface,
        contentColor = TextPrimary
    ) {
        items.forEach { item ->
            val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
            
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,
                        tint = if (selected) NeonBlue else TextSecondary
                    )
                },
                label = {
                    Text(
                        text = item.title,
                        color = if (selected) NeonBlue else TextSecondary,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                selected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NeonBlue,
                    selectedTextColor = NeonBlue,
                    unselectedIconColor = TextSecondary,
                    unselectedTextColor = TextSecondary,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

fun getStartDestination(userRole: PersonRole): String {
    return when (userRole) {
        PersonRole.ADMIN -> "dashboard"
        PersonRole.MANAGER -> "dashboard"
        PersonRole.PARTICIPANT -> "events"
    }
}

// Placeholder screens - we'll implement these next
@Composable
fun DashboardScreen(userRole: PersonRole) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text(
            text = "Dashboard - ${userRole.name}",
            color = TextPrimary,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Composable
fun EventsScreen(userRole: PersonRole) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text(
            text = "Events - ${userRole.name}",
            color = TextPrimary,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Composable
fun QueueScreen(userRole: PersonRole) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text(
            text = "Queue - ${userRole.name}",
            color = TextPrimary,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Composable
fun RequestsScreen(userRole: PersonRole) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text(
            text = "Requests - ${userRole.name}",
            color = TextPrimary,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Composable
fun ManagementScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text(
            text = "Management Panel",
            color = TextPrimary,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Composable
fun ProfileScreen(
    onLogout: () -> Unit,
    userRole: PersonRole
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Profile - ${userRole.name}",
            color = TextPrimary,
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = onLogout,
            colors = ButtonDefaults.buttonColors(
                containerColor = ErrorRed
            )
        ) {
            Text(
                text = "Logout",
                color = Color.White
            )
        }
    }
}