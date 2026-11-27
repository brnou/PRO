package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [OrderEntity::class, AppointmentEntity::class], version = 1, exportSchema = false)
abstract class VisionConnectDatabase : RoomDatabase() {
  abstract fun orderDao(): OrderDao
  abstract fun appointmentDao(): AppointmentDao

  companion object {
    @Volatile
    private var INSTANCE: VisionConnectDatabase? = null

    fun getDatabase(context: Context): VisionConnectDatabase {
      return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
          context.applicationContext,
          VisionConnectDatabase::class.java,
          "vision_connect_db"
        ).fallbackToDestructiveMigration().build()
        INSTANCE = instance
        instance
      }
    }
  }
}
