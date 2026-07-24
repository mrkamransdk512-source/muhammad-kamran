package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.local.VideoEntity
import com.example.ui.theme.KamranCyan
import com.example.ui.theme.KamranGold
import com.example.ui.theme.KamranRed
import com.example.ui.theme.KamranVerifiedBlue

@Composable
fun VideoPlayerOverlay(
  video: VideoEntity,
  onLikeClick: () -> Unit,
  onCommentClick: () -> Unit,
  onBookmarkClick: () -> Unit,
  onRepostClick: () -> Unit,
  onShareClick: () -> Unit,
  onGiftClick: () -> Unit,
  onFollowClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  var isPlaying by remember { mutableStateOf(true) }

  // Rotating audio disk animation
  val infiniteTransition = rememberInfiniteTransition(label = "audio_disk")
  val diskRotation by infiniteTransition.animateFloat(
    initialValue = 0f,
    targetValue = 360f,
    animationSpec = infiniteRepeatable(
      animation = tween(4000, easing = LinearEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "rotation"
  )

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(Color.Black)
      .clickable { isPlaying = !isPlaying }
  ) {
    // Video Thumbnail / Background Player
    AsyncImage(
      model = video.thumbnailUrl,
      contentDescription = video.title,
      modifier = Modifier.fillMaxSize(),
      contentScale = ContentScale.Crop
    )

    // Play/Pause indicator overlay
    if (!isPlaying) {
      Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
      ) {
        Surface(
          shape = CircleShape,
          color = Color.Black.copy(alpha = 0.5f),
          modifier = Modifier.size(72.dp)
        ) {
          Icon(
            imageVector = Icons.Filled.PlayArrow,
            contentDescription = "Play",
            tint = Color.White,
            modifier = Modifier
              .padding(16.dp)
              .fillMaxSize()
          )
        }
      }
    }

    // Gradient Overlay for scannable UI
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(
              Color.Black.copy(alpha = 0.45f),
              Color.Transparent,
              Color.Black.copy(alpha = 0.75f)
            ),
            startY = 0f,
            endY = Float.POSITIVE_INFINITY
          )
        )
    )

    // Duration Chip at top right
    Surface(
      shape = RoundedCornerShape(12.dp),
      color = Color.Black.copy(alpha = 0.6f),
      modifier = Modifier
        .align(Alignment.TopEnd)
        .padding(top = 48.dp, end = 16.dp)
    ) {
      Row(
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(
          imageVector = Icons.Filled.Timer,
          contentDescription = null,
          tint = KamranCyan,
          modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = "${video.durationSec}s HD",
          color = Color.White,
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold
        )
      }
    }

    // Right Action Sidebar
    Column(
      modifier = Modifier
        .align(Alignment.BottomEnd)
        .padding(end = 12.dp, bottom = 80.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
      // Creator Avatar with Follow Button
      Box(contentAlignment = Alignment.BottomCenter) {
        AsyncImage(
          model = video.creatorAvatarUrl,
          contentDescription = video.creatorDisplayName,
          modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .clickable { onFollowClick() },
          contentScale = ContentScale.Crop
        )

        if (!video.isFollowingCreator) {
          Surface(
            shape = CircleShape,
            color = KamranRed,
            modifier = Modifier
              .offset(y = 10.dp)
              .size(22.dp)
              .clickable { onFollowClick() }
              .testTag("follow_creator_button")
          ) {
            Icon(
              imageVector = Icons.Filled.Add,
              contentDescription = "Follow",
              tint = Color.White,
              modifier = Modifier.padding(2.dp)
            )
          }
        } else {
          Surface(
            shape = CircleShape,
            color = KamranVerifiedBlue,
            modifier = Modifier
              .offset(y = 10.dp)
              .size(22.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.Check,
              contentDescription = "Following",
              tint = Color.White,
              modifier = Modifier.padding(3.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(6.dp))

      // Like Button
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(
          onClick = onLikeClick,
          modifier = Modifier.testTag("like_video_button")
        ) {
          Icon(
            imageVector = if (video.isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            contentDescription = "Like",
            tint = if (video.isLiked) KamranRed else Color.White,
            modifier = Modifier.size(34.dp)
          )
        }
        Text(
          text = formatCount(video.likesCount),
          color = Color.White,
          fontSize = 12.sp,
          fontWeight = FontWeight.SemiBold
        )
      }

      // Comment Button
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(
          onClick = onCommentClick,
          modifier = Modifier.testTag("comment_video_button")
        ) {
          Icon(
            imageVector = Icons.Filled.ModeComment,
            contentDescription = "Comments",
            tint = Color.White,
            modifier = Modifier.size(32.dp)
          )
        }
        Text(
          text = formatCount(video.commentsCount),
          color = Color.White,
          fontSize = 12.sp,
          fontWeight = FontWeight.SemiBold
        )
      }

      // Bookmark / Save
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(onClick = onBookmarkClick) {
          Icon(
            imageVector = if (video.isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
            contentDescription = "Bookmark",
            tint = if (video.isBookmarked) KamranGold else Color.White,
            modifier = Modifier.size(32.dp)
          )
        }
        Text(
          text = formatCount(video.bookmarksCount),
          color = Color.White,
          fontSize = 12.sp,
          fontWeight = FontWeight.SemiBold
        )
      }

      // Repost
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(onClick = onRepostClick) {
          Icon(
            imageVector = Icons.Filled.Repeat,
            contentDescription = "Repost",
            tint = if (video.isReposted) KamranCyan else Color.White,
            modifier = Modifier.size(30.dp)
          )
        }
        Text(
          text = formatCount(video.repostsCount),
          color = Color.White,
          fontSize = 12.sp,
          fontWeight = FontWeight.SemiBold
        )
      }

      // Share / Duet / Stitch
      IconButton(onClick = onShareClick) {
        Icon(
          imageVector = Icons.Filled.Share,
          contentDescription = "Share",
          tint = Color.White,
          modifier = Modifier.size(30.dp)
        )
      }

      // Virtual Coin Gift
      IconButton(onClick = onGiftClick) {
        Icon(
          imageVector = Icons.Filled.CardGiftcard,
          contentDescription = "Gift",
          tint = KamranGold,
          modifier = Modifier.size(30.dp)
        )
      }

      // Audio Vinyl Disk
      Box(
        modifier = Modifier
          .size(44.dp)
          .rotate(if (isPlaying) diskRotation else 0f)
          .clip(CircleShape)
          .background(Color.DarkGray)
          .padding(4.dp),
        contentAlignment = Alignment.Center
      ) {
        AsyncImage(
          model = video.creatorAvatarUrl,
          contentDescription = "Sound",
          modifier = Modifier
            .fillMaxSize()
            .clip(CircleShape),
          contentScale = ContentScale.Crop
        )
      }
    }

    // Bottom Left Information Area
    Column(
      modifier = Modifier
        .align(Alignment.BottomStart)
        .padding(start = 16.dp, end = 90.dp, bottom = 80.dp)
    ) {
      // Handle & Verified Badge
      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
          text = "@${video.creatorUsername}",
          color = Color.White,
          fontSize = 16.sp,
          fontWeight = FontWeight.Bold
        )
        if (video.creatorIsVerified) {
          Spacer(modifier = Modifier.width(4.dp))
          Icon(
            imageVector = Icons.Filled.Verified,
            contentDescription = "Verified",
            tint = KamranVerifiedBlue,
            modifier = Modifier.size(16.dp)
          )
        }

        Spacer(modifier = Modifier.width(8.dp))
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = Color.White.copy(alpha = 0.2f)
        ) {
          Text(
            text = video.category,
            color = Color.White,
            fontSize = 11.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(6.dp))

      // Title & Caption
      Text(
        text = video.title,
        color = Color.White,
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
      )

      if (video.caption.isNotBlank()) {
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = video.caption,
          color = Color.White.copy(alpha = 0.9f),
          fontSize = 13.sp,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )
      }

      // Hashtags
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = video.hashtags,
        color = KamranCyan,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold
      )

      // Audio Track
      Spacer(modifier = Modifier.height(8.dp))
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          imageVector = Icons.Filled.MusicNote,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "${video.soundTitle} • ${video.soundAuthor}",
          color = Color.White,
          fontSize = 12.sp,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }
    }
  }
}

fun formatCount(count: Int): String {
  return when {
    count >= 1_000_000 -> "%.1fM".format(count / 1_000_000.0)
    count >= 1_000 -> "%.1fK".format(count / 1_000.0)
    else -> count.toString()
  }
}
