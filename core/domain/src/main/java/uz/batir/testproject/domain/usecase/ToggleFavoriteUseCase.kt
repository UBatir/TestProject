package uz.batir.testproject.domain.usecase

import uz.batir.testproject.domain.repository.CourseRepository

class ToggleFavoriteUseCase(private val repository: CourseRepository) {
    suspend operator fun invoke(id: Int) = repository.toggleFavorite(id)
}