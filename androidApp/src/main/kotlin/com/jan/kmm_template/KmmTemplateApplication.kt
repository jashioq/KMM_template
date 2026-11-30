package com.jan.kmm_template

import android.app.Application
import com.jan.kmm_template.di.initKoin
import org.koin.android.ext.koin.androidContext

class KmmTemplateApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@KmmTemplateApplication)
        }
    }
}
