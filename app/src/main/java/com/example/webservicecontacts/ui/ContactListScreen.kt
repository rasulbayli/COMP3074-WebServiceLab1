package com.example.webservicecontacts.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.webservicecontacts.model.User
import com.example.webservicecontacts.network.RetrofitInstance

private sealed interface UsersUiState {
    data object Loading : UsersUiState
    data class Success(val users: List<User>) : UsersUiState
    data class Error(val message: String) : UsersUiState
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactListScreen(onContactClick: (Int) -> Unit) {
    var uiState by remember { mutableStateOf<UsersUiState>(UsersUiState.Loading) }
    LaunchedEffect(Unit) {
        uiState = try {
            UsersUiState.Success(RetrofitInstance.api.getUsers())
        } catch (exception: Exception) {
            UsersUiState.Error(exception.message ?: "Unable to load contacts.")
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { TopAppBar(title = { Text("Contacts") }) },
    ) { padding ->
        when (val state = uiState) {
            UsersUiState.Loading -> Box(
                Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center,
            ) { CircularProgressIndicator() }

            is UsersUiState.Error -> Box(
                Modifier.fillMaxSize().padding(padding).padding(24.dp),
                contentAlignment = Alignment.Center,
            ) { Text("Error: ${state.message}") }

            is UsersUiState.Success -> LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
            ) {
                items(state.users, key = User::id) { user ->
                    ContactRow(user) { onContactClick(user.id) }
                }
            }
        }
    }
}

@Composable
private fun ContactRow(user: User, onClick: () -> Unit) {
    Column {
        ListItem(
            headlineContent = { Text("☘ ${user.name}", fontWeight = FontWeight.SemiBold) },
            supportingContent = { Text(user.email) },
            modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        )
        HorizontalDivider()
    }
}
