package uz.batir.testproject.data.di

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import uz.batir.testproject.data.database.AppDatabase
import uz.batir.testproject.data.network.CourseApi
import uz.batir.testproject.data.repository.CourseRepositoryImpl
import uz.batir.testproject.domain.repository.CourseRepository
import uz.batir.testproject.domain.usecase.GetCoursesUseCase
import uz.batir.testproject.domain.usecase.GetFavoritesUseCase
import uz.batir.testproject.domain.usecase.ToggleFavoriteUseCase

val dataModule = module {
    single {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://drive.usercontent.google.com/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<CourseApi> { get<Retrofit>().create(CourseApi::class.java) }

    single { AppDatabase.create(androidContext()) }

    single { get<AppDatabase>().courseDao() }

    single<CourseRepository> { CourseRepositoryImpl(get(), get()) }

    factory { GetCoursesUseCase(get()) }
    factory { GetFavoritesUseCase(get()) }
    factory { ToggleFavoriteUseCase(get()) }
}
