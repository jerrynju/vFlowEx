package com.rflink.budget.domain.repository

import com.rflink.budget.domain.model.Device
import com.rflink.budget.domain.model.DeviceCategory
import kotlinx.coroutines.flow.Flow

interface DeviceRepository {
    fun getAllDevices(): Flow<List<Device>>
    fun getDevicesByCategory(category: DeviceCategory): Flow<List<Device>>
    fun getBuiltInDevices(): Flow<List<Device>>
    fun getCustomDevices(): Flow<List<Device>>
    suspend fun getDeviceById(id: String): Device?
    suspend fun saveDevice(device: Device)
    suspend fun deleteDevice(id: String)
    suspend fun initializeBuiltInDevices()
}
