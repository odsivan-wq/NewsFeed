package com.example.newsfeed.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_articles")
data class SavedArticleEntity(
    @PrimaryKey val url: String,
    val title: String,
    val description: String,
    val imageUrl: String?,
    val sourceName: String,
    val publishedAt: String,
    val savedAt: Long,
    val fullText: String? = null,
    val localImagePath: String? = null
)

fun Article.toEntity() = SavedArticleEntity(
    url = url,
    title = title,
    description = description,
    imageUrl = imageUrl,
    sourceName = sourceName,
    publishedAt = publishedAt,
    savedAt = System.currentTimeMillis(),
    fullText = fullText,
    localImagePath = localImagePath
)

fun SavedArticleEntity.toArticle() = Article(
    url = url,
    title = title,
    description = description,
    imageUrl = imageUrl,
    sourceName = sourceName,
    publishedAt = publishedAt,
    fullText = fullText,
    localImagePath = localImagePath
)