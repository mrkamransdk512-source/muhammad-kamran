package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FavoriteBorder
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
import com.example.data.local.CommentEntity
import com.example.ui.theme.KamranRed
import com.example.ui.theme.KamranVerifiedBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentBottomSheet(
  comments: List<CommentEntity>,
  onClose: () -> Unit,
  onSendComment: (String) -> Unit
) {
  var inputText by remember { mutableStateOf("") }

  val aiSuggestions = listOf(
    "Awesome video! 🔥",
    "Where is this located? 📍",
    "Can't wait for Part 2! 🚀",
    "Mind blowing quality 🤯"
  )

  ModalBottomSheet(
    onDismissRequest = onClose,
    containerColor = MaterialTheme.colorScheme.surface,
    scrimColor = Color.Black.copy(alpha = 0.6f)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .heightIn(max = 550.dp)
        .padding(horizontal = 16.dp)
    ) {
      // Header
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "${comments.size} Comments",
          fontSize = 16.sp,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface
        )
        IconButton(onClick = onClose) {
          Icon(
            imageVector = Icons.Filled.Close,
            contentDescription = "Close",
            tint = MaterialTheme.colorScheme.onSurface
          )
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)

      // Comments list
      if (comments.isEmpty()) {
        Box(
          modifier = Modifier
            .weight(1f)
            .fillMaxWidth(),
          contentAlignment = Alignment.Center
        ) {
          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
              imageVector = Icons.Filled.ChatBubbleOutline,
              contentDescription = null,
              tint = Color.Gray,
              modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
              text = "No comments yet. Be the first to comment!",
              color = Color.Gray,
              fontSize = 14.sp
            )
          }
        }
      } else {
        LazyColumn(
          modifier = Modifier
            .weight(1f)
            .padding(vertical = 8.dp),
          verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
          items(comments, key = { it.id }) { comment ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.Top
            ) {
              AsyncImage(
                model = comment.avatarUrl,
                contentDescription = comment.username,
                modifier = Modifier
                  .size(40.dp)
                  .clip(CircleShape)
              )
              Spacer(modifier = Modifier.width(12.dp))
              Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Text(
                    text = "@${comment.username}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                  )
                  if (comment.isVerified) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                      imageVector = Icons.Filled.Verified,
                      contentDescription = null,
                      tint = KamranVerifiedBlue,
                      modifier = Modifier.size(14.dp)
                    )
                  }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                  text = comment.text,
                  fontSize = 14.sp,
                  color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Text(
                    text = "Reply",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Gray,
                    modifier = Modifier.clickable { inputText = "@${comment.username} " }
                  )
                }
              }
              IconButton(onClick = { /* like comment */ }) {
                Icon(
                  imageVector = if (comment.isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                  contentDescription = null,
                  tint = if (comment.isLiked) KamranRed else Color.Gray,
                  modifier = Modifier.size(18.dp)
                )
              }
            }
          }
        }
      }

      // AI Suggestion Chips
      LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(vertical = 6.dp)
      ) {
        items(aiSuggestions) { chip ->
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.clickable {
              inputText = chip
            }
          ) {
            Text(
              text = chip,
              fontSize = 12.sp,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
              color = MaterialTheme.colorScheme.onSurface
            )
          }
        }
      }

      // Comment input box
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        OutlinedTextField(
          value = inputText,
          onValueChange = { inputText = it },
          placeholder = { Text("Add a comment...", fontSize = 14.sp) },
          modifier = Modifier
            .weight(1f)
            .testTag("comment_input_field"),
          shape = RoundedCornerShape(24.dp),
          colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant
          )
        )
        Spacer(modifier = Modifier.width(8.dp))
        IconButton(
          onClick = {
            if (inputText.isNotBlank()) {
              onSendComment(inputText)
              inputText = ""
            }
          },
          modifier = Modifier.testTag("send_comment_button")
        ) {
          Icon(
            imageVector = Icons.Filled.Send,
            contentDescription = "Send",
            tint = KamranRed
          )
        }
      }
    }
  }
}
