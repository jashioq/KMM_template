package com.jan.kmm_template.di

import com.jan.kmm_template.presentation.main.screen1.Screen1ViewModel
import com.jan.kmm_template.presentation.main.screen2.Screen2ViewModel
import com.jan.kmm_template.presentation.onboarding.onboarding1.Onboarding1ViewModel
import com.jan.kmm_template.presentation.onboarding.onboarding2.Onboarding2ViewModel
import com.jan.kmm_template.presentation.root.RootViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule = module {
    viewModelOf(::RootViewModel)
    viewModelOf(::Onboarding1ViewModel)
    viewModelOf(::Onboarding2ViewModel)
    viewModelOf(::Screen1ViewModel)
    viewModel { params -> Screen2ViewModel(text = params.get()) }
}
