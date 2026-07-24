package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.ui.theme.KamranCyan
import com.example.ui.theme.KamranRed

@Composable
fun AuthScreen(
  viewModel: MainViewModel,
  modifier: Modifier = Modifier
) {
  var emailText by remember { mutableStateOf("") }
  var phoneText by remember { mutableStateOf("") }
  var otpText by remember { mutableStateOf("") }
  var isPhoneOtpMode by remember { mutableStateOf(false) }
  var otpSent by remember { mutableStateOf(false) }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .statusBarsPadding()
      .padding(24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center
  ) {
    Icon(
      imageVector = Icons.Filled.PlayCircleFilled,
      contentDescription = null,
      tint = KamranRed,
      modifier = Modifier.size(64.dp)
    )
    Spacer(modifier = Modifier.height(12.dp))
    Text(
      text = "Welcome to KamranTube",
      fontSize = 24.sp,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurface
    )
    Text(
      text = "The Next-Gen Short-Video Platform",
      fontSize = 13.sp,
      color = Color.Gray
    )

    Spacer(modifier = Modifier.height(32.dp))

    if (!isPhoneOtpMode) {
      OutlinedTextField(
        value = emailText,
        onValueChange = { emailText = it },
        label = { Text("Email Address") },
        modifier = Modifier
          .fillMaxWidth()
          .testTag("auth_email_input"),
        shape = RoundedCornerShape(12.dp)
      )

      Spacer(modifier = Modifier.height(16.dp))

      Button(
        onClick = { viewModel.selectNav(NavDestination.HOME) },
        modifier = Modifier
          .fillMaxWidth()
          .height(48.dp)
          .testTag("login_email_button"),
        colors = ButtonDefaults.buttonColors(containerColor = KamranRed),
        shape = RoundedCornerShape(24.dp)
      ) {
        Text("Continue with Email", fontWeight = FontWeight.Bold, color = Color.White)
      }

      Spacer(modifier = Modifier.height(16.dp))
      HorizontalDivider()
      Spacer(modifier = Modifier.height(16.dp))

      // Social Auth Buttons
      SocialAuthButton(label = "Continue with Google", icon = Icons.Filled.AccountCircle, onClick = { viewModel.selectNav(NavDestination.HOME) })
      Spacer(modifier = Modifier.height(8.dp))
      SocialAuthButton(label = "Continue with Phone & OTP", icon = Icons.Filled.Phone, onClick = { isPhoneOtpMode = true })
    } else {
      if (!otpSent) {
        OutlinedTextField(
          value = phoneText,
          onValueChange = { phoneText = it },
          label = { Text("Phone Number (+1...)") },
          modifier = Modifier
            .fillMaxWidth()
            .testTag("auth_phone_input"),
          shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
          onClick = { otpSent = true },
          modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .testTag("send_otp_button"),
          colors = ButtonDefaults.buttonColors(containerColor = KamranCyan),
          shape = RoundedCornerShape(24.dp)
        ) {
          Text("Send OTP Code", fontWeight = FontWeight.Bold, color = Color.Black)
        }
      } else {
        OutlinedTextField(
          value = otpText,
          onValueChange = { otpText = it },
          label = { Text("6-Digit OTP Code") },
          modifier = Modifier
            .fillMaxWidth()
            .testTag("auth_otp_input"),
          shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
          onClick = { viewModel.selectNav(NavDestination.HOME) },
          modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .testTag("verify_otp_button"),
          colors = ButtonDefaults.buttonColors(containerColor = KamranRed),
          shape = RoundedCornerShape(24.dp)
        ) {
          Text("Verify & Login", fontWeight = FontWeight.Bold, color = Color.White)
        }
      }

      Spacer(modifier = Modifier.height(16.dp))
      TextButton(onClick = { isPhoneOtpMode = false; otpSent = false }) {
        Text("Back to Email Login", color = Color.Gray)
      }
    }
  }
}

@Composable
private fun SocialAuthButton(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
  OutlinedButton(
    onClick = onClick,
    modifier = Modifier
      .fillMaxWidth()
      .height(48.dp),
    shape = RoundedCornerShape(24.dp)
  ) {
    Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(20.dp))
    Spacer(modifier = Modifier.width(12.dp))
    Text(text = label, fontWeight = FontWeight.SemiBold)
  }
}
