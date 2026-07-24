package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.VideoEntity
import com.example.data.viewmodel.FeedTab
import com.example.data.viewmodel.MainViewModel
import com.example.data.viewmodel.NavDestination
import com.example.ui.components.*
import com.example.ui.theme.KamranRed

@Composable
fun HomeScreen(
  viewModel: MainViewModel,
  modifier: Modifier = Modifier
) {
  val currentTab by viewModel.currentFeedTab.collectAsState()
  val allVideos by viewModel.allVideos.collectAsState()
  val followingVideos by viewModel.followingVideos.collectAsState()
  val nearbyVideos by viewModel.nearbyVideos.collectAsState()
  val activeCommentsVidId by viewModel.activeCommentsVideoId.collectAsState()
  val comments by viewModel.activeVideoComments.collectAsState()
  val currentUser by viewModel.currentUser.collectAsState()

  var showShareSheetForVideo by remember { mutableStateOf<VideoEntity?>(null) }
  var showGiftSheetForVideo by remember { mutableStateOf<VideoEntity?>(null) }

  val feedList = when (currentTab) {
    FeedTab.FOR_YOU -> allVideos
    FeedTab.FOLLOWING -> followingVideos.ifEmpty { allVideos }
    FeedTab.TRENDING -> allVideos.sortedByDescending { it.likesCount }
    FeedTab.NEARBY -> nearbyVideos.ifEmpty { allVideos }
  }

  val pagerState = rememberPagerState(pageCount = { feedList.size.coerceAtLeast(1) })

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(Color.Black)
  ) {
    if (feedList.isNotEmpty()) {
      VerticalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
      ) { page ->
        val video = feedList[page % feedList.size]
        VideoPlayerOverlay(
          video = video,
          onLikeClick = { viewModel.toggleLike(video.id) },
          onCommentClick = { viewModel.openComments(video.id) },
          onBookmarkClick = { viewModel.toggleBookmark(video.id) },
          onRepostClick = { viewModel.toggleRepost(video.id) },
          onShareClick = { showShareSheetForVideo = video },
          onGiftClick = { showGiftSheetForVideo = video },
          onFollowClick = { viewModel.toggleFollow(video.creatorId) }
        )
      }
    } else {
      Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
      ) {
        Text(
          text = "No videos available in ${currentTab.label} feed.",
          color = Color.White,
          fontSize = 16.sp
        )
      }
    }

    // Top Header Tabs (Live Stream, Following, For You, Nearby, Search)
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .padding(horizontal = 16.dp, vertical = 8.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      IconButton(
        onClick = { viewModel.selectNav(NavDestination.LIVE) },
        modifier = Modifier.testTag("go_live_button")
      ) {
        Icon(
          imageVector = Icons.Filled.LiveTv,
          contentDescription = "Live",
          tint = KamranRed,
          modifier = Modifier.size(28.dp)
        )
      }

      Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        FeedTab.entries.forEach { tab ->
          val isSelected = currentTab == tab
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.clickable { viewModel.setFeedTab(tab) }
          ) {
            Text(
              text = tab.label,
              color = if (isSelected) Color.White else Color.White.copy(alpha = 0.6f),
              fontSize = if (isSelected) 17.sp else 15.sp,
              fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            )
            if (isSelected) {
              Box(
                modifier = Modifier
                  .padding(top = 2.dp)
                  .width(20.dp)
                  .height(3.dp)
                  .background(KamranRed, shape = RoundedCornerShape(2.dp))
              )
            }
          }
        }
      }

      IconButton(onClick = { viewModel.selectNav(NavDestination.DISCOVER) }) {
        Icon(
          imageVector = Icons.Filled.Search,
          contentDescription = "Search",
          tint = Color.White,
          modifier = Modifier.size(28.dp)
        )
      }
    }

    // Bottom Sheets
    if (activeCommentsVidId != null) {
      CommentBottomSheet(
        comments = comments,
        onClose = { viewModel.closeComments() },
        onSendComment = { text ->
          viewModel.postComment(activeCommentsVidId!!, text)
        }
      )
    }

    if (showShareSheetForVideo != null) {
      ShareBottomSheet(
        video = showShareSheetForVideo!!,
        onClose = { showShareSheetForVideo = null },
        onActionSelected = { action ->
          if (action == "repost") viewModel.toggleRepost(showShareSheetForVideo!!.id)
        }
      )
    }

    if (showGiftSheetForVideo != null) {
      GiftBottomSheet(
        userCoins = currentUser?.coinsBalance ?: 0,
        onClose = { showGiftSheetForVideo = null },
        onSendGift = { gift ->
          viewModel.sendGift(showGiftSheetForVideo!!.id, gift.coinCost)
        }
      )
    }
  }
}
