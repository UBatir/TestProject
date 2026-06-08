package uz.batir.testproject.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import uz.batir.testproject.data.database.entity.CourseEntity

@Dao
internal interface CourseDao {

    @Query("SELECT * FROM courses ORDER BY id")
    fun getAllCourses(): Flow<List<CourseEntity>>

    @Query("SELECT * FROM courses WHERE hasLike = 1")
    fun getFavoriteCourses(): Flow<List<CourseEntity>>

    @Query("SELECT * FROM courses WHERE id = :id")
    suspend fun getById(id: Int): CourseEntity?

    @Query("SELECT id FROM courses")
    suspend fun getAllIds(): List<Int>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(course: CourseEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(courses: List<CourseEntity>)

    @Query("UPDATE courses SET title=:title, text=:text, price=:price, rate=:rate, startDate=:startDate, publishDate=:publishDate WHERE id=:id")
    suspend fun updateExceptLike(
        id: Int, title: String, text: String, price: String,
        rate: String, startDate: String, publishDate: String
    )

    @Query("UPDATE courses SET hasLike = :hasLike WHERE id = :id")
    suspend fun updateLike(id: Int, hasLike: Boolean)
}
