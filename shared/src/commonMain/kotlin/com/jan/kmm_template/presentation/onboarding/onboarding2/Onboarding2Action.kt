package com.jan.kmm_template.presentation.onboarding.onboarding2

sealed interface Onboarding2Action {
    data object FinishClicked : Onboarding2Action
}
