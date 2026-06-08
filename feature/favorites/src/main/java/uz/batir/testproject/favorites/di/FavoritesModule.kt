package uz.batir.testproject.favorites.di

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import uz.batir.testproject.favorites.FavoritesViewModel

val favoritesModule = module {
    viewModel { FavoritesViewModel(get(), get()) }
}
