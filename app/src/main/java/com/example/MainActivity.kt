package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.data.viewmodel.MainViewModel
import com.example.data.viewmodel.NavDestination
import com.example.ui.components.BottomNavBar
import com.example.ui.screens.*
import com.example.ui.theme.KamranTubeTheme

class MainActivity : ComponentActivity() {

  private val mainViewModel: MainViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    setContent {
      val isDarkMode by mainViewModel.isDarkMode.collectAsState()
      val currentNav by mainViewModel.currentNav.collectAsState()

      KamranTubeTheme(darkTheme = isDarkMode) {
        Scaffold(
          modifier = Modifier.fillMaxSize(),
          bottomBar = {
            if (currentNav == NavDestination.HOME ||
              currentNav == NavDestination.DISCOVER ||
              currentNav == NavDestination.INBOX ||
              currentNav == NavDestination.PROFILE
            ) {
              BottomNavBar(
                currentNav = currentNav,
                onNavSelected = { mainViewModel.selectNav(it) }
              )
            }
          }
        ) { innerPadding ->
          Box(
            modifier = Modifier
              .fillMaxSize()
              .padding(innerPadding)
          ) {
            when (currentNav) {
              NavDestination.HOME -> HomeScreen(viewModel = mainViewModel)
              NavDestination.DISCOVER -> DiscoverScreen(viewModel = mainViewModel)
              NavDestination.UPLOAD -> UploadScreen(viewModel = mainViewModel)
              NavDestination.INBOX -> InboxScreen(viewModel = mainViewModel)
              NavDestination.PROFILE -> ProfileScreen(viewModel = mainViewModel)
              NavDestination.STUDIO -> CreatorStudioScreen(viewModel = mainViewModel)
              NavDestination.LIVE -> LiveStreamScreen(viewModel = mainViewModel)
              NavDestination.ADMIN -> AdminPanelScreen(viewModel = mainViewModel)
              NavDestination.SETTINGS -> SettingsScreen(viewModel = mainViewModel)
              NavDestination.AUTH -> AuthScreen(viewModel = mainViewModel)
            }
          }
        }
      }
    }
  }
}
