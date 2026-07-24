package com.example.data.repository

import com.example.data.local.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class KamranTubeRepository(
  private val db: AppDatabase
) {
  val userDao = db.userDao()
  val videoDao = db.videoDao()
  val commentDao = db.commentDao()
  val messageDao = db.messageDao()
  val draftDao = db.draftDao()
  val notificationDao = db.notificationDao()
  val liveStreamDao = db.liveStreamDao()
  val reportDao = db.reportDao()

  suspend fun initializeSeedDataIfNeeded() {
    val existingUser = userDao.getUserByIdSync("current_user")
    if (existingUser == null) {
      val currentUser = UserEntity(
        id = "current_user",
        username = "kamran_official",
        displayName = "Kamran SDK",
        avatarUrl = "https://picsum.photos/seed/kamran/200/200",
        bio = "🚀 Founder @ KamranTube | Tech & Short-Video Creator | San Francisco",
        isVerified = true,
        isPrivate = false,
        followersCount = 142500,
        followingCount = 380,
        likesCount = 2890000,
        coinsBalance = 1500,
        totalEarningsUsd = 4820.75,
        authProvider = "Google",
        is2FAEnabled = true,
        monetizationTier = "Gold Partner"
      )
      userDao.insertUser(currentUser)

      val initialUsers = listOf(
        UserEntity("user_tech", "tech_explorer", "Alex Tech", "https://picsum.photos/seed/alex/200/200", "Reviewing futuristic AI gadgets", isVerified = true, followersCount = 89000),
        UserEntity("user_dance", "dance_queen", "Elena V", "https://picsum.photos/seed/elena/200/200", "Choreographer & Trend setter 🔥", isVerified = true, followersCount = 340000),
        UserEntity("user_chef", "chef_gourmet", "Marco Rossi", "https://picsum.photos/seed/marco/200/200", "Mastering 60-second artisan pasta", isVerified = false, followersCount = 45000),
        UserEntity("user_gamer", "cyber_ninja", "Liam X", "https://picsum.photos/seed/liam/200/200", "Pro Esports clips & strategy", isVerified = true, followersCount = 210000)
      )
      userDao.insertUsers(initialUsers)

      val seedVideos = listOf(
        VideoEntity(
          id = "vid_1",
          creatorId = "user_tech",
          creatorUsername = "tech_explorer",
          creatorDisplayName = "Alex Tech",
          creatorAvatarUrl = "https://picsum.photos/seed/alex/200/200",
          creatorIsVerified = true,
          title = "Unboxing the World's Smallest AI Hologram Projector! 🤯",
          caption = "This tiny cylinder projects crisp 3D holograms right from your phone screen!",
          hashtags = "#KamranTube #TechTok #AI #Hologram #FutureTech",
          soundTitle = "Original Audio - Tech Explorer",
          soundAuthor = "Alex Tech",
          durationSec = 30,
          videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
          thumbnailUrl = "https://picsum.photos/seed/v1/400/800",
          category = "Tech",
          location = "San Jose, CA",
          likesCount = 84200,
          commentsCount = 1240,
          sharesCount = 5300,
          viewsCount = 310000,
          bookmarksCount = 9200,
          repostsCount = 410,
          isLiked = false,
          isFollowingCreator = false,
          isNearby = true
        ),
        VideoEntity(
          id = "vid_2",
          creatorId = "user_dance",
          creatorUsername = "dance_queen",
          creatorDisplayName = "Elena V",
          creatorAvatarUrl = "https://picsum.photos/seed/elena/200/200",
          creatorIsVerified = true,
          title = "New Viral Dance Challenge! 💃🔥 Can you hit these steps?",
          caption = "Tag your dance partner and try this routine! Duets are OPEN! 💥",
          hashtags = "#KamranTube #DanceChallenge #Viral #ForYou #FYP",
          soundTitle = "KamranBeat - Midnight Groove (Official)",
          soundAuthor = "KamranTube Music Library",
          durationSec = 15,
          videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4",
          thumbnailUrl = "https://picsum.photos/seed/v2/400/800",
          category = "Dance",
          location = "Los Angeles, CA",
          likesCount = 215000,
          commentsCount = 4820,
          sharesCount = 18200,
          viewsCount = 1250000,
          bookmarksCount = 31000,
          repostsCount = 1290,
          isLiked = true,
          isFollowingCreator = true,
          isNearby = false
        ),
        VideoEntity(
          id = "vid_3",
          creatorId = "user_chef",
          creatorUsername = "chef_gourmet",
          creatorDisplayName = "Marco Rossi",
          creatorAvatarUrl = "https://picsum.photos/seed/marco/200/200",
          creatorIsVerified = false,
          title = "Creamy Truffle Cacio e Pepe in 60 Seconds 🍝✨",
          caption = "The secret is emulsifying pasta water with aged Pecorino Romano and fresh black truffle butter!",
          hashtags = "#KamranTube #Foodie #ItalianChef #Recipe #CookingClips",
          soundTitle = "Acoustic Sunset - Chill Acoustic",
          soundAuthor = "KamranTube Licensed Track",
          durationSec = 60,
          videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4",
          thumbnailUrl = "https://picsum.photos/seed/v3/400/800",
          category = "Food",
          location = "San Francisco, CA",
          likesCount = 62400,
          commentsCount = 890,
          sharesCount = 3400,
          viewsCount = 198000,
          bookmarksCount = 14200,
          repostsCount = 280,
          isLiked = false,
          isFollowingCreator = false,
          isNearby = true
        ),
        VideoEntity(
          id = "vid_4",
          creatorId = "user_gamer",
          creatorUsername = "cyber_ninja",
          creatorDisplayName = "Liam X",
          creatorAvatarUrl = "https://picsum.photos/seed/liam/200/200",
          creatorIsVerified = true,
          title = "1v5 Clutch in Esports Finals! 🎯 Squad Wipe!",
          caption = "No armor left, 12 HP remaining, and 5 seconds on the defuse clock! Insane moment!",
          hashtags = "#KamranTube #Gamer #Clutch #Esports #CyberNinja",
          soundTitle = "Cyberpunk Synthwave - Bass Boosted",
          soundAuthor = "KamranTube Gaming Audio",
          durationSec = 180,
          videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4",
          thumbnailUrl = "https://picsum.photos/seed/v4/400/800",
          category = "Gaming",
          location = "Seattle, WA",
          likesCount = 129000,
          commentsCount = 2150,
          sharesCount = 7800,
          viewsCount = 680000,
          bookmarksCount = 8900,
          repostsCount = 830,
          isLiked = false,
          isFollowingCreator = true,
          isNearby = false
        )
      )
      videoDao.insertVideos(seedVideos)

      val seedComments = listOf(
        CommentEntity("c_1", "vid_1", "user_dance", "dance_queen", "https://picsum.photos/seed/elena/200/200", true, "Whoa I need one of these in my studio!! 😱", 42, false),
        CommentEntity("c_2", "vid_1", "user_chef", "chef_gourmet", "https://picsum.photos/seed/marco/200/200", false, "Can it project 3D recipe guides onto the kitchen counter?", 18, false),
        CommentEntity("c_3", "vid_2", "user_tech", "tech_explorer", "https://picsum.photos/seed/alex/200/200", true, "The transition at 0:08 was seamless! 🔥", 128, true),
        CommentEntity("c_4", "vid_3", "current_user", "kamran_official", "https://picsum.photos/seed/kamran/200/200", true, "Making this for dinner tonight! Great tip on pasta water! 🍝", 54, true)
      )
      for (c in seedComments) commentDao.insertComment(c)

      val seedMessages = listOf(
        MessageEntity("m_1", "chat_tech", "user_tech", "Alex Tech", "https://picsum.photos/seed/alex/200/200", "Hey Kamran! Loved your latest video on Creator Studio monetization! 🚀", "TEXT", null, System.currentTimeMillis() - 3600000, true),
        MessageEntity("m_2", "chat_tech", "current_user", "Kamran SDK", "https://picsum.photos/seed/kamran/200/200", "Thanks Alex! We just added new referral bonuses & live gift payouts too!", "TEXT", null, System.currentTimeMillis() - 1800000, true),
        MessageEntity("m_3", "chat_dance", "user_dance", "Elena V", "https://picsum.photos/seed/elena/200/200", "Check out this duet choreography draft!", "IMAGE", "https://picsum.photos/seed/v2/400/800", System.currentTimeMillis() - 900000, false)
      )
      messageDao.insertMessages(seedMessages)

      val seedNotifications = listOf(
        NotificationEntity("n_1", "LIKE", "Elena V", "https://picsum.photos/seed/elena/200/200", "liked your video 'Building KamranTube Short-Video Engine'", "vid_2", System.currentTimeMillis() - 1200000),
        NotificationEntity("n_2", "FOLLOW", "Marco Rossi", "https://picsum.photos/seed/marco/200/200", "started following you", null, System.currentTimeMillis() - 3600000),
        NotificationEntity("n_3", "LIVE", "Alex Tech", "https://picsum.photos/seed/alex/200/200", "is LIVE now: 'Testing AI Glasses & Live Q&A'", "live_1", System.currentTimeMillis() - 80000)
      )
      for (n in seedNotifications) notificationDao.insertNotification(n)

      val seedLive = LiveStreamEntity(
        id = "live_1",
        hostId = "user_tech",
        hostName = "Alex Tech",
        hostAvatar = "https://picsum.photos/seed/alex/200/200",
        title = "🔴 LIVE: Unboxing $5,000 Next-Gen Holographic Tech & Q&A!",
        category = "Tech",
        viewersCount = 3820,
        giftsTotalCoins = 8400,
        isLive = true
      )
      liveStreamDao.insertLiveStream(seedLive)

      val seedReport = ReportEntity(
        id = "rep_1",
        videoId = "vid_4",
        videoTitle = "1v5 Clutch in Esports Finals!",
        reason = "Potential copyright flag on audio track",
        reportedBy = "Automated AI Content Scanner",
        status = "PENDING"
      )
      reportDao.insertReport(seedReport)

      val seedDraft = DraftEntity(
        id = "draft_1",
        caption = "Teaser for my upcoming KamranTube 10-minute long form short! 🤫",
        durationSec = 60,
        selectedFilter = "Vibrant Noir",
        speed = 1.0f,
        soundTitle = "Original Sound - Kamran SDK",
        hashtags = "#KamranTube #SneakPeek #ComingSoon"
      )
      draftDao.insertDraft(seedDraft)
    }
  }

  suspend fun toggleLikeVideo(videoId: String) {
    val video = videoDao.getVideoById(videoId) ?: return
    val newLiked = !video.isLiked
    val newCount = if (newLiked) video.likesCount + 1 else video.likesCount - 1
    val updated = video.copy(isLiked = newLiked, likesCount = newCount.coerceAtLeast(0))
    videoDao.updateVideo(updated)
  }

  suspend fun toggleBookmarkVideo(videoId: String) {
    val video = videoDao.getVideoById(videoId) ?: return
    val newBookmarked = !video.isBookmarked
    val newCount = if (newBookmarked) video.bookmarksCount + 1 else video.bookmarksCount - 1
    val updated = video.copy(isBookmarked = newBookmarked, bookmarksCount = newCount.coerceAtLeast(0))
    videoDao.updateVideo(updated)
  }

  suspend fun toggleRepostVideo(videoId: String) {
    val video = videoDao.getVideoById(videoId) ?: return
    val newReposted = !video.isReposted
    val newCount = if (newReposted) video.repostsCount + 1 else video.repostsCount - 1
    val updated = video.copy(isReposted = newReposted, repostsCount = newCount.coerceAtLeast(0))
    videoDao.updateVideo(updated)
  }

  suspend fun toggleFollowCreator(creatorId: String) {
    val videos = videoDao.getVideosByCreator(creatorId).firstOrNull() ?: emptyList()
    val isFollowingCurrently = videos.firstOrNull()?.isFollowingCreator ?: false
    val newFollowing = !isFollowingCurrently

    for (video in videos) {
      videoDao.updateVideo(video.copy(isFollowingCreator = newFollowing))
    }
  }

  suspend fun addComment(videoId: String, commentText: String) {
    val user = userDao.getUserByIdSync("current_user") ?: return
    val newComment = CommentEntity(
      id = "comm_${System.currentTimeMillis()}",
      videoId = videoId,
      userId = user.id,
      username = user.username,
      avatarUrl = user.avatarUrl,
      isVerified = user.isVerified,
      text = commentText
    )
    commentDao.insertComment(newComment)

    val video = videoDao.getVideoById(videoId)
    if (video != null) {
      videoDao.updateVideo(video.copy(commentsCount = video.commentsCount + 1))
    }
  }

  suspend fun sendGift(videoId: String, coinsCost: Int) {
    val user = userDao.getUserByIdSync("current_user") ?: return
    if (user.coinsBalance >= coinsCost) {
      val updatedUser = user.copy(coinsBalance = user.coinsBalance - coinsCost)
      userDao.updateUser(updatedUser)
    }
  }
}
