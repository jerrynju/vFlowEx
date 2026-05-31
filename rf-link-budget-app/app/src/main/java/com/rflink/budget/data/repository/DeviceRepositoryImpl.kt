package com.rflink.budget.data.repository

import com.rflink.budget.data.local.database.dao.DeviceDao
import com.rflink.budget.data.local.database.entity.DeviceEntity
import com.rflink.budget.domain.model.*
import com.rflink.budget.domain.repository.DeviceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject

class DeviceRepositoryImpl @Inject constructor(
    private val deviceDao: DeviceDao
) : DeviceRepository {

    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }

    override fun getAllDevices(): Flow<List<Device>> {
        return deviceDao.getAllDevices().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getDevicesByCategory(category: DeviceCategory): Flow<List<Device>> {
        return deviceDao.getDevicesByCategory(category.name).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getBuiltInDevices(): Flow<List<Device>> {
        return deviceDao.getBuiltInDevices().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getCustomDevices(): Flow<List<Device>> {
        return deviceDao.getCustomDevices().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getDeviceById(id: String): Device? {
        return deviceDao.getDeviceById(id)?.toDomain()
    }

    override suspend fun saveDevice(device: Device) {
        deviceDao.insertDevice(device.toEntity())
    }

    override suspend fun deleteDevice(id: String) {
        deviceDao.deleteCustomDeviceById(id)
    }

    override suspend fun initializeBuiltInDevices() {
        val builtInEntities = BuiltInDevices.getAll().map { it.toEntity() }
        deviceDao.insertDevices(builtInEntities)
    }

    private fun DeviceEntity.toDomain(): Device {
        return Device(
            id = id,
            name = name,
            manufacturer = manufacturer,
            model = model,
            category = DeviceCategory.entries.find { it.name == category } ?: DeviceCategory.OTHER,
            frequencyRangeMin = frequencyRangeMin,
            frequencyRangeMax = frequencyRangeMax,
            parameters = try { json.decodeFromString(parametersJson) } catch (e: Exception) { emptyMap() },
            isBuiltIn = isBuiltIn
        )
    }

    private fun Device.toEntity(): DeviceEntity {
        return DeviceEntity(
            id = id,
            name = name,
            manufacturer = manufacturer,
            model = model,
            category = category.name,
            frequencyRangeMin = frequencyRangeMin,
            frequencyRangeMax = frequencyRangeMax,
            parametersJson = json.encodeToString(parameters),
            isBuiltIn = isBuiltIn
        )
    }
}
