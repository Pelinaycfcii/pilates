package com.pelinayceren.pilates.presentation.auth

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.core.theme.CoreCalmColors
import com.pelinayceren.pilates.core.theme.CoreCalmRadius
import com.pelinayceren.pilates.core.theme.CoreCalmSize
import com.pelinayceren.pilates.core.theme.CoreCalmSpacing
import com.pelinayceren.pilates.core.theme.CoreCalmTheme
import com.pelinayceren.pilates.presentation.auth.components.AuthTextField
@Composable
fun SignInRoute(
    onBack: () -> Unit,
    onSignedIn: () -> Unit,
    onSignUpClick: () -> Unit,
    viewModel: SignInViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current



    LaunchedEffect(uiState.isSignedIn) {
        if (uiState.isSignedIn) onSignedIn()
    }


    LaunchedEffect(uiState.infoMessage) {
        uiState.infoMessage?.let { messageId ->
            Toast.makeText(context, messageId, Toast.LENGTH_LONG).show()
        }
    }

    SignInScreen(
        email = uiState.email,
        password = uiState.password,
        isLoginEnabled = uiState.isLoginEnabled,
        isLoading = uiState.isLoading,
        errorMessage = uiState.errorMessage?.let { stringResource(it) },
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onBack = onBack,
        onLogin = viewModel::signIn,
        onForgotPassword = viewModel::sendPasswordReset,
        onSignUpClick = onSignUpClick
    )
}

@Composable
fun SignInScreen(
    email: String,
    password: String,
    isLoginEnabled: Boolean,
    isLoading: Boolean,
    errorMessage: String?,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onBack: () -> Unit,
    onLogin: () -> Unit,
    onForgotPassword: () -> Unit,
    onSignUpClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CoreCalmColors.Background)
            .systemBarsPadding()     // durum çubuğu ve alt çubukla çakışmasın
            .imePadding()            // klavye açılınca içerik yukarı kaysın
            .padding(horizontal = CoreCalmSpacing.xl)
    ) {

        // ---- Geri butonu ----
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .padding(top = CoreCalmSpacing.xs)
                .offset(x = (-12).dp)   // ikonu yazılarla aynı hizaya çekmek için
        ) {
            Icon(
                painter = painterResource(R.drawable.round_arrow_back_24),
                contentDescription = stringResource(R.string.back),
                tint = CoreCalmColors.TextPrimary
            )
        }

        // ---- Orta kısım: kaydırılabilir (küçük ekranda klavye açılınca sığsın) ----
        Column(
            modifier = Modifier
                .weight(1f)                         // kalan bütün boşluğu kapla
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(Modifier.height(CoreCalmSpacing.md))

            Text(
                text = stringResource(R.string.sign_in_title),
                style = MaterialTheme.typography.headlineLarge,
                color = CoreCalmColors.TextPrimary
            )

            Spacer(Modifier.height(CoreCalmSpacing.xs))

            Text(
                text = stringResource(R.string.sign_in_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = CoreCalmColors.TextSecondary
            )

            Spacer(Modifier.height(CoreCalmSpacing.xxl))

            AuthTextField(
                value = email,
                onValueChange = onEmailChange,
                label = stringResource(R.string.email),
                placeholder = stringResource(R.string.email_placeholder),
                leadingIcon = R.drawable.ic_mail,
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next          // klavyede "İleri" → şifre kutusuna geçer
            )

            Spacer(Modifier.height(CoreCalmSpacing.md))

            AuthTextField(
                value = password,
                onValueChange = onPasswordChange,
                label = stringResource(R.string.password),
                placeholder = stringResource(R.string.password_placeholder),
                leadingIcon = R.drawable.ic_lock,
                isPassword = true,
                imeAction = ImeAction.Done,         // klavyede "Bitti"
                onImeAction = { if (isLoginEnabled) onLogin() }  // "Bitti"ye basınca giriş yap
            )

            // ---- Şifremi unuttum (sağa yaslı) ----
            TextButton(
                onClick = onForgotPassword,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(
                    text = stringResource(R.string.forgot_password),
                    style = MaterialTheme.typography.labelLarge,
                    color = CoreCalmColors.Primary
                )
            }

            // ---- Hata mesajı (sadece varsa) ----
            if (errorMessage != null) {
                Spacer(Modifier.height(CoreCalmSpacing.xs))
                Text(
                    text = errorMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    color = CoreCalmColors.Error
                )
            }
        }

        // ---- Alt kısım: buton + kayıt linki ----
        Button(
            onClick = onLogin,
            enabled = isLoginEnabled,
            modifier = Modifier
                .fillMaxWidth()
                .height(CoreCalmSize.ButtonHeight),
            shape = RoundedCornerShape(CoreCalmRadius.pill),
            colors = ButtonDefaults.buttonColors(
                containerColor = CoreCalmColors.Accent,
                contentColor = CoreCalmColors.TextOnDark,
                disabledContainerColor = CoreCalmColors.Disabled,
                disabledContentColor = CoreCalmColors.TextOnDark
            )
        ) {
            // Bekliyorsak yazı yerine dönen yuvarlak göster
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    color = CoreCalmColors.TextOnDark,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = stringResource(R.string.log_in),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = CoreCalmSpacing.sm),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.no_account),
                style = MaterialTheme.typography.bodyMedium,
                color = CoreCalmColors.TextSecondary
            )
            TextButton(onClick = onSignUpClick) {
                Text(
                    text = stringResource(R.string.sign_up),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = CoreCalmColors.Primary
                )
            }
        }
    }
}

// ---- Önizleme ----
@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SignInScreenPreview() {
    CoreCalmTheme {
        SignInScreen(
            email = "ceren@example.com",
            password = "secret123",
            isLoginEnabled = true,
            isLoading = false,
            errorMessage = null,
            onEmailChange = {},
            onPasswordChange = {},
            onBack = {},
            onLogin = {},
            onForgotPassword = {},
            onSignUpClick = {}
        )
    }
}