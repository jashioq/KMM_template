package com.jan.kmm_template.domain.repository

import kotlinx.coroutines.flow.Flow

interface OnboardingRepository {
    val isOnboardingFinished: Flow<Boolean>
    suspend fun setOnboardingFinished(): Result<Unit>
}
