package com.meetaule.aule

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/** The playground uses the app marker to disable web checkout on this visit. */
private const val PLAYGROUND = "https://playground.meetaule.com/session/?app=android"
private const val PRIVACY = "https://trust.meetaule.com/legal/privacy"

private fun Context.openInBrowser(url: String) {
    try {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(this, R.string.browser_unavailable, Toast.LENGTH_LONG).show()
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // The recent-apps screen shows no snapshot of a child's data (Android 13+);
        // screenshots the parent takes on purpose still work.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) setRecentsScreenshotEnabled(false)
        enableEdgeToEdge()
        setContent { MaterialTheme { Welcome() } }
    }
}

@Composable
fun Welcome() {
    val context = LocalContext.current
    var showEraseAccount by rememberSaveable { mutableStateOf(false) }
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        ) {
            Text(stringResource(R.string.welcome_title), style = MaterialTheme.typography.headlineLarge)
            Text(stringResource(R.string.welcome_body), style = MaterialTheme.typography.bodyLarge)
            Button(
                onClick = { context.openInBrowser(PLAYGROUND) },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(stringResource(R.string.open_playground))
            }
            TextButton(onClick = { context.openInBrowser(PRIVACY) }) {
                Text(stringResource(R.string.privacy_policy))
            }
            TextButton(onClick = { showEraseAccount = true }) {
                Text(stringResource(R.string.erase_account))
            }
        }
    }
    if (showEraseAccount) {
        AlertDialog(
            onDismissRequest = { showEraseAccount = false },
            title = { Text(stringResource(R.string.erase_account)) },
            text = { Text(stringResource(R.string.erase_account_instructions)) },
            confirmButton = {
                TextButton(onClick = { context.openInBrowser(PLAYGROUND) }) {
                    Text(stringResource(R.string.open_family_account))
                }
            },
            dismissButton = {
                TextButton(onClick = { showEraseAccount = false }) {
                    Text(stringResource(R.string.close))
                }
            },
        )
    }
}

@Preview
@Composable
private fun WelcomePreview() {
    MaterialTheme { Welcome() }
}
