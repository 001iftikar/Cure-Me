package com.example.cureme.presentation.auth.signup_screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.cureme.presentation.components.AuthScreenBackgroundComponent
import com.example.cureme.presentation.components.TextFieldComponent
import com.example.cureme.ui.theme.DarkGreen

@Composable
fun SignUpScreen(
    onSignUp:() -> Unit,
    onAccountExistsClick: () -> Unit
) {
    var patientName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var verifyPassword by rememberSaveable { mutableStateOf("") }
    var isPasswordVisible by rememberSaveable { mutableStateOf(false) }
    var isVerifyPasswordVisible by rememberSaveable { mutableStateOf(false) }
    var passwordError by rememberSaveable { mutableStateOf(false) }
    val buttonEnabled by remember { derivedStateOf {
        patientName.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && verifyPassword.isNotEmpty() && !passwordError
    } }

    AuthScreenBackgroundComponent {
        Column(
            modifier = Modifier
                .systemBarsPadding()
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TextFieldComponent(
                modifier = Modifier.fillMaxWidth(),
                value = patientName,
                label = "Name",
                onValueChange = { patientName = it },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words
                )
            )

            TextFieldComponent(
                modifier = Modifier.fillMaxWidth(),
                value = email,
                label = "Email",
                onValueChange = { email = it }
            )

            TextFieldComponent(
                modifier = Modifier.fillMaxWidth(),
                value = password,
                label = "Password",
                onValueChange = {
                    password = it
                    if (verifyPassword.isNotEmpty()) {
                        passwordError = password != verifyPassword
                    }
                },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            isPasswordVisible = !isPasswordVisible
                        }
                    ) {
                        Icon(
                            imageVector = if (isPasswordVisible) Icons.Default.Visibility else
                                Icons.Default.VisibilityOff,
                            contentDescription = null,
                            tint = if (isPasswordVisible) Color.Green else Color.Red
                        )
                    }
                },
                visualTransformation = if (!isPasswordVisible) PasswordVisualTransformation() else VisualTransformation.None
            )

            TextFieldComponent(
                modifier = Modifier.fillMaxWidth(),
                value = verifyPassword,
                label = "Verify password",
                onValueChange = {
                    verifyPassword = it
                    passwordError = password != verifyPassword
                },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            isVerifyPasswordVisible = !isVerifyPasswordVisible
                        }
                    ) {
                        Icon(
                            imageVector = if (isVerifyPasswordVisible) Icons.Default.Visibility else
                                Icons.Default.VisibilityOff,
                            contentDescription = null,
                            tint = if (isVerifyPasswordVisible) Color.Green else Color.Red
                        )
                    }
                },
                visualTransformation = if (!isVerifyPasswordVisible) PasswordVisualTransformation() else VisualTransformation.None
            )
            if (passwordError) {
                Text(
                    text = "passwords don't match",
                    color = Color.Red,
                    style = MaterialTheme.typography.titleSmall
                )
            }

            Button(
                onClick = onSignUp,
                colors = ButtonDefaults.buttonColors(
                    containerColor = DarkGreen,
                    contentColor = Color.White
                ),
                enabled = buttonEnabled
            ) {
                Text(
                    text = "Sign up",
                    color = Color.White
                )
            }

            Spacer(Modifier.height(8.dp))
            Text(
                text = "I already registered!",
                color = Color.Green,
                modifier = Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onAccountExistsClick
                )
            )
        }
    }
}

























