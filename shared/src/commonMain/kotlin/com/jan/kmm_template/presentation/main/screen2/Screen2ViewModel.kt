package com.jan.kmm_template.presentation.main.screen2

import com.jan.kmm_template.presentation.base.BaseViewModel
import kotlinx.coroutines.flow.update

class Screen2ViewModel(
    text: String,
) : BaseViewModel<Screen2State, Screen2Action>(Screen2State(receivedText = text, text = text)) {

    override fun onAction(action: Screen2Action) {
        when (action) {
            is Screen2Action.TextChanged ->
                _state.update { it.copy(text = action.value) }
        }
    }
}
