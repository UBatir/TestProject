package uz.batir.testproject.domain.repository

import kotlinx.coroutines.flow.Flow
import uz.batir.testproject.domain.model.Course

interface CourseRepository {
    fun getCourses(): Flow<List<Course>>
    fun getFavorites(): Flow<List<Course>>
    suspend fun toggleFavorite(id: Int)
}