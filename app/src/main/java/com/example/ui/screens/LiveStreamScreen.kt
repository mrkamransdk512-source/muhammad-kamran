package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.viewmodel.MainViewModel
import com.example.data.viewmodel.NavDestination
import com.example.ui.theme.KamranGold
import com.example.ui.theme.KamranRed

@Composable
fun LiveStreamScreen(
  viewModel: MainViewModel,
  modifier: Modifier = Modifier
) {
  val currentUser by viewModel.currentUser.collectAsState()
  var liveTitle by remember { mutableStateOf("") }
  var isBroadcasting by remember { mutableStateOf(false) }

  val liveChatMessages = remember {
    mutableStateListOf(
      "Elena V: Hey Kamran! Looking forward to this stream! 🔥",
      "Alex Tech: What cameras are you using tonight? 🎥",
      "Marco Rossi: Greetings from Italy! 🇮🇹",
      "Gamer_x9: Just dropped a Rose gift! 🌹"
    )
  }

  var liveInputText by remember { mutableStateOf("") }

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(Color.Black)
  ) {
    if (!isBroadcasting) {
      // Go Live Pre-Stream Configuration
      Column(
        modifier = Modifier
          .fillMaxSize()
          .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
      ) {
        Icon(
          imageVector = Icons.Filled.LiveTv,
          contentDescription = null,
          tint = KamranRed,
          modifier = Modifier.size(72.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
          text = "KamranTube Live Studio 🔴",
          color = Color.White,
          fontSize = 22.sp,
          fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          text = "Go live to 142.5K followers & earn instant virtual coin gifts!",
          color = Color.Gray,
          fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
          value = liveTitle,
          onValueChange = { liveTitle = it },
          placeholder = { Text("Add a title for your live stream...", color = Color.Gray) },
          modifier = Modifier
            .fillMaxWidth()
            .testTag("live_stream_title_input"),
          shape = RoundedCornerShape(16.dp),
          colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = Color(0xFF1E1E28),
            focusedContainerColor = Color(0xFF1E1E28),
            unfocusedTextColor = Color.White,
            focusedTextColor = Color.White
          )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
          onClick = {
            if (liveTitle.isNotBlank()) {
              viewModel.goLive(liveTitle, "Tech")
              isBroadcasting = true
            }
          },
          modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .testTag("start_live_stream_button"),
          colors = ButtonDefaults.buttonColors(containerColor = KamranRed),
          shape = RoundedCornerShape(26.dp)
        ) {
          Text("🔴 Go LIVE Now", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(onClick = { viewModel.selectNav(NavDestination.HOME) }) {
          Text("Cancel", color = Color.Gray)
        }
      }
    } else {
      // Active Live Stream Screen
      Box(modifier = Modifier.fillMaxSize()) {
        // Stream Background / Camera
        AsyncImage(
          model = "https://picsum.photos/seed/live_stream_bg/800/1200",
          contentDescription = null,
          modifier = Modifier.fillMaxSize()
        )

        // Top Stream Header Overlay
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(16.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = KamranRed
            ) {
              Text(
                text = "LIVE",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
              )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = Color.Black.copy(alpha = 0.6f)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(imageVector = Icons.Filled.Visibility, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("3,820 Viewers", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
              }
            }
          }

          IconButton(onClick = { isBroadcasting = false }) {
            Icon(imageVector = Icons.Filled.Close, contentDescription = "End Stream", tint = Color.White)
          }
        }

        // Live Comments Feed
        Column(
          modifier = Modifier
            .align(Alignment.BottomStart)
            .padding(start = 16.dp, end = 16.dp, bottom = 80.dp)
            .fillMaxWidth(0.85f)
        ) {
          LazyColumn(
            modifier = Modifier.height(200.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            items(liveChatMessages) { msg ->
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color.Black.copy(alpha = 0.55f)
              ) {
                Text(
                  text = msg,
                  color = Color.White,
                  fontSize = 13.sp,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(8.dp))

          Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
              value = liveInputText,
              onValueChange = { liveInputText = it },
              placeholder = { Text("Comment on live stream...", color = Color.Gray, fontSize = 13.sp) },
              modifier = Modifier.weight(1f),
              shape = RoundedCornerShape(20.dp),
              colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color.Black.copy(alpha = 0.6f),
                focusedContainerColor = Color.Black.copy(alpha = 0.6f),
                unfocusedTextColor = Color.White,
                focusedTextColor = Color.White
              )
            )
            Spacer(modifier = Modifier.width(6.dp))
            IconButton(onClick = {
              if (liveInputText.isNotBlank()) {
                liveChatMessages.add("You: $liveInputText")
                liveInputText = ""
              }
            }) {
              Icon(imageVector = Icons.Filled.Send, contentDescription = "Send", tint = KamranRed)
            }
          }
        }
      }
    }
  }
}
