package com.example.thedreameteamtwo

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.thedreameteamtwo.ui.theme.TheDreameTeamTwoTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TheDreameTeamTwoTheme() {
                MainUI()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainUI() {

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {

                Text(
                    text = "Navigation",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(16.dp)
                )

                Divider()

                DrawerItem("Home") {
                    scope.launch { drawerState.close() }
                }

                DrawerItem("Student 2") {
                    scope.launch { drawerState.close() }
                    context.startActivity(
                        Intent(context, StudentTwoActivity::class.java)
                    )
                }

                DrawerItem("Student 3") {
                    scope.launch { drawerState.close() }
                    context.startActivity(
                        Intent(context, StudentThreeActivity::class.java)
                    )
                }

                DrawerItem("Student 4") {
                    scope.launch { drawerState.close() }
                    context.startActivity(
                        Intent(context, StudentFourActivity::class.java)
                    )
                }

                DrawerItem("Student 5") {
                    scope.launch { drawerState.close() }
                    context.startActivity(
                        Intent(context, StudentFiveActivity::class.java)
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("The Dream Team") },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menu"
                            )
                        }
                    }
                )
            }
        ) { padding ->
            HomeContent(
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
fun HomeContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "WELCOME TO",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "THE DREAM TEAM",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Select a student using the menu ☰",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun DrawerItem(title: String, onClick: () -> Unit) {
    NavigationDrawerItem(
        label = { Text(title) },
        selected = false,
        onClick = onClick,
        modifier = Modifier.padding(horizontal = 12.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun StudentFiveScreenPreview5() {
    TheDreameTeamTwoTheme {
        StudentFiveScreen(
            onBackClick = {}
        )
    }
}
