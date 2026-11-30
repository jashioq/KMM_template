package com.jan.kmm_template.presentation.main

import com.jan.kmm_template.presentation.MainDispatcherTest
import com.jan.kmm_template.presentation.main.screen2.Screen2Action
import com.jan.kmm_template.presentation.main.screen2.Screen2State
import com.jan.kmm_template.presentation.main.screen2.Screen2ViewModel
import kotlin.test.Test
import kotlin.test.assertEquals

class Screen2ViewModelTest : MainDispatcherTest() {

    private val viewModel = Screen2ViewModel(text = "hello")

    @Test
    fun textFieldIsPrefilledWithReceivedText() {
        assertEquals(Screen2State(receivedText = "hello", text = "hello"), viewModel.state.value)
    }

    @Test
    fun textChangedUpdatesTextButNotReceivedText() {
        viewModel.onAction(Screen2Action.TextChanged("hello world"))

        assertEquals(
            Screen2State(receivedText = "hello", text = "hello world"),
            viewModel.state.value,
        )
    }
}
