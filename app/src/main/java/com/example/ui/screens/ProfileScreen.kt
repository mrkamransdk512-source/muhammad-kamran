package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.viewmodel.MainViewModel
import com.example.data.viewmodel.NavDestination
import com.example.ui.components.formatCount
import com.example.ui.theme.KamranCyan
import com.example.ui.theme.KamranGold
import com.example.ui.theme.KamranRed
import com.example.ui.theme.KamranVerifiedBlue

@Composable
fun ProfileScreen(
  viewModel: MainViewModel,
  modifier: Modifier = Modifier
) {
  val currentUser by viewModel.currentUser.collectAsState()
  val allVideos by viewModel.allVideos.collectAsState()
  val drafts by viewModel.drafts.collectAsState()

  var selectedTab by remember { mutableStateOf(0) } // 0 = My Videos, 1 = Liked, 2 = Saved, 3 = Drafts

  val userVideos = remember(allVideos, currentUser) {
    allVideos.filter { it.creatorId == currentUser?.id || it.creatorUsername == currentUser?.username }
  }

  val likedVideos = remember(allVideos) {
    allVideos.filter { it.isLiked }
  }

  val savedVideos = remember(allVideos) {
    allVideos.filter { it.isBookmarked }
  }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .statusBarsPadding()
  ) {
    // Top Bar
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 8.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "@${currentUser?.username ?: "kamran_official"}",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = MaterialTheme.colorScheme.onSurface
      )

      Row {
        IconButton(
          onClick = { viewModel.selectNav(NavDestination.STUDIO) },
          modifier = Modifier.testTag("open_creator_studio_button")
        ) {
          Icon(imageVector = Icons.Filled.QueryStats, contentDescription = "Creator Studio", tint = KamranGold)
        }
        IconButton(
          onClick = { viewModel.selectNav(NavDestination.ADMIN) },
          modifier = Modifier.testTag("open_admin_panel_button")
        ) {
          Icon(imageVector = Icons.Filled.AdminPanelSettings, contentDescription = "Admin Panel", tint = KamranRed)
        }
        IconButton(
          onClick = { viewModel.selectNav(NavDestination.SETTINGS) },
          modifier = Modifier.testTag("open_settings_button")
        ) {
          Icon(imageVector = Icons.Filled.Settings, contentDescription = "Settings")
        }
      }
    }

    // Profile Info Header
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Box(contentAlignment = Alignment.BottomEnd) {
        AsyncImage(
          model = currentUser?.avatarUrl ?: "https://picsum.photos/seed/kamran/200/200",
          contentDescription = null,
          modifier = Modifier
            .size(88.dp)
            .clip(CircleShape),
          contentScale = ContentScale.Crop
        )

        if (currentUser?.isVerified == true) {
          Surface(
            shape = CircleShape,
            color = KamranVerifiedBlue,
            modifier = Modifier.size(24.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.Verified,
              contentDescription = "Verified",
              tint = Color.White,
              modifier = Modifier.padding(3.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      Text(
        text = currentUser?.displayName ?: "Kamran SDK",
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        color = MaterialTheme.colorScheme.onSurface
      )

      Spacer(modifier = Modifier.height(12.dp))

      // Stats Bar (Following | Followers | Likes | Earnings)
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
      ) {
        ProfileStatItem(count = formatCount(currentUser?.followingCount ?: 380), label = "Following")
        ProfileStatItem(count = formatCount(currentUser?.followersCount ?: 142500), label = "Followers")
        ProfileStatItem(count = formatCount(currentUser?.likesCount ?: 2890000), label = "Likes")
        ProfileStatItem(count = "$${currentUser?.totalEarningsUsd ?: 4820.75}", label = "Earnings")
      }

      Spacer(modifier = Modifier.height(12.dp))

      Text(
        text = currentUser?.bio ?: "🚀 Founder @ KamranTube | Tech & Short-Video Creator",
        fontSize = 13.sp,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(horizontal = 16.dp)
      )

      Spacer(modifier = Modifier.height(12.dp))

      // Buttons Row (Edit Profile & Creator Studio)
      Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Button(
          onClick = { viewModel.selectNav(NavDestination.STUDIO) },
          colors = ButtonDefaults.buttonColors(containerColor = KamranRed),
          shape = RoundedCornerShape(20.dp),
          modifier = Modifier.weight(1f)
        ) {
          Icon(imageVector = Icons.Filled.Analytics, contentDescription = null, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text("Creator Studio", fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }

        OutlinedButton(
          onClick = { viewModel.selectNav(NavDestination.AUTH) },
          shape = RoundedCornerShape(20.dp),
          modifier = Modifier.weight(1f)
        ) {
          Icon(imageVector = Icons.Filled.Person, contentDescription = null, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text("Switch Account", fontSize = 13.sp)
        }
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Video Tabs Header
    TabRow(
      selectedTabIndex = selectedTab,
      containerColor = MaterialTheme.colorScheme.surface,
      contentColor = KamranRed
    ) {
      Tab(
        selected = selectedTab == 0,
        onClick = { selectedTab = 0 },
        icon = { Icon(imageVector = Icons.Filled.GridOn, contentDescription = "Videos") }
      )
      Tab(
        selected = selectedTab == 1,
        onClick = { selectedTab = 1 },
        icon = { Icon(imageVector = Icons.Filled.FavoriteBorder, contentDescription = "Liked") }
      )
      Tab(
        selected = selectedTab == 2,
        onClick = { selectedTab = 2 },
        icon = { Icon(imageVector = Icons.Filled.BookmarkBorder, contentDescription = "Saved") }
      )
      Tab(
        selected = selectedTab == 3,
        onClick = { selectedTab = 3 },
        icon = { Icon(imageVector = Icons.Filled.Lock, contentDescription = "Drafts") }
      )
    }

    // Grid Content
    val displayList = when (selectedTab) {
      0 -> userVideos
      1 -> likedVideos
      2 -> savedVideos
      else -> emptyList()
    }

    if (selectedTab == 3) {
      // Drafts List
      LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        items(drafts) { draft ->
          Surface(
            shape = RoundedCornerShape(4.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
              .height(160.dp)
              .padding(2.dp)
          ) {
            Box(
              modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
              contentAlignment = Alignment.Center
            ) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(imageVector = Icons.Filled.Drafts, contentDescription = null, tint = KamranGold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = draft.caption, fontSize = 11.sp, maxLines = 2, fontWeight = FontWeight.Bold)
              }
            }
          }
        }
      }
    } else {
      LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        items(displayList) { video ->
          Surface(
            shape = RoundedCornerShape(4.dp),
            modifier = Modifier.height(160.dp)
          ) {
            Box(modifier = Modifier.fillMaxSize()) {
              AsyncImage(
                model = video.thumbnailUrl,
                contentDescription = video.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
              )
              Row(
                modifier = Modifier
                  .align(Alignment.BottomStart)
                  .padding(4.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Filled.PlayArrow,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(12.dp)
                )
                Text(
                  text = formatCount(video.viewsCount),
                  color = Color.White,
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Bold
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun ProfileStatItem(count: String, label: String) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Text(
      text = count,
      fontWeight = FontWeight.Bold,
      fontSize = 16.sp,
      color = MaterialTheme.colorScheme.onSurface
    )
    Text(
      text = label,
      fontSize = 11.sp,
      color = Color.Gray
    )
  }
}
