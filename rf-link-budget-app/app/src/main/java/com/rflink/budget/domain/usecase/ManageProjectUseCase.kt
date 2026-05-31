package com.rflink.budget.domain.usecase

import com.rflink.budget.domain.model.Project
import com.rflink.budget.domain.repository.ProjectRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ManageProjectUseCase @Inject constructor(
    private val projectRepository: ProjectRepository
) {

    fun getAllProjects(): Flow<List<Project>> {
        return projectRepository.getAllProjects()
    }

    fun getFavoriteProjects(): Flow<List<Project>> {
        return projectRepository.getFavoriteProjects()
    }

    fun searchProjects(query: String): Flow<List<Project>> {
        return projectRepository.searchProjects(query)
    }

    suspend fun getProjectById(id: String): Project? {
        return projectRepository.getProjectById(id)
    }

    suspend fun createProject(project: Project) {
        projectRepository.saveProject(project)
    }

    suspend fun updateProject(project: Project) {
        val updatedProject = project.copy(updatedAt = System.currentTimeMillis())
        projectRepository.saveProject(updatedProject)
    }

    suspend fun deleteProject(id: String) {
        projectRepository.deleteProject(id)
    }

    suspend fun toggleFavorite(id: String, isFavorite: Boolean) {
        projectRepository.toggleFavorite(id, isFavorite)
    }
}
