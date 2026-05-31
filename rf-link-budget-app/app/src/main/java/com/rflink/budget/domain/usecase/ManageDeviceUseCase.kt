package com.rflink.budget.domain.usecase

import com.rflink.budget.domain.model.Device
import com.rflink.budget.domain.model.DeviceCategory
import com.rflink.budget.domain.repository.DeviceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ManageDeviceUseCase @Inject constructor(
    private val deviceRepository: DeviceRepository
) {

    fun getAllDevices(): Flow<List<Device>> {
        return deviceRepository.getAllDevices()
    }

    fun getDevicesByCategory(category: DeviceCategory): Flow<List<Device>> {
        return deviceRepository.getDevicesByCategory(category)
    }

    fun getBuiltInDevices(): Flow<List<Device>> {
        return deviceRepository.getBuiltInDevices()
    }

    fun getCustomDevices(): Flow<List<Device>> {
        return deviceRepository.getCustomDevices()
    }

    suspend fun getDeviceById(id: String): Device? {
        return deviceRepository.getDeviceById(id)
    }

    suspend fun saveDevice(device: Device) {
        deviceRepository.saveDevice(device)
    }

    suspend fun deleteDevice(id: String) {
        deviceRepository.deleteDevice(id)
    }

    suspend fun initializeBuiltInDevices() {
        deviceRepository.initializeBuiltInDevices()
    }
}
