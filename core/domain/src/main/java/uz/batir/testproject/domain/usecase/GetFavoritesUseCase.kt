package uz.batir.testproject.domain.usecase

import kotlinx.coroutines.flow.Flow
import uz.batir.testproject.domain.model.Course
import uz.batir.testproject.domain.repository.CourseRepository

class GetFavoritesUseCase(private val repository: CourseRepository) {
    operator fun invoke(): Flow<List<Course>> = repository.getFavorites()
}