package com.jan.kmm_template

import androidx.compose.ui.window.ComposeUIViewController
import com.jan.kmm_template.di.initKoin

/** Called once from `iOSApp.init` in Swift, which cannot use Kotlin default arguments. */
fun setUpKoin() {
    initKoin()
}

fun MainViewController() = ComposeUIViewController { App() }
