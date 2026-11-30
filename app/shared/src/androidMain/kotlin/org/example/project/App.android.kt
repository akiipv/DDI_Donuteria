package org.example.project

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import org.example.project.generated.resources.Res
import org.example.project.generated.resources.menuNotifications
import org.example.project.generated.resources.menuOffers
import org.example.project.generated.resources.menuOrder
import org.example.project.generated.resources.menuSettings
import org.example.project.presentation.views.TopBarra
import org.example.project.presentation.views.TopBarraAndroid
import org.example.project.presentation.views.navController
import org.jetbrains.compose.resources.stringResource

@Composable
actual fun menuPrincipal(navController: NavHostController) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    BoxWithConstraints(Modifier.fillMaxSize()) {
        val anchoMenu = maxWidth * 0.75f
        val margen = 24.dp

        ModalNavigationDrawer(
            drawerState = drawerState,
            scrimColor = colorScheme.primary.copy(alpha = 0f),
            drawerContent = {
                ModalDrawerSheet(
                    modifier = Modifier
                        .width(anchoMenu)
                        .shadow(12.dp),
                    drawerShape = RectangleShape,
                    drawerContainerColor = colorScheme.surface,
                    windowInsets = WindowInsets(0.dp)
                ) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .padding(start = 45.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { scope.launch { drawerState.close() } }) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = null,
                                modifier = Modifier
                                    .size(60.dp)
                            )
                        }
                    }
                    ItemMenu(stringResource(Res.string.menuOffers), margen) { navController.navigate("HomeDonuteria") }
                    ItemMenu(
                        stringResource(Res.string.menuOrder),
                        margen
                    ) { navController.navigate("FormularioDonuteria") }
                    HorizontalDivider(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = margen, vertical = 16.dp),
                        thickness = 1.dp,
                        color = colorScheme.onPrimary.copy(alpha = 0.2f)
                    )
                    ItemMenu(stringResource(Res.string.menuSettings), margen) { }
                    ItemMenu(stringResource(Res.string.menuNotifications), margen) { }
                }
            }
        ) {
            Scaffold(
                topBar = {
                    TopBarraAndroid(
                        { scope.launch { drawerState.open() } }
                    )
                }
            ) { innerPadding ->
                Box(modifier = Modifier.padding(innerPadding)) {
                    navController(navController)
                }
            }
        }
    }
}

@Composable
private fun ItemMenu(texto: String, margen: Dp, onClick: () -> Unit) {
    NavigationDrawerItem(
        label = {
            Text(
                texto,
                style = typography.headlineSmall,
                color = colorScheme.onPrimary,
                fontWeight = FontWeight.Medium
            )
        },
        selected = false,
        onClick = onClick,
        colors = NavigationDrawerItemDefaults.colors(unselectedContainerColor = colorScheme.primary.copy(alpha = 0f)),
        modifier = Modifier
            .padding(
                horizontal = (margen - 16.dp)
                    .coerceAtLeast(0.dp)
            )
            .height(44.dp)
    )
}