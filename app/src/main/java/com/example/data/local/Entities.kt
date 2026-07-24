package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
  @PrimaryKey val id: String,
  val username: String,
  val displayName: String,
  val avatarUrl: String,
  val bio: String,
  val isVerified: Boolean = false,
  val isPrivate: Boolean = false,
  val followersCount: Int = 0,
  val followingCount: Int = 0,
  val likesCount: Int = 0,
  val coinsBalance: Int = 500,
  val totalEarningsUsd: Double = 1245.50,
  val authProvider: String = "Google",
  val is2FAEnabled: Boolean = false,
  val monetizationTier: String = "Creator Partner"
)

@Entity(tableName = "videos")
data class VideoEntity(
  @PrimaryKey val id: String,
  val creatorId: String,
  val creatorUsername: String,
  val creatorDisplayName: String,
  val creatorAvatarUrl: String,
  val creatorIsVerified: Boolean = false,
  val title: String,
  val caption: String,
  val hashtags: String,
  val soundTitle: String,
  val soundAuthor: String,
  val durationSec: Int = 15,
  val videoUrl: String,
  val thumbnailUrl: String,
  val category: String = "Trending",
  val location: String = "San Francisco, CA",
  val likesCount: Int = 0,
  val commentsCount: Int = 0,
  val sharesCount: Int = 0,
  val viewsCount: Int = 0,
  val bookmarksCount: Int = 0,
  val repostsCount: Int = 0,
  val isLiked: Boolean = false,
  val isBookmarked: Boolean = false,
  val isReposted: Boolean = false,
  val isFollowingCreator: Boolean = false,
  val timestamp: Long = System.currentTimeMillis(),
  val isNearby: Boolean = false,
  val aiSafetyScore: Float = 0.98f,
  val isFlagged: Boolean = false
)

@Entity(tableName = "comments")
data class CommentEntity(
  @PrimaryKey val id: String,
  val videoId: String,
  val userId: String,
  val username: String,
  val avatarUrl: String,
  val isVerified: Boolean = false,
  val text: String,
  val likesCount: Int = 0,
  val isLiked: Boolean = false,
  val timestamp: Long = System.currentTimeMillis(),
  val parentId: String? = null
)

@Entity(tableName = "messages")
data class MessageEntity(
  @PrimaryKey val id: String,
  val chatId: String,
  val senderId: String,
  val senderName: String,
  val senderAvatar: String,
  val text: String,
  val mediaType: String = "TEXT", // TEXT, IMAGE, VOICE, VIDEO
  val mediaUrl: String? = null,
  val timestamp: Long = System.currentTimeMillis(),
  val isRead: Boolean = false
)

@Entity(tableName = "drafts")
data class DraftEntity(
  @PrimaryKey val id: String,
  val caption: String,
  val durationSec: Int = 30,
  val selectedFilter: String = "Vibrant",
  val speed: Float = 1.0f,
  val soundTitle: String = "Original Sound - KamranTube",
  val hashtags: String = "#Draft #KamranTube",
  val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "notifications")
data class NotificationEntity(
  @PrimaryKey val id: String,
  val type: String, // LIKE, COMMENT, FOLLOW, MENTION, LIVE
  val actorName: String,
  val actorAvatar: String,
  val message: String,
  val targetId: String? = null,
  val timestamp: Long = System.currentTimeMillis(),
  val isRead: Boolean = false
)

@Entity(tableName = "live_streams")
data class LiveStreamEntity(
  @PrimaryKey val id: String,
  val hostId: String,
  val hostName: String,
  val hostAvatar: String,
  val title: String,
  val category: String = "Gaming",
  val viewersCount: Int = 1420,
  val giftsTotalCoins: Int = 3200,
  val isLive: Boolean = true
)

@Entity(tableName = "reports")
data class ReportEntity(
  @PrimaryKey val id: String,
  val videoId: String,
  val videoTitle: String,
  val reason: String,
  val reportedBy: String,
  val status: String = "PENDING", // PENDING, RESOLVED, DISMISSED
  val timestamp: Long = System.currentTimeMillis()
)
