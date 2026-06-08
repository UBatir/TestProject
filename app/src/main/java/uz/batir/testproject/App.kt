package uz.batir.testproject

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import uz.batir.testproject.data.di.dataModule
import uz.batir.testproject.di.appModule
import uz.batir.testproject.favorites.di.favoritesModule
import uz.batir.testproject.home.di.homeModule
import uz.batir.testproject.login.di.loginModule

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(appModule, dataModule, loginModule, homeModule, favoritesModule)
        }
    }
}