package com.example.data.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.GeminiAiService
import com.example.data.local.*
import com.example.data.repository.KamranTubeRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class FeedTab(val label: String) {
  FOR_YOU("For You"),
  FOLLOWING("Following"),
  TRENDING("Trending"),
  NEARBY("Nearby")
}

enum class NavDestination(val route: String, val title: String) {
  HOME("home", "Home"),
  DISCOVER("discover", "Discover"),
  UPLOAD("upload", "Create"),
  INBOX("inbox", "Inbox"),
  PROFILE("profile", "Profile"),
  STUDIO("studio", "Creator Studio"),
  LIVE("live", "Go Live"),
  ADMIN("admin", "Admin Moderation"),
  SETTINGS("settings", "Settings"),
  AUTH("auth", "Account Login")
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

  private val database = AppDatabase.getDatabase(application)
  val repository = KamranTubeRepository(database)
  val aiService = GeminiAiService()

  val currentUser: StateFlow<UserEntity?> = repository.userDao.getUserById("current_user")
    .stateIn(viewModelScope, SharingStarted.Eagerly, null)

  val allVideos: StateFlow<List<VideoEntity>> = repository.videoDao.getAllVideos()
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val followingVideos: StateFlow<List<VideoEntity>> = repository.videoDao.getFollowingFeed()
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val nearbyVideos: StateFlow<List<VideoEntity>> = repository.videoDao.getNearbyFeed()
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val drafts: StateFlow<List<DraftEntity>> = repository.draftDao.getAllDrafts()
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val notifications: StateFlow<List<NotificationEntity>> = repository.notificationDao.getAllNotifications()
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val liveStreams: StateFlow<List<LiveStreamEntity>> = repository.liveStreamDao.getActiveLiveStreams()
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val reports: StateFlow<List<ReportEntity>> = repository.reportDao.getAllReports()
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val currentNav = MutableStateFlow(NavDestination.HOME)
  val currentFeedTab = MutableStateFlow(FeedTab.FOR_YOU)
  val isDarkMode = MutableStateFlow(true)
  val searchQuery = MutableStateFlow("")
  val selectedCategory = MutableStateFlow("All")

  // Active video comments
  private val _activeCommentsVideoId = MutableStateFlow<String?>(null)
  val activeCommentsVideoId = _activeCommentsVideoId.asStateFlow()

  val activeVideoComments: StateFlow<List<CommentEntity>> = _activeCommentsVideoId.flatMapLatest { vid ->
    if (vid == null) flowOf(emptyList())
    else repository.commentDao.getCommentsForVideo(vid)
  }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  // Active chat
  val activeChatId = MutableStateFlow("chat_tech")
  val activeChatMessages: StateFlow<List<MessageEntity>> = activeChatId.flatMapLatest { chatId ->
    repository.messageDao.getMessagesForChat(chatId)
  }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  // Create Video Upload state
  val uploadTitle = MutableStateFlow("")
  val uploadCaption = MutableStateFlow("")
  val uploadHashtags = MutableStateFlow("#KamranTube #Shorts")
  val uploadCategory = MutableStateFlow("Tech")
  val uploadDurationSec = MutableStateFlow(30)
  val uploadFilter = MutableStateFlow("Vibrant")
  val uploadSpeed = MutableStateFlow(1.0f)
  val uploadSoundTitle = MutableStateFlow("Original Sound - Kamran SDK")
  val isGeneratingAiCaption = MutableStateFlow(false)

  init {
    viewModelScope.launch {
      repository.initializeSeedDataIfNeeded()
    }
  }

  fun selectNav(destination: NavDestination) {
    currentNav.value = destination
  }

  fun setFeedTab(tab: FeedTab) {
    currentFeedTab.value = tab
  }

  fun toggleDarkMode() {
    isDarkMode.value = !isDarkMode.value
  }

  fun toggleLike(videoId: String) {
    viewModelScope.launch { repository.toggleLikeVideo(videoId) }
  }

  fun toggleBookmark(videoId: String) {
    viewModelScope.launch { repository.toggleBookmarkVideo(videoId) }
  }

  fun toggleRepost(videoId: String) {
    viewModelScope.launch { repository.toggleRepostVideo(videoId) }
  }

  fun toggleFollow(creatorId: String) {
    viewModelScope.launch { repository.toggleFollowCreator(creatorId) }
  }

  fun openComments(videoId: String) {
    _activeCommentsVideoId.value = videoId
  }

  fun closeComments() {
    _activeCommentsVideoId.value = null
  }

  fun postComment(videoId: String, text: String) {
    if (text.isBlank()) return
    viewModelScope.launch {
      repository.addComment(videoId, text)
    }
  }

  fun sendGift(videoId: String, coins: Int) {
    viewModelScope.launch {
      repository.sendGift(videoId, coins)
    }
  }

  fun generateAiCaptionsAndHashtags() {
    viewModelScope.launch {
      isGeneratingAiCaption.value = true
      val prompt = uploadTitle.value.ifBlank { "Modern short video showcase" }
      val category = uploadCategory.value
      val aiCaption = aiService.generateCaptions(prompt, category)
      val aiHashtags = aiService.generateHashtags(aiCaption, category)

      uploadCaption.value = aiCaption
      uploadHashtags.value = aiHashtags
      isGeneratingAiCaption.value = false
    }
  }

  fun publishVideo() {
    val user = currentUser.value ?: return
    viewModelScope.launch {
      val (safetyScore, isFlagged) = aiService.analyzeContentSafety(uploadTitle.value, uploadCaption.value)
      val newVid = VideoEntity(
        id = "vid_${System.currentTimeMillis()}",
        creatorId = user.id,
        creatorUsername = user.username,
        creatorDisplayName = user.displayName,
        creatorAvatarUrl = user.avatarUrl,
        creatorIsVerified = user.isVerified,
        title = uploadTitle.value.ifBlank { "My KamranTube Video" },
        caption = uploadCaption.value.ifBlank { "Checking out KamranTube! 🎥" },
        hashtags = uploadHashtags.value,
        soundTitle = uploadSoundTitle.value,
        soundAuthor = user.displayName,
        durationSec = uploadDurationSec.value,
        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
        thumbnailUrl = "https://picsum.photos/seed/upload_${System.currentTimeMillis()}/400/800",
        category = uploadCategory.value,
        location = "San Francisco, CA",
        aiSafetyScore = safetyScore,
        isFlagged = isFlagged
      )
      repository.videoDao.insertVideo(newVid)

      // Reset upload fields and switch to Home feed
      uploadTitle.value = ""
      uploadCaption.value = ""
      currentNav.value = NavDestination.HOME
    }
  }

  fun saveDraft() {
    viewModelScope.launch {
      val draft = DraftEntity(
        id = "draft_${System.currentTimeMillis()}",
        caption = uploadCaption.value.ifBlank { uploadTitle.value.ifBlank { "Untitled Draft" } },
        durationSec = uploadDurationSec.value,
        selectedFilter = uploadFilter.value,
        speed = uploadSpeed.value,
        soundTitle = uploadSoundTitle.value,
        hashtags = uploadHashtags.value
      )
      repository.draftDao.insertDraft(draft)
      currentNav.value = NavDestination.PROFILE
    }
  }

  fun sendMessage(text: String, mediaType: String = "TEXT", mediaUrl: String? = null) {
    if (text.isBlank() && mediaUrl == null) return
    val user = currentUser.value ?: return
    viewModelScope.launch {
      val msg = MessageEntity(
        id = "msg_${System.currentTimeMillis()}",
        chatId = activeChatId.value,
        senderId = user.id,
        senderName = user.displayName,
        senderAvatar = user.avatarUrl,
        text = text,
        mediaType = mediaType,
        mediaUrl = mediaUrl
      )
      repository.messageDao.insertMessage(msg)
    }
  }

  fun goLive(title: String, category: String) {
    val user = currentUser.value ?: return
    viewModelScope.launch {
      val stream = LiveStreamEntity(
        id = "live_${System.currentTimeMillis()}",
        hostId = user.id,
        hostName = user.displayName,
        hostAvatar = user.avatarUrl,
        title = title.ifBlank { "🔴 ${user.displayName} is LIVE!" },
        category = category,
        viewersCount = 1,
        giftsTotalCoins = 0
      )
      repository.liveStreamDao.insertLiveStream(stream)
      currentNav.value = NavDestination.LIVE
    }
  }

  fun adminBanUser(userId: String) {
    viewModelScope.launch {
      // Admin moderation action
      val report = ReportEntity(
        id = "rep_${System.currentTimeMillis()}",
        videoId = "user_ban_$userId",
        videoTitle = "Account Moderation Action",
        reason = "Account suspended for violating Community Guidelines",
        reportedBy = "Admin",
        status = "RESOLVED"
      )
      repository.reportDao.insertReport(report)
    }
  }

  fun adminDeleteVideo(videoId: String) {
    viewModelScope.launch {
      repository.videoDao.deleteVideo(videoId)
    }
  }
}
