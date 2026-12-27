package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ProjectEntity::class, FavoriteNameEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class IZoneDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao
    abstract fun favoriteNameDao(): FavoriteNameDao

    companion object {
        @Volatile
        private var INSTANCE: IZoneDatabase? = null

        fun getInstance(context: Context): IZoneDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    IZoneDatabase::class.java,
                    "izone_studio.db",
                ).build().also { INSTANCE = it }
            }
        }
    }
}
