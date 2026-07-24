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
import com.example.ui.theme.KamranCyan
import com.example.ui.theme.KamranGold
import com.example.ui.theme.KamranRed

@Composable
fun CreatorStudioScreen(
  viewModel: MainViewModel,
  modifier: Modifier = Modifier
) {
  val currentUser by viewModel.currentUser.collectAsState()

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .statusBarsPadding()
      .verticalScroll(rememberScrollState())
      .padding(16.dp)
  ) {
    // Top Bar
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      IconButton(onClick = { viewModel.selectNav(NavDestination.PROFILE) }) {
        Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Back")
      }
      Text(
        text = "Creator Studio & Monetization",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = MaterialTheme.colorScheme.onSurface
      )
      IconButton(onClick = { /* Export PDF Report */ }) {
        Icon(imageVector = Icons.Filled.Download, contentDescription = "Export")
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Total Revenue Banner Card
    Surface(
      shape = RoundedCornerShape(16.dp),
      color = KamranGold,
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(modifier = Modifier.padding(20.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(text = "Estimated Earnings (30 Days)", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Text(
              text = "$${currentUser?.totalEarningsUsd ?: 4820.75}",
              color = Color.Black,
              fontSize = 32.sp,
              fontWeight = FontWeight.Bold
            )
          }
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color.Black
          ) {
            Text(
              text = currentUser?.monetizationTier ?: "Gold Partner",
              color = KamranGold,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
            )
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
          onClick = { /* Request Cashout */ },
          colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
          shape = RoundedCornerShape(20.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("request_payout_button")
        ) {
          Icon(imageVector = Icons.Filled.AccountBalance, contentDescription = null, tint = KamranGold)
          Spacer(modifier = Modifier.width(8.dp))
          Text("Request Instant Payout", color = Color.White, fontWeight = FontWeight.Bold)
        }
      }
    }

    Spacer(modifier = Modifier.height(20.dp))

    // Analytics Cards Grid
    Text(text = "Audience & Video Performance", fontWeight = FontWeight.Bold, fontSize = 16.sp)
    Spacer(modifier = Modifier.height(12.dp))

    Row(
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      StudioMetricCard(title = "Total Views", value = "2.4M", change = "+18.4%", color = KamranRed, modifier = Modifier.weight(1f))
      StudioMetricCard(title = "Watch Time", value = "48,200 hrs", change = "+24.1%", color = KamranCyan, modifier = Modifier.weight(1f))
    }

    Spacer(modifier = Modifier.height(12.dp))

    Row(
      horizontalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      StudioMetricCard(title = "New Followers", value = "+12,850", change = "+12.0%", color = KamranGold, modifier = Modifier.weight(1f))
      StudioMetricCard(title = "Live Gifts", value = "18,400 Coins", change = "+35.2%", color = Color(0xFF9C27B0), modifier = Modifier.weight(1f))
    }

    Spacer(modifier = Modifier.height(24.dp))

    // Monetization Streams Breakdown
    Text(text = "Monetization Channels Active", fontWeight = FontWeight.Bold, fontSize = 16.sp)
    Spacer(modifier = Modifier.height(12.dp))

    MonetizationChannelItem(title = "Google AdMob & Native In-Feed Ads", desc = "Earning $1.85 CPM per 1,000 view impressions", isEnabled = true)
    MonetizationChannelItem(title = "Live Stream Gifts & Virtual Coins", desc = "70% creator share on live stream gift drops", isEnabled = true)
    MonetizationChannelItem(title = "KamranTube Premium Subscription Share", desc = "Revenue share from ad-free subscriber views", isEnabled = true)
    MonetizationChannelItem(title = "Referral Bonus Program", desc = "Earn $5 for every new creator onboarded", isEnabled = true)

    Spacer(modifier = Modifier.height(80.dp))
  }
}

@Composable
private fun StudioMetricCard(
  title: String,
  value: String,
  change: String,
  color: Color,
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = MaterialTheme.colorScheme.surfaceVariant,
    modifier = modifier
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Text(text = title, fontSize = 12.sp, color = Color.Gray)
      Spacer(modifier = Modifier.height(4.dp))
      Text(text = value, fontSize = 20.sp, fontWeight = FontWeight.Bold)
      Spacer(modifier = Modifier.height(4.dp))
      Text(text = change, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = color)
    }
  }
}

@Composable
private fun MonetizationChannelItem(title: String, desc: String, isEnabled: Boolean) {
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
      Icon(imageVector = Icons.Filled.CheckCircle, contentDescription = null, tint = KamranCyan)
      Spacer(modifier = Modifier.width(12.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        Text(text = desc, fontSize = 11.sp, color = Color.Gray)
      }
      Switch(checked = isEnabled, onCheckedChange = {})
    }
  }
}
