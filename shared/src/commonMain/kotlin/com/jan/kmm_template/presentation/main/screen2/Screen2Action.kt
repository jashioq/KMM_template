package com.jan.kmm_template.presentation.main.screen2

sealed interface Screen2Action {
    data class TextChanged(val value: String) : Screen2Action
}
