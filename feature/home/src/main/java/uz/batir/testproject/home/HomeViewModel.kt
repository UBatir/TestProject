package uz.batir.testproject.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uz.batir.testproject.domain.model.Course
import uz.batir.testproject.domain.usecase.GetCoursesUseCase
import uz.batir.testproject.domain.usecase.ToggleFavoriteUseCase
import uz.batir.testproject.home.R
import uz.batir.testproject.presentation.CourseUiModel
import uz.batir.testproject.presentation.toUiModel

internal class HomeViewModel(
    private val getCoursesUseCase: GetCoursesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var originalCourses: List<Course> = emptyList()
    private var isLoaded = false
    private var isSortedByDate = false
    private var searchQuery: String = ""

    init {
        loadCourses()
    }

    private fun loadCourses() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            getCoursesUseCase().collect { courses ->
                originalCourses = courses
                isLoaded = true
                _uiState.value = HomeUiState.Success(applyFilters(courses))
            }
        }
    }

    fun toggleSort() {
        if (!isLoaded) return
        isSortedByDate = !isSortedByDate
        _uiState.value = HomeUiState.Success(applyFilters(originalCourses))
    }

    fun onSearchQuery(query: String) {
        searchQuery = query
        if (!isLoaded) return
        _uiState.value = HomeUiState.Success(applyFilters(originalCourses))
    }

    fun toggleFavorite(id: Int) {
        viewModelScope.launch { toggleFavoriteUseCase(id) }
    }

    private fun applyFilters(courses: List<Course>): List<CourseUiModel> {
        val filtered = if (searchQuery.isBlank()) courses
        else courses.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
                    it.text.contains(searchQuery, ignoreCase = true)
        }
        val sorted = if (isSortedByDate) {
            filtered.sortedByDescending { it.publishDate.toDateSortKey() }
        } else filtered
        return sorted.map {
            it.toUiModel(R.drawable.ic_bookmark_filled, R.drawable.ic_bookmark_outline)
        }
    }

    private fun String.toDateSortKey(): Long {
        val parts = split("-")
        if (parts.size != 3) return 0L
        return try {
            parts[0].toLong() * 10000 + parts[1].toLong() * 100 + parts[2].toLong()
        } catch (_: NumberFormatException) { 0L }
    }
}

internal sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val courses: List<CourseUiModel>) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}
