package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.example.ui.theme.KamranGold
import com.example.ui.theme.KamranRed

@Composable
fun AdminPanelScreen(
  viewModel: MainViewModel,
  modifier: Modifier = Modifier
) {
  val reports by viewModel.reports.collectAsState()
  val allVideos by viewModel.allVideos.collectAsState()

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .statusBarsPadding()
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
        text = "KamranTube Admin Panel 🛡️",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = MaterialTheme.colorScheme.onSurface
      )
      Box(modifier = Modifier.size(24.dp))
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Admin Metrics
    Row(
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      AdminCard(title = "Pending Reports", count = "${reports.size}", color = KamranRed, modifier = Modifier.weight(1f))
      AdminCard(title = "Total Videos", count = "${allVideos.size}", color = KamranCyan, modifier = Modifier.weight(1f))
      AdminCard(title = "Payout Requests", count = "3 Pending", color = KamranGold, modifier = Modifier.weight(1f))
    }

    Spacer(modifier = Modifier.height(20.dp))

    Text(text = "AI Safety Moderation Queue", fontWeight = FontWeight.Bold, fontSize = 16.sp)
    Spacer(modifier = Modifier.height(12.dp))

    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      items(reports) { report ->
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = MaterialTheme.colorScheme.surfaceVariant,
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(modifier = Modifier.padding(14.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(
                text = "Report #${report.id}",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = KamranRed
              )
              Text(
                text = report.status,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (report.status == "PENDING") KamranGold else KamranCyan
              )
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text(text = "Target: ${report.videoTitle}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(text = "Reason: ${report.reason}", fontSize = 12.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              Button(
                onClick = { viewModel.adminDeleteVideo(report.videoId) },
                colors = ButtonDefaults.buttonColors(containerColor = KamranRed),
                modifier = Modifier
                  .weight(1f)
                  .testTag("admin_delete_video_button")
              ) {
                Text("Delete Video", fontSize = 12.sp, color = Color.White)
              }

              OutlinedButton(
                onClick = { viewModel.adminBanUser("reported_user") },
                modifier = Modifier
                  .weight(1f)
                  .testTag("admin_ban_user_button")
              ) {
                Text("Ban Account", fontSize = 12.sp)
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun AdminCard(title: String, count: String, color: Color, modifier: Modifier = Modifier) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = MaterialTheme.colorScheme.surfaceVariant,
    modifier = modifier
  ) {
    Column(modifier = Modifier.padding(12.dp)) {
      Text(text = title, fontSize = 11.sp, color = Color.Gray)
      Spacer(modifier = Modifier.height(4.dp))
      Text(text = count, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = color)
    }
  }
}
