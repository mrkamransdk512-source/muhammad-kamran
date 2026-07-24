package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.viewmodel.NavDestination
import com.example.ui.theme.KamranCyan
import com.example.ui.theme.KamranRed

@Composable
fun BottomNavBar(
  currentNav: NavDestination,
  onNavSelected: (NavDestination) -> Unit,
  modifier: Modifier = Modifier
) {
  val isDarkSurface = currentNav == NavDestination.HOME

  Surface(
    color = if (isDarkSurface) Color.Black else MaterialTheme.colorScheme.surface,
    modifier = modifier.windowInsetsPadding(WindowInsets.navigationBars)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .height(60.dp),
      horizontalArrangement = Arrangement.SpaceAround,
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Home
      NavItem(
        iconFilled = Icons.Filled.Home,
        iconOutlined = Icons.Outlined.Home,
        label = "Home",
        isSelected = currentNav == NavDestination.HOME,
        isDark = isDarkSurface,
        onClick = { onNavSelected(NavDestination.HOME) },
        testTag = "nav_home_button"
      )

      // Discover
      NavItem(
        iconFilled = Icons.Filled.Explore,
        iconOutlined = Icons.Outlined.Explore,
        label = "Discover",
        isSelected = currentNav == NavDestination.DISCOVER,
        isDark = isDarkSurface,
        onClick = { onNavSelected(NavDestination.DISCOVER) },
        testTag = "nav_discover_button"
      )

      // Upload (+) Button with TikTok/KamranTube iconic dual pill style
      Box(
        modifier = Modifier
          .padding(horizontal = 4.dp)
          .clickable { onNavSelected(NavDestination.UPLOAD) }
          .testTag("nav_upload_button"),
        contentAlignment = Alignment.Center
      ) {
        Box(
          modifier = Modifier
            .width(48.dp)
            .height(32.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(
              Brush.horizontalGradient(
                colors = listOf(KamranCyan, KamranRed)
              )
            )
        )
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = if (isDarkSurface) Color.Black else Color.White,
          modifier = Modifier
            .width(40.dp)
            .height(30.dp)
        ) {
          Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Create",
            tint = if (isDarkSurface) Color.White else Color.Black,
            modifier = Modifier.padding(4.dp)
          )
        }
      }

      // Inbox
      NavItem(
        iconFilled = Icons.Filled.Chat,
        iconOutlined = Icons.Outlined.Chat,
        label = "Inbox",
        isSelected = currentNav == NavDestination.INBOX,
        isDark = isDarkSurface,
        onClick = { onNavSelected(NavDestination.INBOX) },
        testTag = "nav_inbox_button"
      )

      // Profile
      NavItem(
        iconFilled = Icons.Filled.Person,
        iconOutlined = Icons.Outlined.Person,
        label = "Profile",
        isSelected = currentNav == NavDestination.PROFILE,
        isDark = isDarkSurface,
        onClick = { onNavSelected(NavDestination.PROFILE) },
        testTag = "nav_profile_button"
      )
    }
  }
}

@Composable
private fun NavItem(
  iconFilled: androidx.compose.ui.graphics.vector.ImageVector,
  iconOutlined: androidx.compose.ui.graphics.vector.ImageVector,
  label: String,
  isSelected: Boolean,
  isDark: Boolean,
  onClick: () -> Unit,
  testTag: String
) {
  val activeColor = if (isDark) Color.White else KamranRed
  val inactiveColor = if (isDark) Color.Gray else Color.Gray

  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
    modifier = Modifier
      .clickable { onClick() }
      .testTag(testTag)
      .padding(horizontal = 12.dp, vertical = 4.dp)
  ) {
    Icon(
      imageVector = if (isSelected) iconFilled else iconOutlined,
      contentDescription = label,
      tint = if (isSelected) activeColor else inactiveColor,
      modifier = Modifier.size(24.dp)
    )
    Spacer(modifier = Modifier.height(2.dp))
    Text(
      text = label,
      fontSize = 10.sp,
      fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
      color = if (isSelected) activeColor else inactiveColor
    )
  }
}
