package com.jan.kmm_template.di

import com.jan.kmm_template.data.repository.DataStoreOnboardingRepository
import com.jan.kmm_template.domain.repository.OnboardingRepository
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val dataModule = module {
    singleOf(::DataStoreOnboardingRepository) { bind<OnboardingRepository>() }
}
