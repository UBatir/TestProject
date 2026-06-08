package uz.batir.testproject.data.network

import retrofit2.http.GET
import uz.batir.testproject.data.network.dto.CoursesResponse

internal interface CourseApi {
    @GET("u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download")
    suspend fun getCourses(): CoursesResponse
}
