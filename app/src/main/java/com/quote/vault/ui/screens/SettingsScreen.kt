package com.quote.vault.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.quote.vault.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val userProfile = state.userProfile

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Profile Section
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Profile",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = userProfile?.displayName ?: "User",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        text = userProfile?.bio ?: "No bio yet",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Theme Settings
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Appearance",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    // Theme selection
                    var selectedTheme by remember {
                        mutableStateOf(userProfile?.themePreference ?: "system")
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedTheme == "light",
                            onClick = {
                                selectedTheme = "light"
                                viewModel.updateTheme("light")
                            },
                            label = { Text("Light") },
                            leadingIcon = { Icon(Icons.Default.LightMode, null, modifier = Modifier.size(18.dp)) }
                        )
                        FilterChip(
                            selected = selectedTheme == "dark",
                            onClick = {
                                selectedTheme = "dark"
                                viewModel.updateTheme("dark")
                            },
                            label = { Text("Dark") },
                            leadingIcon = { Icon(Icons.Default.DarkMode, null, modifier = Modifier.size(18.dp)) }
                        )
                        FilterChip(
                            selected = selectedTheme == "system",
                            onClick = {
                                selectedTheme = "system"
                                viewModel.updateTheme("system")
                            },
                            label = { Text("System") },
                            leadingIcon = { Icon(Icons.Default.Settings, null, modifier = Modifier.size(18.dp)) }
                        )
                    }

                    Divider()

                    // Font Size
                    Text(
                        text = "Font Size",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    var selectedFontSize by remember {
                        mutableStateOf(userProfile?.fontSize ?: "medium")
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedFontSize == "small",
                            onClick = {
                                selectedFontSize = "small"
                                viewModel.updateFontSize("small")
                            },
                            label = { Text("Small") }
                        )
                        FilterChip(
                            selected = selectedFontSize == "medium",
                            onClick = {
                                selectedFontSize = "medium"
                                viewModel.updateFontSize("medium")
                            },
                            label = { Text("Medium") }
                        )
                        FilterChip(
                            selected = selectedFontSize == "large",
                            onClick = {
                                selectedFontSize = "large"
                                viewModel.updateFontSize("large")
                            },
                            label = { Text("Large") }
                        )
                    }
                }
            }

            // Notifications
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Notifications",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Daily Quote Notifications",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = "Get a new quote every day",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = userProfile?.notificationsEnabled ?: true,
                            onCheckedChange = { viewModel.updateNotificationsEnabled(it) }
                        )
                    }

                    Divider()

                    Text(
                        text = "Notification Time: ${userProfile?.notificationTime ?: "09:00"}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Set your preferred time for daily notifications",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // About Section
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "About",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "QuoteVault v1.0",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Your personal quote collection app",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Sign Out
            Button(
                onClick = { viewModel.signOut() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Icon(Icons.Default.Logout, "Sign Out", modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Sign Out")
            }

            // Show success/error messages
            state.successMessage?.let { message ->
                Snackbar(
                    modifier = Modifier.padding(8.dp)
                ) {
                    Text(message)
                }
                LaunchedEffect(message) {
                    kotlinx.coroutines.delay(2000)
                    viewModel.clearMessages()
                }
            }

            state.error?.let { error ->
                Snackbar(
                    modifier = Modifier.padding(8.dp),
                    containerColor = MaterialTheme.colorScheme.error
                ) {
                    Text(error)
                }
                LaunchedEffect(error) {
                    kotlinx.coroutines.delay(3000)
                    viewModel.clearMessages()
                }
            }
        }
    }
}
