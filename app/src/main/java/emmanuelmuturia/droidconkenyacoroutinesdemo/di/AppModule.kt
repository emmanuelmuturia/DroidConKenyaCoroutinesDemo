package emmanuelmuturia.droidconkenyacoroutinesdemo.di

import emmanuelmuturia.droidconkenyacoroutinesdemo.data.LocationRepositoryImpl
import emmanuelmuturia.droidconkenyacoroutinesdemo.domain.LocationRepository
import emmanuelmuturia.droidconkenyacoroutinesdemo.ui.MainViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val AppModule = module {
    single<LocationRepository> {
        LocationRepositoryImpl(
            context = get()
        )
    }

    viewModelOf(::MainViewModel)
}