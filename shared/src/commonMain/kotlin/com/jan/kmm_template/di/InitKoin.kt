package com.jan.kmm_template.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

/** Call exactly once per process, from the platform entry point. */
fun initKoin(appDeclaration: KoinAppDeclaration = {}) {
    startKoin {
        appDeclaration()
        modules(platformModule, dataModule, presentationModule)
    }
}
