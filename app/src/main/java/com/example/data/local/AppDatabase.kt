package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
  entities = [
    UserEntity::class,
    VideoEntity::class,
    CommentEntity::class,
    MessageEntity::class,
    DraftEntity::class,
    NotificationEntity::class,
    LiveStreamEntity::class,
    ReportEntity::class
  ],
  version = 1,
  exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
  abstract fun userDao(): UserDao
  abstract fun videoDao(): VideoDao
  abstract fun commentDao(): CommentDao
  abstract fun messageDao(): MessageDao
  abstract fun draftDao(): DraftDao
  abstract fun notificationDao(): NotificationDao
  abstract fun liveStreamDao(): LiveStreamDao
  abstract fun reportDao(): ReportDao

  companion object {
    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
      return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
          context.applicationContext,
          AppDatabase::class.java,
          "kamrantube_db"
        )
        .fallbackToDestructiveMigration()
        .build()
        INSTANCE = instance
        instance
      }
    }
  }
}
