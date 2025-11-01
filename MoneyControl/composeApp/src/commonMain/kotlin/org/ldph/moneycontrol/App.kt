package org.ldph.moneycontrol

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.ldph.moneycontrol.ui.login.LoginScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        LoginScreen(
            onRegisterClick = {},
            onLoginClick = {},
            onGoogleClick = {},
            onAppleClick = {}
        )
    }
}