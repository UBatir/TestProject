package uz.batir.testproject.di

import android.content.Intent
import org.koin.dsl.module
import uz.batir.testproject.MainActivity
import uz.batir.testproject.domain.navigator.AppNavigator

internal val appModule = module {
    single<AppNavigator> {
        AppNavigator { context ->
            val intent = Intent(context, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            context.startActivity(intent)
        }
    }
}