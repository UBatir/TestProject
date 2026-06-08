package uz.batir.testproject.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import uz.batir.testproject.data.database.dao.CourseDao
import uz.batir.testproject.data.database.entity.CourseEntity

@Database(entities = [CourseEntity::class], version = 1, exportSchema = false)
internal abstract class AppDatabase : RoomDatabase() {
    abstract fun courseDao(): CourseDao

    companion object {
        fun create(context: Context): AppDatabase =
            Room.databaseBuilder(context, AppDatabase::class.java, "courses_db").build()
    }
}
