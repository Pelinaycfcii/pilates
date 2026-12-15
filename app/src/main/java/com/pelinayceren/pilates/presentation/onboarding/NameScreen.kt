package com.pelinayceren.pilates.presentation.onboarding

import android.R.attr.name
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CheckboxDefaults.colors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.presentation.onboarding.components.StepProgressBar
import com.pelinayceren.pilates.ui.theme.CoreCalmColors
import com.pelinayceren.pilates.ui.theme.CoreCalmRadius
import com.pelinayceren.pilates.ui.theme.CoreCalmSize
import com.pelinayceren.pilates.ui.theme.CoreCalmSpacing
import com.pelinayceren.pilates.ui.theme.CoreCalmTheme

@Composable
fun NameScreen(
    onBack: () -> Unit,
    onContinue: (firstName: String, lastName: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    val totalSteps = 4
    val currentStep = 1
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CoreCalmColors.Background)
            .statusBarsPadding() //saat pil çubuğunun altı
            .navigationBarsPadding() //alt gezinme çubuğunun altında kalması
            .imePadding() //klavye açılınca içerik yukarı kalksın
            .padding(horizontal = CoreCalmSpacing.lg)

    ) {
        // ---- Üst çubuk: geri oku + ilerleme ----
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(
                    painter = painterResource(R.drawable.round_arrow_back_24),
                    contentDescription = stringResource(R.string.back),
                    tint = CoreCalmColors.TextPrimary
                )
            }

            StepProgressBar(
                totalSteps = totalSteps, currentStep = currentStep, modifier = Modifier.weight(1f)

            )
            Spacer(Modifier.width(CoreCalmSize.MinTouchTarget))

        }
        Spacer(Modifier.height(CoreCalmSpacing.xl))
        Text(
            text = stringResource(R.string.name_title),
            style = MaterialTheme.typography.displaySmall,
            color = CoreCalmColors.TextPrimary
        )
        Spacer(Modifier.height(CoreCalmSpacing.sm))
        Text(
            text = stringResource(R.string.name_helper),
            style = MaterialTheme.typography.bodyLarge,
            color = CoreCalmColors.TextSecondary
        )
        Spacer(Modifier.height(CoreCalmSpacing.xxl))
        OutlinedTextField(
            value = firstName,
            onValueChange = {
                firstName = it
            },
            singleLine = true,
            shape = RoundedCornerShape(CoreCalmRadius.md),
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words, imeAction = ImeAction.Next
            ),
            placeholder = { Text(stringResource(R.string.first_name)) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = CoreCalmColors.Primary,
                unfocusedBorderColor = CoreCalmColors.OutlineVariant,
                focusedContainerColor = CoreCalmColors.SurfaceElevated,
                unfocusedContainerColor = CoreCalmColors.SurfaceElevated,
                focusedLabelColor = CoreCalmColors.Secondary,
                cursorColor = CoreCalmColors.Secondary
            ),
            modifier = Modifier.fillMaxWidth(),
        )


        Spacer(Modifier.height(CoreCalmSpacing.md))
        OutlinedTextField(
            value = lastName,
            onValueChange = {
                lastName = it
            },
            singleLine = true,
            shape = RoundedCornerShape(CoreCalmRadius.md),
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words, imeAction = ImeAction.Done
            ),
            placeholder = { Text(stringResource(R.string.last_name)) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = CoreCalmColors.Primary,
                unfocusedBorderColor = CoreCalmColors.OutlineVariant,
                focusedContainerColor = CoreCalmColors.SurfaceElevated,
                unfocusedContainerColor = CoreCalmColors.SurfaceElevated,
                focusedLabelColor = CoreCalmColors.Secondary,
                cursorColor = CoreCalmColors.Secondary
            ),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.weight(1f))

        Button(
            onClick = { onContinue(firstName.trim(), lastName.trim()) },
            enabled = firstName.isNotBlank(),
            colors = ButtonDefaults.buttonColors(
                disabledContentColor = CoreCalmColors.TextOnDark,
                disabledContainerColor = CoreCalmColors.Disabled
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(CoreCalmSize.ButtonHeight)

        ) {
            Text(text = stringResource(R.string.continue_label))
        }
        Spacer(Modifier.height(CoreCalmSpacing.lg))

    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun NameScreenPreview() {
    CoreCalmTheme {
        NameScreen(onBack = {}, onContinue = { _, _ -> })
    }
}





