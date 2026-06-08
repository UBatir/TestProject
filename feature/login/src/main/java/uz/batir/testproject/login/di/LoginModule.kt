package uz.batir.testproject.login.di

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import uz.batir.testproject.login.LoginViewModel

val loginModule = module {
    viewModel { LoginViewModel() }
}
