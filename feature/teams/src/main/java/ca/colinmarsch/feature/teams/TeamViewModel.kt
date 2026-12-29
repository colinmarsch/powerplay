package ca.colinmarsch.feature.teams

import androidx.lifecycle.ViewModel
import ca.colinmarsch.core.domain.TeamRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

// TODO: Need to pass in the repo to the view model here successfully
class TeamViewModel(teamRepository: TeamRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(teamRepository.getTeam("demo"))
    val uiState = _uiState.asStateFlow()
}