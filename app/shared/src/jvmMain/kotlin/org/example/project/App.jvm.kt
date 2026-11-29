package org.example.project

import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import org.example.project.presentation.views.navController

@Composable
actual fun menuPrincipal(navController: NavHostController) {
    var drawerState by remember { mutableStateOf(DrawerState(DrawerValue.Closed)) }
    var selectedTab by remember { mutableStateOf(0) }
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                NavigationDrawerItem(
                    label = {  }, selected = selectedTab == 0, onClick = { selectedTab = 0 }
                )
            }
        }
    ) {
        navController(navController)
    }
}