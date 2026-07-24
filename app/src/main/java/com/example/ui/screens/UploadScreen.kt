package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import com.example.data.viewmodel.MainViewModel
import com.example.ui.theme.KamranCyan
import com.example.ui.theme.KamranGold
import com.example.ui.theme.KamranRed

@Composable
fun UploadScreen(
  viewModel: MainViewModel,
  modifier: Modifier = Modifier
) {
  val title by viewModel.uploadTitle.collectAsState()
  val caption by viewModel.uploadCaption.collectAsState()
  val hashtags by viewModel.uploadHashtags.collectAsState()
  val category by viewModel.uploadCategory.collectAsState()
  val durationSec by viewModel.uploadDurationSec.collectAsState()
  val selectedFilter by viewModel.uploadFilter.collectAsState()
  val speed by viewModel.uploadSpeed.collectAsState()
  val soundTitle by viewModel.uploadSoundTitle.collectAsState()
  val isGeneratingAi by viewModel.isGeneratingAiCaption.collectAsState()

  val durations = listOf(15, 30, 60, 180, 600)
  val speeds = listOf(0.5f, 1.0f, 2.0f, 3.0f)
  val filters = listOf("Vibrant", "Cyberpunk", "Film Noir", "Sunset Glow", "Vintage")
  val categories = listOf("Tech", "Dance", "Food", "Gaming", "Comedy", "Music", "Fitness")
  val sounds = listOf(
    "Original Sound - Kamran SDK",
    "KamranBeat - Midnight Groove",
    "Acoustic Sunset - Chill Acoustic",
    "Cyberpunk Synthwave - Bass Boosted"
  )

  var showMusicPicker by remember { mutableStateOf(false) }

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
      Text(
        text = "KamranTube Studio 📹",
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        color = MaterialTheme.colorScheme.onSurface
      )
      OutlinedButton(
        onClick = { viewModel.saveDraft() },
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.testTag("save_draft_button")
      ) {
        Icon(imageVector = Icons.Filled.Bookmark, contentDescription = null, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text("Save Draft", fontSize = 12.sp)
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Video Camera Viewfinder Simulator Box
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(240.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(Color.Black),
      contentAlignment = Alignment.Center
    ) {
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
          imageVector = Icons.Filled.Videocam,
          contentDescription = null,
          tint = KamranRed,
          modifier = Modifier.size(56.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          text = "Camera Active • Filter: $selectedFilter • Speed: ${speed}x",
          color = Color.White,
          fontSize = 13.sp,
          fontWeight = FontWeight.SemiBold
        )
      }

      // Duration Overlay Pill
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = KamranRed,
        modifier = Modifier
          .align(Alignment.TopEnd)
          .padding(12.dp)
      ) {
        Text(
          text = if (durationSec >= 60) "${durationSec / 60} min" else "${durationSec}s",
          color = Color.White,
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Duration Selector
    Text(
      text = "Video Duration",
      fontWeight = FontWeight.Bold,
      fontSize = 14.sp,
      color = MaterialTheme.colorScheme.onSurface
    )
    Row(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      modifier = Modifier.padding(vertical = 8.dp)
    ) {
      durations.forEach { d ->
        val isSelected = durationSec == d
        val label = if (d >= 60) "${d / 60}m" else "${d}s"
        Surface(
          shape = RoundedCornerShape(16.dp),
          color = if (isSelected) KamranRed else MaterialTheme.colorScheme.surfaceVariant,
          modifier = Modifier.clickable { viewModel.uploadDurationSec.value = d }
        ) {
          Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Speed & Filter Selectors
    Text(
      text = "Filters & Speed Control",
      fontWeight = FontWeight.Bold,
      fontSize = 14.sp,
      color = MaterialTheme.colorScheme.onSurface
    )
    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      modifier = Modifier.padding(vertical = 8.dp)
    ) {
      items(filters) { f ->
        val isSelected = selectedFilter == f
        Surface(
          shape = RoundedCornerShape(16.dp),
          color = if (isSelected) KamranCyan else MaterialTheme.colorScheme.surfaceVariant,
          modifier = Modifier.clickable { viewModel.uploadFilter.value = f }
        ) {
          Text(
            text = f,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.Black else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Sound Library Picker Row
    Surface(
      shape = RoundedCornerShape(12.dp),
      color = MaterialTheme.colorScheme.surfaceVariant,
      modifier = Modifier
        .fillMaxWidth()
        .clickable { showMusicPicker = !showMusicPicker }
    ) {
      Row(
        modifier = Modifier.padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(imageVector = Icons.Filled.MusicNote, contentDescription = null, tint = KamranGold)
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text(text = "Music Track", fontSize = 11.sp, color = Color.Gray)
          Text(text = soundTitle, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
        Icon(imageVector = Icons.Filled.ChevronRight, contentDescription = null)
      }
    }

    if (showMusicPicker) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 8.dp)
      ) {
        sounds.forEach { snd ->
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .clickable {
                viewModel.uploadSoundTitle.value = snd
                showMusicPicker = false
              }
              .padding(vertical = 8.dp, horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(imageVector = Icons.Filled.GraphicEq, contentDescription = null, tint = KamranCyan)
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = snd, fontSize = 13.sp)
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Video Details Inputs
    OutlinedTextField(
      value = title,
      onValueChange = { viewModel.uploadTitle.value = it },
      label = { Text("Video Title") },
      modifier = Modifier
        .fillMaxWidth()
        .testTag("upload_title_input"),
      shape = RoundedCornerShape(12.dp)
    )

    Spacer(modifier = Modifier.height(12.dp))

    // AI Generator Button
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "Caption & Hashtags",
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp
      )

      Button(
        onClick = { viewModel.generateAiCaptionsAndHashtags() },
        colors = ButtonDefaults.buttonColors(containerColor = KamranCyan),
        enabled = !isGeneratingAi,
        modifier = Modifier.testTag("ai_generate_caption_button")
      ) {
        if (isGeneratingAi) {
          CircularProgressIndicator(modifier = Modifier.size(16.dp), color = Color.Black)
        } else {
          Icon(imageVector = Icons.Filled.AutoAwesome, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(4.dp))
          Text("AI Auto-Caption", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
      }
    }

    Spacer(modifier = Modifier.height(8.dp))

    OutlinedTextField(
      value = caption,
      onValueChange = { viewModel.uploadCaption.value = it },
      label = { Text("Caption") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    Spacer(modifier = Modifier.height(8.dp))

    OutlinedTextField(
      value = hashtags,
      onValueChange = { viewModel.uploadHashtags.value = it },
      label = { Text("Hashtags") },
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp)
    )

    Spacer(modifier = Modifier.height(24.dp))

    // Publish Button
    Button(
      onClick = { viewModel.publishVideo() },
      modifier = Modifier
        .fillMaxWidth()
        .height(52.dp)
        .testTag("publish_video_button"),
      colors = ButtonDefaults.buttonColors(containerColor = KamranRed),
      shape = RoundedCornerShape(26.dp)
    ) {
      Icon(imageVector = Icons.Filled.CloudUpload, contentDescription = null, tint = Color.White)
      Spacer(modifier = Modifier.width(8.dp))
      Text("Post Short Video", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }

    Spacer(modifier = Modifier.height(80.dp))
  }
}
