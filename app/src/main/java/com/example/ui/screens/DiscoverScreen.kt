package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.example.data.viewmodel.MainViewModel
import com.example.ui.components.formatCount
import com.example.ui.theme.KamranCyan
import com.example.ui.theme.KamranRed
import com.example.ui.theme.KamranVerifiedBlue

@Composable
fun DiscoverScreen(
  viewModel: MainViewModel,
  modifier: Modifier = Modifier
) {
  val searchQuery by viewModel.searchQuery.collectAsState()
  val selectedCategory by viewModel.selectedCategory.collectAsState()
  val allVideos by viewModel.allVideos.collectAsState()

  val categories = listOf("All", "Tech", "Dance", "Food", "Gaming", "Comedy", "Music", "Fitness")

  val filteredVideos = remember(searchQuery, selectedCategory, allVideos) {
    allVideos.filter { video ->
      val matchesCat = if (selectedCategory == "All") true else video.category.equals(selectedCategory, ignoreCase = true)
      val matchesQuery = if (searchQuery.isBlank()) true else {
        video.title.contains(searchQuery, ignoreCase = true) ||
        video.caption.contains(searchQuery, ignoreCase = true) ||
        video.hashtags.contains(searchQuery, ignoreCase = true) ||
        video.creatorUsername.contains(searchQuery, ignoreCase = true)
      }
      matchesCat && matchesQuery
    }
  }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .statusBarsPadding()
  ) {
    // Top Search Header
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      OutlinedTextField(
        value = searchQuery,
        onValueChange = { viewModel.searchQuery.value = it },
        placeholder = { Text("Search users, videos, sounds...", fontSize = 14.sp) },
        leadingIcon = {
          Icon(imageVector = Icons.Filled.Search, contentDescription = null, tint = KamranRed)
        },
        trailingIcon = {
          if (searchQuery.isNotEmpty()) {
            IconButton(onClick = { viewModel.searchQuery.value = "" }) {
              Icon(imageVector = Icons.Filled.Clear, contentDescription = "Clear")
            }
          }
        },
        modifier = Modifier
          .weight(1f)
          .testTag("discover_search_bar"),
        shape = RoundedCornerShape(24.dp),
        colors = OutlinedTextFieldDefaults.colors(
          unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
          focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant
        )
      )
    }

    // Category Pills
    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      contentPadding = PaddingValues(horizontal = 16.dp),
      modifier = Modifier.padding(bottom = 12.dp)
    ) {
      items(categories) { category ->
        val isSelected = selectedCategory == category
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = if (isSelected) KamranRed else MaterialTheme.colorScheme.surfaceVariant,
          modifier = Modifier.clickable { viewModel.selectedCategory.value = category }
        ) {
          Text(
            text = category,
            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
          )
        }
      }
    }

    if (searchQuery.isBlank() && selectedCategory == "All") {
      // Trending Carousels
      LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 80.dp)
      ) {
        item {
          // Banner Banner Card
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = KamranCyan.copy(alpha = 0.15f),
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp, vertical = 8.dp)
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "🔥 #KamranTubeCreatorChallenge",
                  fontWeight = FontWeight.Bold,
                  fontSize = 16.sp,
                  color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = "Publish short videos using licensed audio & win $10,000 creator grant!",
                  fontSize = 12.sp,
                  color = Color.Gray
                )
              }
              Button(
                onClick = { /* Join Challenge */ },
                colors = ButtonDefaults.buttonColors(containerColor = KamranRed),
                shape = RoundedCornerShape(20.dp)
              ) {
                Text("Join", fontSize = 12.sp, color = Color.White)
              }
            }
          }
        }

        item {
          SectionHeader(title = "🔥 Trending Hashtags", subtitle = "Most watched short video topics today")
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
          ) {
            items(allVideos) { video ->
              TrendingVideoCard(video = video)
            }
          }
        }

        item {
          SectionHeader(title = "📍 Trending Nearby", subtitle = "Local creators in San Francisco, CA")
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
          ) {
            items(allVideos.filter { it.isNearby }) { video ->
              TrendingVideoCard(video = video)
            }
          }
        }
      }
    } else {
      // Search Results Grid
      LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(16.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        items(filteredVideos, key = { it.id }) { video ->
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
              .height(260.dp)
              .clickable { /* Open video */ }
          ) {
            Box(modifier = Modifier.fillMaxSize()) {
              AsyncImage(
                model = video.thumbnailUrl,
                contentDescription = video.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
              )
              Box(
                modifier = Modifier
                  .fillMaxSize()
                  .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                      colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                    )
                  )
              )
              Column(
                modifier = Modifier
                  .align(Alignment.BottomStart)
                  .padding(10.dp)
              ) {
                Text(
                  text = video.title,
                  color = Color.White,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  maxLines = 2
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                  AsyncImage(
                    model = video.creatorAvatarUrl,
                    contentDescription = null,
                    modifier = Modifier
                      .size(20.dp)
                      .clip(CircleShape)
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Text(
                    text = "@${video.creatorUsername}",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 11.sp,
                    maxLines = 1
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun SectionHeader(title: String, subtitle: String) {
  Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
    Text(
      text = title,
      fontWeight = FontWeight.Bold,
      fontSize = 16.sp,
      color = MaterialTheme.colorScheme.onSurface
    )
    Text(
      text = subtitle,
      fontSize = 12.sp,
      color = Color.Gray
    )
  }
}

@Composable
private fun TrendingVideoCard(video: com.example.data.local.VideoEntity) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = MaterialTheme.colorScheme.surfaceVariant,
    modifier = Modifier
      .width(130.dp)
      .height(200.dp)
  ) {
    Box(modifier = Modifier.fillMaxSize()) {
      AsyncImage(
        model = video.thumbnailUrl,
        contentDescription = video.title,
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
      )
      Box(
        modifier = Modifier
          .fillMaxSize()
          .background(
            androidx.compose.ui.graphics.Brush.verticalGradient(
              colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.75f))
            )
          )
      )
      Column(
        modifier = Modifier
          .align(Alignment.BottomStart)
          .padding(8.dp)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Filled.PlayArrow,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(12.dp)
          )
          Spacer(modifier = Modifier.width(2.dp))
          Text(
            text = formatCount(video.viewsCount),
            color = Color.White,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
          )
        }
        Text(
          text = video.title,
          color = Color.White,
          fontSize = 11.sp,
          maxLines = 2
        )
      }
    }
  }
}
