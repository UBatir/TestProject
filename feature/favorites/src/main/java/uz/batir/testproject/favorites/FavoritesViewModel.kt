package uz.batir.testproject.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uz.batir.testproject.domain.usecase.GetFavoritesUseCase
import uz.batir.testproject.domain.usecase.ToggleFavoriteUseCase
import uz.batir.testproject.presentation.CourseUiModel
import uz.batir.testproject.presentation.toUiModel

internal class FavoritesViewModel(
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _courses = MutableStateFlow<List<CourseUiModel>>(emptyList())
    val courses: StateFlow<List<CourseUiModel>> = _courses.asStateFlow()

    init {
        viewModelScope.launch {
            getFavoritesUseCase().collect { list ->
                _courses.value = list.map {
                    it.toUiModel(
                        bookmarkFilledRes = R.drawable.ic_bookmark_filled,
                        bookmarkOutlineRes = R.drawable.ic_bookmark_outline
                    )
                }
            }
        }
    }

    fun toggleFavorite(id: Int) {
        viewModelScope.launch { toggleFavoriteUseCase(id) }
    }
}
