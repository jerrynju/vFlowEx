package com.rflink.budget.presentation.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rflink.budget.domain.model.CalculationResult
import com.rflink.budget.domain.model.BudgetBreakdown
import com.rflink.budget.domain.usecase.CalculateLinkBudgetUseCase
import com.rflink.budget.domain.usecase.ManageProjectUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProjectDetailUiState(
    val isLoading: Boolean = true,
    val budgetBreakdown: BudgetBreakdown? = null
)

@HiltViewModel
class ProjectDetailViewModel @Inject constructor(
    private val manageProjectUseCase: ManageProjectUseCase,
    private val calculateLinkBudgetUseCase: CalculateLinkBudgetUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProjectDetailUiState())
    val uiState: StateFlow<ProjectDetailUiState> = _uiState.asStateFlow()

    fun loadProject(projectId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val project = manageProjectUseCase.getProjectById(projectId)
            if (project != null) {
                val budgetBreakdown = calculateLinkBudgetUseCase.calculateBothDirections(project)
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        budgetBreakdown = budgetBreakdown
                    )
                }
            } else {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
}
