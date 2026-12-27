package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey val id: String,
    val title: String,
    val categoryKey: String,
    val width: Int,
    val height: Int,
    val documentJson: String,
    val isFavorite: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "favorite_names")
data class FavoriteNameEntity(
    @PrimaryKey val text: String,
    val category: String,
    val savedAt: Long = System.currentTimeMillis(),
)
