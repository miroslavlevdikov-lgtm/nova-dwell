package com.app.mshekari.di

import androidx.room.Room
import com.app.mshekari.data.local.NVDWAppDatabase
import com.app.mshekari.data.local.DataStoreManager
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val appModule = module {
    single {
        Room.databaseBuilder(androidContext(), NVDWAppDatabase::class.java, "mshekari_database").build()
    }

    single { get<NVDWAppDatabase>().cartDao() }
    single { get<NVDWAppDatabase>().orderDao() }

    single { DataStoreManager(androidContext()) }
    single { com.app.mshekari.data.repository.NVDWProductRepository() }

    factory { com.app.mshekari.ui.screens.splash.NVDWSplashViewModel(get()) }
    factory { com.app.mshekari.ui.screens.onboarding.NVDWOnboardingViewModel(get()) }
    factory { com.app.mshekari.ui.screens.home.NVDWHomeViewModel() }
    factory { com.app.mshekari.ui.screens.catalog.NVDWCatalogViewModel(get()) }
    factory { com.app.mshekari.ui.screens.catalog.NVDWViewModel(get(), get()) }
    factory { com.app.mshekari.ui.screens.order.NVDWOrderFormViewModel(get(), get(), get()) }
    factory { com.app.mshekari.ui.screens.cart.NVDWCartViewModel(get(), get()) }
    factory { com.app.mshekari.ui.screens.orders.NVDWOrdersViewModel(get()) }
}
