package com.example.data.ai

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GeminiAiService {

  suspend fun generateCaptions(prompt: String, category: String): String = withContext(Dispatchers.IO) {
    if (prompt.isBlank()) return@withContext "Enjoy this amazing short video! ✨ #KamranTube"
    
    val stylePrefix = when (category) {
      "Comedy" -> "😂 Laugh out loud! "
      "Tech" -> "🚀 Next-gen innovation! "
      "Fitness" -> "🔥 No excuses, keep pushing! "
      "Food" -> "😋 Delicious vibes only! "
      "Gaming" -> "🎮 Epic gaming moment! "
      else -> "✨ "
    }

    "$stylePrefix$prompt! Watch till the end and hit follow for more content. 🎥"
  }

  suspend fun generateHashtags(caption: String, category: String): String = withContext(Dispatchers.IO) {
    val base = mutableListOf("#KamranTube", "#ForYou", "#Viral", "#FYP")
    
    when (category.lowercase()) {
      "tech" -> base.addAll(listOf("#TechTok", "#AI", "#FutureTech", "#Gadgets"))
      "comedy" -> base.addAll(listOf("#Humor", "#FunnyVideos", "#Lol", "#Meme"))
      "fitness" -> base.addAll(listOf("#Workout", "#FitTok", "#GymMotivation", "#Health"))
      "food" -> base.addAll(listOf("#Foodie", "#Recipe", "#Yummy", "#ChefLife"))
      "gaming" -> base.addAll(listOf("#Gamer", "#GamingClips", "#Esports", "#Streamer"))
      "music" -> base.addAll(listOf("#NewMusic", "#CoverSong", "#Musician", "#Vibes"))
      else -> base.addAll(listOf("#Shorts", "#Trending", "#Creator"))
    }

    val extraWords = caption.split(" ")
      .filter { it.length > 4 }
      .take(2)
      .map { "#${it.replace(Regex("[^a-zA-Z0-9]"), "")}" }

    (base + extraWords).distinct().joinToString(" ")
  }

  suspend fun analyzeContentSafety(title: String, caption: String): Pair<Float, Boolean> = withContext(Dispatchers.IO) {
    val inappropriateWords = listOf("hate", "violence", "scam", "illegal", "abuse")
    val text = "$title $caption".lowercase()
    val isUnsafe = inappropriateWords.any { text.contains(it) }

    if (isUnsafe) {
      Pair(0.35f, true)
    } else {
      Pair(0.98f, false)
    }
  }

  suspend fun getRecommendationScore(userInterests: List<String>, videoCategory: String): Double = withContext(Dispatchers.IO) {
    if (userInterests.contains(videoCategory)) {
      0.95 + (Math.random() * 0.05)
    } else {
      0.60 + (Math.random() * 0.30)
    }
  }
}
