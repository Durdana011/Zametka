package com.dana.notess

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun MainPage() {
    var selectedTab by rememberSaveable { mutableStateOf(Tabs.HOME) }
    Scaffold(
        bottomBar = {
            NavigationBar() {
                navbarList.forEach { navbar->
                    NavigationBarItem(
                        selected = selectedTab== navbar.tab,
                        onClick = {selectedTab= navbar.tab},
                        icon = {
                            Icon(
                                navbar.icon,
                                contentDescription = null
                            )
                        }
                    )
                }

            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when(selectedTab){
                Tabs.HOME -> HomePage()
                Tabs.ADD -> Text("Add")
                Tabs.PROFILE -> Text("Profile")
            }
        }
    }
}

val navbarList = listOf<NavbarModel>(
    NavbarModel(Tabs.HOME, Icons.Default.Home),
    NavbarModel(Tabs.ADD, Icons.Default.AddCircle),
    NavbarModel(Tabs.PROFILE, Icons.Default.Person),
)

data class NavbarModel(
    val tab: Tabs,
    val icon: ImageVector,
)

enum class Tabs {
    HOME, ADD, PROFILE
}