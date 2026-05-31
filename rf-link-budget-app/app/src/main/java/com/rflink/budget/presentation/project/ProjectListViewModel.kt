package com.rflink.budget.presentation.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rflink.budget.domain.model.Project
import com.rflink.budget.domain.usecase.ManageProjectUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ProjectListUiState(
    val projects: List<Project> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val showCreateDialog: Boolean = false,
    val newProjectName: String = ""
)

@HiltViewModel
class ProjectListViewModel @Inject constructor(
    private val manageProjectUseCase: ManageProjectUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProjectListUiState())
    val uiState: StateFlow<ProjectListUiState> = _uiState.asStateFlow()

    private val searchQuery = MutableStateFlow("")

    init {
        loadProjects()
    }

    private fun loadProjects() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            searchQuery.flatMapLatest { query ->
                if (query.isEmpty()) {
                    manageProjectUseCase.getAllProjects()
                } else {
                    manageProjectUseCase.searchProjects(query)
                }
            }.collect { projects ->
                _uiState.update {
                    it.copy(
                        projects = projects,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        searchQuery.value = query
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun showCreateDialog() {
        _uiState.update { it.copy(showCreateDialog = true, newProjectName = "") }
    }

    fun hideCreateDialog() {
        _uiState.update { it.copy(showCreateDialog = false, newProjectName = "") }
    }

    fun onNewProjectNameChange(name: String) {
        _uiState.update { it.copy(newProjectName = name) }
    }

    suspend fun createProject(): String {
        val name = _uiState.value.newProjectName.ifEmpty { "New Project" }
        val project = Project(
            id = UUID.randomUUID().toString(),
            name = name
        )
        manageProjectUseCase.createProject(project)
        hideCreateDialog()
        return project.id
    }

    fun deleteProject(projectId: String) {
        viewModelScope.launch {
            manageProjectUseCase.deleteProject(projectId)
        }
    }

    fun toggleFavorite(projectId: String, isFavorite: Boolean) {
        viewModelScope.launch {
            manageProjectUseCase.toggleFavorite(projectId, isFavorite)
        }
    }
}
