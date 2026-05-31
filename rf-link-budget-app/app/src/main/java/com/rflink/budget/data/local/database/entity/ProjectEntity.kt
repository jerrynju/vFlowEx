package com.rflink.budget.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val frequencyBand: String,
    val uplinkJson: String,
    val downlinkJson: String,
    val createdAt: Long,
    val updatedAt: Long,
    val isFavorite: Boolean,
    val tags: String
)
