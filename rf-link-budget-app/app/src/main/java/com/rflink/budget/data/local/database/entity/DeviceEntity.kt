package com.rflink.budget.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "devices")
data class DeviceEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val manufacturer: String,
    val model: String,
    val category: String,
    val frequencyRangeMin: Double,
    val frequencyRangeMax: Double,
    val parametersJson: String,
    val isBuiltIn: Boolean
)
