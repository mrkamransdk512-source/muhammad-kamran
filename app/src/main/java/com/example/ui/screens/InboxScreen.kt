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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.local.MessageEntity
import com.example.data.local.NotificationEntity
import com.example.data.viewmodel.MainViewModel
import com.example.ui.theme.KamranCyan
import com.example.ui.theme.KamranRed

@Composable
fun InboxScreen(
  viewModel: MainViewModel,
  modifier: Modifier = Modifier
) {
  var selectedTab by remember { mutableStateOf(0) } // 0 = Notifications, 1 = Direct Chat
  val notifications by viewModel.notifications.collectAsState()
  val messages by viewModel.activeChatMessages.collectAsState()
  var chatInputText by remember { mutableStateOf("") }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .statusBarsPadding()
  ) {
    // Top Tabs Header
    TabRow(
      selectedTabIndex = selectedTab,
      containerColor = MaterialTheme.colorScheme.surface,
      contentColor = KamranRed
    ) {
      Tab(
        selected = selectedTab == 0,
        onClick = { selectedTab = 0 },
        text = { Text("Notifications (${notifications.size})", fontWeight = FontWeight.Bold) },
        modifier = Modifier.testTag("inbox_notifications_tab")
      )
      Tab(
        selected = selectedTab == 1,
        onClick = { selectedTab = 1 },
        text = { Text("Direct Messages", fontWeight = FontWeight.Bold) },
        modifier = Modifier.testTag("inbox_chat_tab")
      )
    }

    if (selectedTab == 0) {
      // Notifications Feed
      LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        items(notifications, key = { it.id }) { notif ->
          NotificationRow(notification = notif)
        }
      }
    } else {
      // Direct Messaging Chat Window
      Column(modifier = Modifier.fillMaxSize()) {
        // Chat Header
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          AsyncImage(
            model = "https://picsum.photos/seed/alex/200/200",
            contentDescription = null,
            modifier = Modifier
              .size(40.dp)
              .clip(CircleShape)
          )
          Spacer(modifier = Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(text = "Alex Tech", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(text = "Online • Verified Creator", fontSize = 12.sp, color = KamranCyan)
          }
          IconButton(onClick = { /* Block / Options */ }) {
            Icon(imageVector = Icons.Filled.MoreVert, contentDescription = "Options")
          }
        }

        HorizontalDivider()

        // Messages list
        LazyColumn(
          modifier = Modifier
            .weight(1f)
            .padding(horizontal = 16.dp),
          contentPadding = PaddingValues(vertical = 12.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          items(messages, key = { it.id }) { msg ->
            ChatMessageBubble(message = msg)
          }
        }

        // Chat Input Bar
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          IconButton(onClick = {
            viewModel.sendMessage("🎤 [Voice Note 0:12]", mediaType = "VOICE")
          }) {
            Icon(imageVector = Icons.Filled.Mic, contentDescription = "Voice Note", tint = KamranCyan)
          }

          IconButton(onClick = {
            viewModel.sendMessage("Image Attachment", mediaType = "IMAGE", mediaUrl = "https://picsum.photos/seed/attachment/400/300")
          }) {
            Icon(imageVector = Icons.Filled.Image, contentDescription = "Image Attachment", tint = KamranCyan)
          }

          OutlinedTextField(
            value = chatInputText,
            onValueChange = { chatInputText = it },
            placeholder = { Text("Send direct message...", fontSize = 14.sp) },
            modifier = Modifier
              .weight(1f)
              .testTag("chat_input_field"),
            shape = RoundedCornerShape(24.dp)
          )

          Spacer(modifier = Modifier.width(8.dp))

          IconButton(
            onClick = {
              if (chatInputText.isNotBlank()) {
                viewModel.sendMessage(chatInputText)
                chatInputText = ""
              }
            },
            modifier = Modifier.testTag("chat_send_button")
          ) {
            Icon(imageVector = Icons.Filled.Send, contentDescription = "Send", tint = KamranRed)
          }
        }
      }
    }
  }
}

@Composable
private fun NotificationRow(notification: NotificationEntity) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = MaterialTheme.colorScheme.surfaceVariant,
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      AsyncImage(
        model = notification.actorAvatar,
        contentDescription = notification.actorName,
        modifier = Modifier
          .size(44.dp)
          .clip(CircleShape)
      )
      Spacer(modifier = Modifier.width(12.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = notification.actorName,
          fontWeight = FontWeight.Bold,
          fontSize = 14.sp,
          color = MaterialTheme.colorScheme.onSurface
        )
        Text(
          text = notification.message,
          fontSize = 12.sp,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
      Icon(
        imageVector = when (notification.type) {
          "LIKE" -> Icons.Filled.Favorite
          "COMMENT" -> Icons.Filled.Comment
          "FOLLOW" -> Icons.Filled.PersonAdd
          "LIVE" -> Icons.Filled.LiveTv
          else -> Icons.Filled.Notifications
        },
        contentDescription = null,
        tint = KamranRed,
        modifier = Modifier.size(20.dp)
      )
    }
  }
}

@Composable
private fun ChatMessageBubble(message: MessageEntity) {
  val isMe = message.senderId == "current_user"

  Box(
    modifier = Modifier.fillMaxWidth(),
    contentAlignment = if (isMe) Alignment.CenterEnd else Alignment.CenterStart
  ) {
    Surface(
      shape = RoundedCornerShape(
        topStart = 16.dp,
        topEnd = 16.dp,
        bottomStart = if (isMe) 16.dp else 2.dp,
        bottomEnd = if (isMe) 2.dp else 16.dp
      ),
      color = if (isMe) KamranRed else MaterialTheme.colorScheme.surfaceVariant,
      modifier = Modifier.widthIn(max = 280.dp)
    ) {
      Column(modifier = Modifier.padding(12.dp)) {
        if (!isMe) {
          Text(
            text = message.senderName,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = KamranCyan
          )
          Spacer(modifier = Modifier.height(2.dp))
        }

        if (message.mediaType == "IMAGE" && message.mediaUrl != null) {
          AsyncImage(
            model = message.mediaUrl,
            contentDescription = null,
            modifier = Modifier
              .fillMaxWidth()
              .height(140.dp)
              .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
          )
          Spacer(modifier = Modifier.height(4.dp))
        }

        Text(
          text = message.text,
          fontSize = 14.sp,
          color = if (isMe) Color.White else MaterialTheme.colorScheme.onSurface
        )
      }
    }
  }
}
