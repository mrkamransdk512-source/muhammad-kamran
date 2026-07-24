package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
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
import com.example.ui.theme.KamranGold
import com.example.ui.theme.KamranRed

data class VirtualGiftItem(
  val id: String,
  val name: String,
  val coinCost: Int,
  val icon: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GiftBottomSheet(
  userCoins: Int,
  onClose: () -> Unit,
  onSendGift: (VirtualGiftItem) -> Unit
) {
  val gifts = remember {
    listOf(
      VirtualGiftItem("g1", "Rose 🌹", 10, "🌹"),
      VirtualGiftItem("g2", "Fire 🔥", 50, "🔥"),
      VirtualGiftItem("g3", "Heart 💖", 100, "💖"),
      VirtualGiftItem("g4", "Diamond 💎", 250, "💎"),
      VirtualGiftItem("g5", "Sports Car 🏎️", 500, "🏎️"),
      VirtualGiftItem("g6", "Rocket 🚀", 1000, "🚀"),
      VirtualGiftItem("g7", "Kamran Crown 👑", 2500, "👑"),
      VirtualGiftItem("g8", "Galaxy Castle 🏰", 5000, "🏰")
    )
  }

  var selectedGift by remember { mutableStateOf(gifts[0]) }

  ModalBottomSheet(
    onDismissRequest = onClose,
    containerColor = MaterialTheme.colorScheme.surface
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
    ) {
      // Top bar
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Filled.MonetizationOn,
            contentDescription = null,
            tint = KamranGold,
            modifier = Modifier.size(24.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "$userCoins Coins",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurface
          )
        }

        Surface(
          shape = RoundedCornerShape(16.dp),
          color = KamranGold,
          modifier = Modifier.clickable { /* Recharge Coins */ }
        ) {
          Text(
            text = "+ Recharge",
            color = Color.Black,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.height(200.dp)
      ) {
        items(gifts) { gift ->
          val isSelected = selectedGift.id == gift.id
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = if (isSelected) KamranRed.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
              .border(
                width = if (isSelected) 2.dp else 0.dp,
                color = if (isSelected) KamranRed else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
              )
              .clickable { selectedGift = gift }
          ) {
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              modifier = Modifier.padding(8.dp)
            ) {
              Text(text = gift.icon, fontSize = 28.sp)
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = gift.name,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1
              )
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Filled.MonetizationOn,
                  contentDescription = null,
                  tint = KamranGold,
                  modifier = Modifier.size(10.dp)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Text(
                  text = "${gift.coinCost}",
                  fontSize = 10.sp,
                  color = Color.Gray
                )
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      Button(
        onClick = {
          onSendGift(selectedGift)
          onClose()
        },
        modifier = Modifier
          .fillMaxWidth()
          .height(48.dp)
          .testTag("send_virtual_gift_button"),
        colors = ButtonDefaults.buttonColors(containerColor = KamranRed),
        shape = RoundedCornerShape(24.dp)
      ) {
        Text(
          text = "Send ${selectedGift.name} (${selectedGift.coinCost} Coins)",
          color = Color.White,
          fontWeight = FontWeight.Bold,
          fontSize = 15.sp
        )
      }
    }
  }
}
