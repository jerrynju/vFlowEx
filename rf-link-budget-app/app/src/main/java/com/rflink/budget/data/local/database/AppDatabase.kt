package com.rflink.budget.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.rflink.budget.data.local.database.dao.DeviceDao
import com.rflink.budget.data.local.database.dao.ProjectDao
import com.rflink.budget.data.local.database.entity.DeviceEntity
import com.rflink.budget.data.local.database.entity.ProjectEntity

@Database(
    entities = [ProjectEntity::class, DeviceEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao
    abstract fun deviceDao(): DeviceDao
}
