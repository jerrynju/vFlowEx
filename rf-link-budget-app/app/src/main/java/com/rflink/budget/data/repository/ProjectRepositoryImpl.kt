package com.rflink.budget.data.repository

import com.rflink.budget.data.local.database.dao.ProjectDao
import com.rflink.budget.data.local.database.entity.ProjectEntity
import com.rflink.budget.domain.model.*
import com.rflink.budget.domain.repository.ProjectRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject

class ProjectRepositoryImpl @Inject constructor(
    private val projectDao: ProjectDao
) : ProjectRepository {

    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }

    override fun getAllProjects(): Flow<List<Project>> {
        return projectDao.getAllProjects().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getFavoriteProjects(): Flow<List<Project>> {
        return projectDao.getFavoriteProjects().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun searchProjects(query: String): Flow<List<Project>> {
        return projectDao.searchProjects(query).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getProjectById(id: String): Project? {
        return projectDao.getProjectById(id)?.toDomain()
    }

    override suspend fun saveProject(project: Project) {
        projectDao.insertProject(project.toEntity())
    }

    override suspend fun deleteProject(id: String) {
        projectDao.deleteProjectById(id)
    }

    override suspend fun toggleFavorite(id: String, isFavorite: Boolean) {
        projectDao.updateFavorite(id, isFavorite)
    }

    private fun ProjectEntity.toDomain(): Project {
        return Project(
            id = id,
            name = name,
            description = description,
            frequencyBand = FrequencyBand.entries.find { it.name == frequencyBand } ?: FrequencyBand.S_BAND,
            uplink = try { json.decodeFromString(uplinkJson) } catch (e: Exception) { LinkConfig(TransmitterParams(), ReceiverParams(), PathParams()) },
            downlink = try { json.decodeFromString(downlinkJson) } catch (e: Exception) { LinkConfig(TransmitterParams(), ReceiverParams(), PathParams()) },
            createdAt = createdAt,
            updatedAt = updatedAt,
            isFavorite = isFavorite,
            tags = try { json.decodeFromString(tags) } catch (e: Exception) { emptyList() }
        )
    }

    private fun Project.toEntity(): ProjectEntity {
        return ProjectEntity(
            id = id,
            name = name,
            description = description,
            frequencyBand = frequencyBand.name,
            uplinkJson = json.encodeToString(uplink),
            downlinkJson = json.encodeToString(downlink),
            createdAt = createdAt,
            updatedAt = updatedAt,
            isFavorite = isFavorite,
            tags = json.encodeToString(tags)
        )
    }
}
