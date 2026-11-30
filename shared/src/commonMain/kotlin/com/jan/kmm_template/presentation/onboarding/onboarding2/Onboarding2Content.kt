package com.jan.kmm_template.presentation.onboarding.onboarding2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kmm_template.shared.generated.resources.Res
import kmm_template.shared.generated.resources.onboarding2_finish
import kmm_template.shared.generated.resources.onboarding2_save_error
import kmm_template.shared.generated.resources.onboarding2_title
import org.jetbrains.compose.resources.stringResource

@Composable
fun Onboarding2Content(
    state: Onboarding2State,
    onAction: (Onboarding2Action) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = stringResource(Res.string.onboarding2_title),
                style = MaterialTheme.typography.headlineMedium,
            )
            Button(
                onClick = { onAction(Onboarding2Action.FinishClicked) },
                enabled = !state.isSaving,
            ) {
                Text(stringResource(Res.string.onboarding2_finish))
            }
            when (state.error) {
                Onboarding2Error.SaveFailed -> Text(
                    text = stringResource(Res.string.onboarding2_save_error),
                    color = MaterialTheme.colorScheme.error,
                )

                null -> Unit
            }
        }
    }
}

@Preview
@Composable
private fun Onboarding2ContentPreview() {
    MaterialTheme {
        Onboarding2Content(
            state = Onboarding2State(error = Onboarding2Error.SaveFailed),
            onAction = {},
        )
    }
}
