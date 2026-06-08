package uz.batir.testproject.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import uz.batir.testproject.data.database.dao.CourseDao
import uz.batir.testproject.data.database.entity.CourseEntity
import uz.batir.testproject.data.network.CourseApi
import uz.batir.testproject.data.network.dto.CourseDto
import uz.batir.testproject.domain.model.Course
import uz.batir.testproject.domain.repository.CourseRepository

internal class CourseRepositoryImpl(
    private val api: CourseApi,
    private val dao: CourseDao
) : CourseRepository {

    override fun getCourses(): Flow<List<Course>> = flow {
        val response = api.getCourses()
        val existingIds = dao.getAllIds().toSet()
        dao.insertAll(response.courses.filter { it.id !in existingIds }.map { it.toEntity() })
        response.courses.filter { it.id in existingIds }.forEach { dto ->
            dao.updateExceptLike(
                id = dto.id,
                title = dto.title,
                text = dto.text,
                price = dto.price,
                rate = dto.rate,
                startDate = dto.startDate,
                publishDate = dto.publishDate
            )
        }
        emitAll(dao.getAllCourses().map { list -> list.map { it.toDomain() } })
    }

    override fun getFavorites(): Flow<List<Course>> =
        dao.getFavoriteCourses().map { list -> list.map { it.toDomain() } }

    override suspend fun toggleFavorite(id: Int) {
        val current = dao.getById(id) ?: return
        dao.updateLike(id, !current.hasLike)
    }

    private fun CourseDto.toEntity() = CourseEntity(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate
    )

    private fun CourseEntity.toDomain() = Course(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate
    )
}
