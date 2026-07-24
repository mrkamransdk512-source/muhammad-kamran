package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.viewmodel.MainViewModel
import com.example.data.viewmodel.NavDestination
import com.example.ui.theme.KamranRed

@Composable
fun SettingsScreen(
  viewModel: MainViewModel,
  modifier: Modifier = Modifier
) {
  val isDarkTheme by viewModel.isDarkMode.collectAsState()
  var is2FAEnabled by remember { mutableStateOf(true) }
  var isPrivateAccount by remember { mutableStateOf(false) }

  var showLegalDialogTitle by remember { mutableStateOf<String?>(null) }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .statusBarsPadding()
      .verticalScroll(rememberScrollState())
      .padding(16.dp)
  ) {
    // Header
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      IconButton(onClick = { viewModel.selectNav(NavDestination.PROFILE) }) {
        Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Back")
      }
      Text(
        text = "Settings & Privacy",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = MaterialTheme.colorScheme.onSurface
      )
      Box(modifier = Modifier.size(24.dp))
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Preferences Section
    SettingsSectionTitle("Appearance & Security")

    SettingsToggleRow(
      title = "Dark Theme Mode",
      desc = "Enable dark background for feeds",
      icon = Icons.Filled.DarkMode,
      checked = isDarkTheme,
      onCheckedChange = { viewModel.toggleDarkMode() },
      testTag = "toggle_dark_theme_switch"
    )

    SettingsToggleRow(
      title = "Two-Factor Authentication (2FA)",
      desc = "Protect account with SMS/Authenticator OTP",
      icon = Icons.Filled.Security,
      checked = is2FAEnabled,
      onCheckedChange = { is2FAEnabled = it },
      testTag = "toggle_2fa_switch"
    )

    SettingsToggleRow(
      title = "Private Account Mode",
      desc = "Only approved followers can view videos",
      icon = Icons.Filled.Lock,
      checked = isPrivateAccount,
      onCheckedChange = { isPrivateAccount = it },
      testTag = "toggle_private_account_switch"
    )

    Spacer(modifier = Modifier.height(20.dp))

    // Legal & Community Section
    SettingsSectionTitle("Legal Policies & Compliance")

    SettingsLinkRow(title = "Privacy Policy (GDPR)", icon = Icons.Filled.Policy) {
      showLegalDialogTitle = "Privacy Policy"
    }

    SettingsLinkRow(title = "Terms of Service", icon = Icons.Filled.Gavel) {
      showLegalDialogTitle = "Terms of Service"
    }

    SettingsLinkRow(title = "Copyright Policy & DMCA", icon = Icons.Filled.Copyright) {
      showLegalDialogTitle = "Copyright Policy"
    }

    SettingsLinkRow(title = "Community Guidelines", icon = Icons.Filled.Group) {
      showLegalDialogTitle = "Community Guidelines"
    }

    Spacer(modifier = Modifier.height(20.dp))

    // Account Actions
    SettingsSectionTitle("Account Management")

    Button(
      onClick = { /* Export GDPR data */ },
      colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
      shape = RoundedCornerShape(12.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      Icon(imageVector = Icons.Filled.Download, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface)
      Spacer(modifier = Modifier.width(8.dp))
      Text("Export My Data (GDPR)", color = MaterialTheme.colorScheme.onSurface)
    }

    Spacer(modifier = Modifier.height(8.dp))

    OutlinedButton(
      onClick = { viewModel.selectNav(NavDestination.AUTH) },
      colors = ButtonDefaults.outlinedButtonColors(contentColor = KamranRed),
      shape = RoundedCornerShape(12.dp),
      modifier = Modifier
        .fillMaxWidth()
        .testTag("delete_account_button")
    ) {
      Icon(imageVector = Icons.Filled.Delete, contentDescription = null, tint = KamranRed)
      Spacer(modifier = Modifier.width(8.dp))
      Text("Request Account Deletion", color = KamranRed, fontWeight = FontWeight.Bold)
    }

    Spacer(modifier = Modifier.height(80.dp))
  }

  // Legal Dialog
  if (showLegalDialogTitle != null) {
    AlertDialog(
      onDismissRequest = { showLegalDialogTitle = null },
      title = { Text(showLegalDialogTitle!!, fontWeight = FontWeight.Bold) },
      text = {
        Text(
          "KamranTube is committed to privacy, secure content moderation, and user data protection under GDPR compliance. All uploaded video assets are processed securely with AI content safety scanners.",
          fontSize = 13.sp
        )
      },
      confirmButton = {
        TextButton(onClick = { showLegalDialogTitle = null }) {
          Text("I Agree", fontWeight = FontWeight.Bold)
        }
      }
    )
  }
}

@Composable
private fun SettingsSectionTitle(title: String) {
  Text(
    text = title,
    fontWeight = FontWeight.Bold,
    fontSize = 14.sp,
    color = KamranRed,
    modifier = Modifier.padding(vertical = 8.dp)
  )
}

@Composable
private fun SettingsToggleRow(
  title: String,
  desc: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  checked: Boolean,
  onCheckedChange: (Boolean) -> Unit,
  testTag: String
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = MaterialTheme.colorScheme.surfaceVariant,
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 4.dp)
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Icon(imageVector = icon, contentDescription = null, tint = KamranRed)
      Spacer(modifier = Modifier.width(12.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(text = desc, fontSize = 11.sp, color = Color.Gray)
      }
      Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = Modifier.testTag(testTag)
      )
    }
  }
}

@Composable
private fun SettingsLinkRow(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = MaterialTheme.colorScheme.surfaceVariant,
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 4.dp)
      .clickable { onClick() }
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Icon(imageVector = icon, contentDescription = null, tint = KamranRed)
      Spacer(modifier = Modifier.width(12.dp))
      Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.weight(1f))
      Icon(imageVector = Icons.Filled.ChevronRight, contentDescription = null, tint = Color.Gray)
    }
  }
}
