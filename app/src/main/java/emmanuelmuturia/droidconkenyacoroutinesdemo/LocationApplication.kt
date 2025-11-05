package emmanuelmuturia.droidconkenyacoroutinesdemo

import android.app.Application
import emmanuelmuturia.droidconkenyacoroutinesdemo.di.AppModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class LocationApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin{
            androidContext(this@LocationApplication)
            androidLogger()
            modules(AppModule)
        }
    }
}