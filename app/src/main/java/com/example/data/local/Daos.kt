package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
  @Query("SELECT * FROM users WHERE id = :userId")
  fun getUserById(userId: String): Flow<UserEntity?>

  @Query("SELECT * FROM users WHERE id = :userId")
  suspend fun getUserByIdSync(userId: String): UserEntity?

  @Query("SELECT * FROM users WHERE username LIKE '%' || :query || '%' OR displayName LIKE '%' || :query || '%'")
  fun searchUsers(query: String): Flow<List<UserEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertUser(user: UserEntity)

  @Update
  suspend fun updateUser(user: UserEntity)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertUsers(users: List<UserEntity>)
}

@Dao
interface VideoDao {
  @Query("SELECT * FROM videos ORDER BY timestamp DESC")
  fun getAllVideos(): Flow<List<VideoEntity>>

  @Query("SELECT * FROM videos WHERE category = :category ORDER BY timestamp DESC")
  fun getVideosByCategory(category: String): Flow<List<VideoEntity>>

  @Query("SELECT * FROM videos WHERE isFollowingCreator = 1 ORDER BY timestamp DESC")
  fun getFollowingFeed(): Flow<List<VideoEntity>>

  @Query("SELECT * FROM videos WHERE isNearby = 1 ORDER BY timestamp DESC")
  fun getNearbyFeed(): Flow<List<VideoEntity>>

  @Query("SELECT * FROM videos WHERE creatorId = :creatorId ORDER BY timestamp DESC")
  fun getVideosByCreator(creatorId: String): Flow<List<VideoEntity>>

  @Query("SELECT * FROM videos WHERE isLiked = 1 ORDER BY timestamp DESC")
  fun getLikedVideos(): Flow<List<VideoEntity>>

  @Query("SELECT * FROM videos WHERE isBookmarked = 1 ORDER BY timestamp DESC")
  fun getBookmarkedVideos(): Flow<List<VideoEntity>>

  @Query("SELECT * FROM videos WHERE title LIKE '%' || :query || '%' OR caption LIKE '%' || :query || '%' OR hashtags LIKE '%' || :query || '%'")
  fun searchVideos(query: String): Flow<List<VideoEntity>>

  @Query("SELECT * FROM videos WHERE id = :videoId")
  suspend fun getVideoById(videoId: String): VideoEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertVideo(video: VideoEntity)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertVideos(videos: List<VideoEntity>)

  @Update
  suspend fun updateVideo(video: VideoEntity)

  @Query("DELETE FROM videos WHERE id = :videoId")
  suspend fun deleteVideo(videoId: String)
}

@Dao
interface CommentDao {
  @Query("SELECT * FROM comments WHERE videoId = :videoId ORDER BY timestamp DESC")
  fun getCommentsForVideo(videoId: String): Flow<List<CommentEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertComment(comment: CommentEntity)

  @Update
  suspend fun updateComment(comment: CommentEntity)

  @Query("DELETE FROM comments WHERE id = :commentId")
  suspend fun deleteComment(commentId: String)
}

@Dao
interface MessageDao {
  @Query("SELECT * FROM messages WHERE chatId = :chatId ORDER BY timestamp ASC")
  fun getMessagesForChat(chatId: String): Flow<List<MessageEntity>>

  @Query("SELECT * FROM messages GROUP BY chatId ORDER BY timestamp DESC")
  fun getRecentChats(): Flow<List<MessageEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertMessage(message: MessageEntity)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertMessages(messages: List<MessageEntity>)
}

@Dao
interface DraftDao {
  @Query("SELECT * FROM drafts ORDER BY updatedAt DESC")
  fun getAllDrafts(): Flow<List<DraftEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertDraft(draft: DraftEntity)

  @Query("DELETE FROM drafts WHERE id = :draftId")
  suspend fun deleteDraft(draftId: String)
}

@Dao
interface NotificationDao {
  @Query("SELECT * FROM notifications ORDER BY timestamp DESC")
  fun getAllNotifications(): Flow<List<NotificationEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertNotification(notification: NotificationEntity)

  @Query("UPDATE notifications SET isRead = 1")
  suspend fun markAllAsRead()
}

@Dao
interface LiveStreamDao {
  @Query("SELECT * FROM live_streams WHERE isLive = 1")
  fun getActiveLiveStreams(): Flow<List<LiveStreamEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertLiveStream(stream: LiveStreamEntity)

  @Update
  suspend fun updateLiveStream(stream: LiveStreamEntity)
}

@Dao
interface ReportDao {
  @Query("SELECT * FROM reports ORDER BY timestamp DESC")
  fun getAllReports(): Flow<List<ReportEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertReport(report: ReportEntity)

  @Update
  suspend fun updateReport(report: ReportEntity)
}
