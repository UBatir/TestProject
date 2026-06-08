package uz.batir.testproject.home.di

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import uz.batir.testproject.home.HomeViewModel

val homeModule = module {
    viewModel { HomeViewModel(get(), get()) }
}
