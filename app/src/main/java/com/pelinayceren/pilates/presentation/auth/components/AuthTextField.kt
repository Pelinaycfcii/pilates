package com.pelinayceren.pilates.presentation.auth.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation.Companion.keyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.core.theme.CoreCalmColors
import com.pelinayceren.pilates.core.theme.CoreCalmSpacing
import com.pelinayceren.pilates.core.theme.CoreCalmRadius
import com.pelinayceren.pilates.core.theme.CoreCalmTheme


@Composable
fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    @DrawableRes leadingIcon: Int? = null,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
    helperText: String? = null,
    errorText: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    onImeAction: () -> Unit = {}
) {

    var passwordVisible by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {

        // ---- Etiket ----
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = CoreCalmColors.TextPrimary,
            modifier = Modifier.padding(start = CoreCalmSpacing.xxs)
        )

        Spacer(Modifier.height(CoreCalmSpacing.xs))

        // ---- Kutu ----
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = {
                Text(text = placeholder, color = CoreCalmColors.TextSecondary)
            },
            leadingIcon = leadingIcon?.let { iconId ->
                {
                    Icon(
                        painter = painterResource(iconId),
                        contentDescription = null,
                        tint = CoreCalmColors.TextSecondary
                    )
                }
            },
            // Şifre kutusuysa sağa göz butonu koy, değilse hiçbir şey koyma (null)
            trailingIcon = if (isPassword) {
                {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            painter = painterResource(
                                if (passwordVisible) R.drawable.ic_visibility_off
                                else R.drawable.ic_visibility
                            ),
                            contentDescription = stringResource(
                                if (passwordVisible) R.string.hide_password
                                else R.string.show_password
                            ),
                            tint = CoreCalmColors.TextSecondary
                        )
                    }
                }
            } else null,

            visualTransformation =
                if (isPassword && !passwordVisible) PasswordVisualTransformation()
                else VisualTransformation.None,
            isError = errorText != null,
            supportingText = when {
                errorText != null -> {
                    { Text(text = errorText) }
                }

                helperText != null -> {
                    { Text(text = helperText, color = CoreCalmColors.TextSecondary) }
                }

                else -> null
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = if (isPassword) KeyboardType.Password else keyboardType,
                imeAction = imeAction
            ),
            keyboardActions = KeyboardActions(onAny = { onImeAction() }),
            shape = RoundedCornerShape(CoreCalmRadius.md),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = CoreCalmColors.Primary,
                unfocusedBorderColor = CoreCalmColors.OutlineVariant,
                focusedContainerColor = CoreCalmColors.SurfaceElevated,
                unfocusedContainerColor = CoreCalmColors.SurfaceElevated,
                cursorColor = CoreCalmColors.Primary
            )
        )
    }
}

// ---- Önizleme: sağdaki Split/Design görünümünde kutuları görmek için ----
@Preview(showBackground = true)
@Composable
private fun AuthTextFieldPreview() {
    CoreCalmTheme {
        Column(Modifier.padding(CoreCalmSpacing.md)) {
            AuthTextField(
                value = "",
                onValueChange = {},
                label = "Email",
                placeholder = "you@example.com",
                leadingIcon = R.drawable.ic_mail,
                keyboardType = KeyboardType.Email
            )
            Spacer(Modifier.height(CoreCalmSpacing.md))
            AuthTextField(
                value = "secret123",
                onValueChange = {},
                label = "Password",
                placeholder = "••••••••",
                leadingIcon = R.drawable.ic_lock,
                isPassword = true,
                imeAction = ImeAction.Done
            )
        }
    }
}