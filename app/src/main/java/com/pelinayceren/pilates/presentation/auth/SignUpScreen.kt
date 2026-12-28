package com.pelinayceren.pilates.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.pelinayceren.pilates.core.components.StepProgressBar
import com.pelinayceren.pilates.core.theme.CoreCalmColors
import com.pelinayceren.pilates.core.theme.CoreCalmRadius
import com.pelinayceren.pilates.core.theme.CoreCalmSize
import com.pelinayceren.pilates.core.theme.CoreCalmSpacing
import com.pelinayceren.pilates.core.theme.CoreCalmTheme
import com.pelinayceren.pilates.presentation.auth.components.AuthTextField

/** Bağlayıcı: ViewModel ile SignUpScreen'i birbirine bağlar. */
@Composable
fun SignUpRoute(
    onBack: () -> Unit,
    onSignedUp: () -> Unit,          // kayıt başarılı → bir sonraki adım (Boy ekranı)
    onLogInClick: () -> Unit,        // "Log in" → Sign In ekranına dön
    viewModel: SignUpViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.isSignedUp) {
        if (uiState.isSignedUp) onSignedUp()
    }

    SignUpScreen(
        state = uiState,
        onFirstNameChange = viewModel::onFirstNameChange,
        onLastNameChange = viewModel::onLastNameChange,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onConfirmPasswordChange = viewModel::onConfirmPasswordChange,
        onBack = onBack,
        onContinue = viewModel::signUp,
        onLogInClick = onLogInClick
    )
}

/** Kayıt ekranı. Sadece gösterir, karar vermez. */
@Composable
fun SignUpScreen(
    state: SignUpUiState,
    onFirstNameChange: (String) -> Unit,
    onLastNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onBack: () -> Unit,
    onContinue: () -> Unit,
    onLogInClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CoreCalmColors.Background)
            .systemBarsPadding()
            .imePadding()
            .padding(horizontal = CoreCalmSpacing.xl)
    ) {

        // ---- Üst çubuk: solda geri butonu, ortada ilerleme çubuğu ----
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = CoreCalmSpacing.xs),
            contentAlignment = Alignment.Center
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .size(40.dp)
                    .background(CoreCalmColors.SurfaceContainer, CircleShape)  // bej daire
            ) {
                Icon(
                    painter = painterResource(R.drawable.round_arrow_back_24),
                    contentDescription = stringResource(R.string.back),
                    tint = CoreCalmColors.TextPrimary
                )
            }

            // 3 adımın 1.'si: Sign Up → Boy → Kilo
            StepProgressBar(currentStep = 1, totalSteps = 3)
        }

        // ---- Orta kısım (kaydırılabilir) ----
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(Modifier.height(CoreCalmSpacing.xl))

            Text(
                text = stringResource(R.string.sign_up_title),
                style = MaterialTheme.typography.headlineLarge,
                color = CoreCalmColors.TextPrimary
            )

            Spacer(Modifier.height(CoreCalmSpacing.xs))

            Text(
                text = stringResource(R.string.sign_up_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = CoreCalmColors.Secondary
            )

            Spacer(Modifier.height(CoreCalmSpacing.xl))

            // Ad ve soyad yan yana. weight(1f): ikisi de eşit genişlikte.
            Row(horizontalArrangement = Arrangement.spacedBy(CoreCalmSpacing.sm)) {
                AuthTextField(
                    value = state.firstName,
                    onValueChange = onFirstNameChange,
                    label = stringResource(R.string.first_name),
                    placeholder = stringResource(R.string.first_name_placeholder),
                    modifier = Modifier.weight(1f)
                )
                AuthTextField(
                    value = state.lastName,
                    onValueChange = onLastNameChange,
                    label = stringResource(R.string.last_name_label),
                    placeholder = stringResource(R.string.last_name_placeholder),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(CoreCalmSpacing.md))

            AuthTextField(
                value = state.email,
                onValueChange = onEmailChange,
                label = stringResource(R.string.email),
                placeholder = stringResource(R.string.email_placeholder),
                leadingIcon = R.drawable.ic_mail,
                keyboardType = KeyboardType.Email,
                errorText = state.emailError?.let { stringResource(it) }
            )

            Spacer(Modifier.height(CoreCalmSpacing.md))

            AuthTextField(
                value = state.password,
                onValueChange = onPasswordChange,
                label = stringResource(R.string.password),
                placeholder = stringResource(R.string.password_placeholder),
                leadingIcon = R.drawable.ic_lock,
                isPassword = true,
                helperText = stringResource(R.string.password_hint),       // gri ipucu
                errorText = state.passwordError?.let { stringResource(it) } // kural bozulunca kırmızı
            )

            Spacer(Modifier.height(CoreCalmSpacing.xs))

            AuthTextField(
                value = state.confirmPassword,
                onValueChange = onConfirmPasswordChange,
                label = stringResource(R.string.confirm_password),
                placeholder = stringResource(R.string.confirm_password_placeholder),
                leadingIcon = R.drawable.ic_lock,
                isPassword = true,
                errorText = state.confirmPasswordError?.let { stringResource(it) },
                imeAction = ImeAction.Done,
                onImeAction = { if (state.isSignUpEnabled) onContinue() }
            )

            // Firebase'den gelen hata (ör. "bu e-posta zaten kayıtlı")
            state.errorMessage?.let { messageId ->
                Spacer(Modifier.height(CoreCalmSpacing.xs))
                Text(
                    text = stringResource(messageId),
                    style = MaterialTheme.typography.bodyMedium,
                    color = CoreCalmColors.Error
                )
            }

            Spacer(Modifier.height(CoreCalmSpacing.md))
        }

        // ---- Alt kısım: önce link, sonra buton (tasarımdaki sıra) ----
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.have_account),
                style = MaterialTheme.typography.bodyMedium,
                color = CoreCalmColors.TextSecondary
            )
            TextButton(onClick = onLogInClick) {
                Text(
                    text = stringResource(R.string.log_in),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = CoreCalmColors.Secondary
                )
            }
        }

        Button(
            onClick = onContinue,
            enabled = state.isSignUpEnabled,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = CoreCalmSpacing.md)
                .height(CoreCalmSize.ButtonHeight),
            shape = RoundedCornerShape(CoreCalmRadius.pill),
            colors = ButtonDefaults.buttonColors(
                containerColor = CoreCalmColors.Accent,
                contentColor = CoreCalmColors.TextOnDark,
                disabledContainerColor = CoreCalmColors.Disabled,
                disabledContentColor = CoreCalmColors.TextOnDark
            )
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    color = CoreCalmColors.TextOnDark,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = stringResource(R.string.continue_label),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

// ---- Önizleme: tasarımdaki durumu taklit ediyor (şifreler eşleşmiyor) ----
@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SignUpScreenPreview() {
    CoreCalmTheme {
        SignUpScreen(
            state = SignUpUiState(
                firstName = "Elif",
                lastName = "Kaya",
                email = "elif@coreandcalm.com",
                password = "secret12345",
                confirmPassword = "secret1234"
            ),
            onFirstNameChange = {},
            onLastNameChange = {},
            onEmailChange = {},
            onPasswordChange = {},
            onConfirmPasswordChange = {},
            onBack = {},
            onContinue = {},
            onLogInClick = {}
        )
    }
}