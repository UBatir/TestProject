package uz.batir.testproject.data.network.dto

import com.google.gson.annotations.SerializedName

internal data class CoursesResponse(
    @SerializedName("courses") val courses: List<CourseDto>
)
