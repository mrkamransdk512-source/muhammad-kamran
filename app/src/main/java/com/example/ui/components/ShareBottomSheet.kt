package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.VideoEntity
import com.example.ui.theme.KamranCyan
import com.example.ui.theme.KamranRed

data class ShareAction(
  val id: String,
  val label: String,
  val icon: ImageVector,
  val color: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShareBottomSheet(
  video: VideoEntity,
  onClose: () -> Unit,
  onActionSelected: (String) -> Unit
) {
  val topShareApps = listOf(
    ShareAction("repost", "Repost", Icons.Filled.Repeat, KamranCyan),
    ShareAction("duet", "Duet", Icons.Filled.Flip, KamranRed),
    ShareAction("stitch", "Stitch", Icons.Filled.ContentCut, Color(0xFFFF9800)),
    ShareAction("qr", "QR Profile", Icons.Filled.QrCode, Color(0xFF9C27B0))
  )

  val bottomActions = listOf(
    ShareAction("copy", "Copy Link", Icons.Filled.Link, Color.Gray),
    ShareAction("save", "Save Video", Icons.Filled.Download, Color.Gray),
    ShareAction("favorite", "Add Favorites", Icons.Filled.Bookmark, Color.Gray),
    ShareAction("report", "Report", Icons.Filled.Flag, Color(0xFFE53935))
  )

  ModalBottomSheet(
    onDismissRequest = onClose,
    containerColor = MaterialTheme.colorScheme.surface
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
    ) {
      Text(
        text = "Share to",
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(bottom = 16.dp)
      )

      // Top Interactive KamranTube Features
      LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(bottom = 16.dp)
      ) {
        items(topShareApps) { action ->
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
              .clickable {
                onActionSelected(action.id)
                onClose()
              }
              .testTag("share_action_${action.id}")
          ) {
            Surface(
              shape = CircleShape,
              color = action.color.copy(alpha = 0.2f),
              modifier = Modifier.size(52.dp)
            ) {
              Icon(
                imageVector = action.icon,
                contentDescription = action.label,
                tint = action.color,
                modifier = Modifier
                  .padding(12.dp)
                  .fillMaxSize()
              )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = action.label,
              fontSize = 12.sp,
              color = MaterialTheme.colorScheme.onSurface
            )
          }
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
      Spacer(modifier = Modifier.height(16.dp))

      // Utility actions
      LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(bottom = 16.dp)
      ) {
        items(bottomActions) { action ->
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.clickable {
              onActionSelected(action.id)
              onClose()
            }
          ) {
            Surface(
              shape = CircleShape,
              color = MaterialTheme.colorScheme.surfaceVariant,
              modifier = Modifier.size(48.dp)
            ) {
              Icon(
                imageVector = action.icon,
                contentDescription = action.label,
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                  .padding(12.dp)
                  .fillMaxSize()
              )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = action.label,
              fontSize = 11.sp,
              color = MaterialTheme.colorScheme.onSurface
            )
          }
        }
      }
    }
  }
}
