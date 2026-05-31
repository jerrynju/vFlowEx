package com.rflink.budget.data.local.database.dao

import androidx.room.*
import com.rflink.budget.data.local.database.entity.DeviceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DeviceDao {

    @Query("SELECT * FROM devices ORDER BY category, name")
    fun getAllDevices(): Flow<List<DeviceEntity>>

    @Query("SELECT * FROM devices WHERE category = :category ORDER BY name")
    fun getDevicesByCategory(category: String): Flow<List<DeviceEntity>>

    @Query("SELECT * FROM devices WHERE isBuiltIn = 1 ORDER BY category, name")
    fun getBuiltInDevices(): Flow<List<DeviceEntity>>

    @Query("SELECT * FROM devices WHERE isBuiltIn = 0 ORDER BY category, name")
    fun getCustomDevices(): Flow<List<DeviceEntity>>

    @Query("SELECT * FROM devices WHERE id = :id")
    suspend fun getDeviceById(id: String): DeviceEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDevice(device: DeviceEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDevices(devices: List<DeviceEntity>)

    @Update
    suspend fun updateDevice(device: DeviceEntity)

    @Delete
    suspend fun deleteDevice(device: DeviceEntity)

    @Query("DELETE FROM devices WHERE id = :id AND isBuiltIn = 0")
    suspend fun deleteCustomDeviceById(id: String)
}
