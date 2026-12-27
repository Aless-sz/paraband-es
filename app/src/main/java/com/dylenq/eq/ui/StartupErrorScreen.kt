package com.dylenq.eq.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.dylenq.eq.R

/** Shown instead of a crash when the audio core cannot start (the rest of the app depends on it). */
@Composable
fun StartupErrorScreen(reason: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier.fillMaxSize().testTag("startup-error")) {
        Column(
            modifier = Modifier.safeDrawingPadding().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(stringResource(R.string.startup_error_title), style = MaterialTheme.typography.headlineSmall)
            Text(
                stringResource(R.string.startup_error_body),
                style = MaterialTheme.typography.bodyMedium,
            )
            Text(reason, style = MaterialTheme.typography.bodySmall)
        }
    }
}
