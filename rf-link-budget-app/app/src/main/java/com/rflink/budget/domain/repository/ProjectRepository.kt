package com.rflink.budget.domain.repository

import com.rflink.budget.domain.model.Project
import kotlinx.coroutines.flow.Flow

interface ProjectRepository {
    fun getAllProjects(): Flow<List<Project>>
    fun getFavoriteProjects(): Flow<List<Project>>
    fun searchProjects(query: String): Flow<List<Project>>
    suspend fun getProjectById(id: String): Project?
    suspend fun saveProject(project: Project)
    suspend fun deleteProject(id: String)
    suspend fun toggleFavorite(id: String, isFavorite: Boolean)
}
