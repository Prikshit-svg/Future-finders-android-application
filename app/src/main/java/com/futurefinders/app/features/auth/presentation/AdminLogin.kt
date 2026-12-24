package com.futurefinders.app.features.auth.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.futurefinders.app.R
import com.futurefinders.app.features.auth.presentation.components.LoginScreenBg

@Composable
fun AdminLoginScreen(onSignIn: () -> Unit, vm: StudentLoginVm) {
    LoginScreenBg(
        onSignIn,
        {
            AdminLoginCard(
                vm,
                onSignIn = onSignIn,
                onForgotPassword = {},
                onGoogleSignIn = {}
            )
        },
        vm
    )
}


@Composable
fun AdminLoginCard(
    vm: StudentLoginVm,
    onSignIn: () -> Unit,
    onForgotPassword: () -> Unit,
    onGoogleSignIn: () -> Unit,
    modifier: Modifier = Modifier
) {
    val email = vm.aEmailState.collectAsState().value
    val password =vm.aPasswordState.collectAsState().value
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    val accent = Color(0xFF6C63FF)
    val fieldColors = TextFieldDefaults.colors(
        focusedContainerColor = Color.Transparent,
        unfocusedContainerColor = Color.Transparent,
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        focusedIndicatorColor = accent,
        unfocusedIndicatorColor = Color.White.copy(alpha = 0.85f),
        cursorColor = accent,
        focusedPlaceholderColor = Color.White.copy(alpha = 0.55f),
        unfocusedPlaceholderColor = Color.White.copy(alpha = 0.55f)
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF060606)),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f)),
        elevation= CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(painter = painterResource(R.drawable.image_cf811c),modifier=Modifier.size(100.dp),contentDescription = null)
            Spacer(Modifier.height(20.dp))
            Text("Admin Portal", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            // Email
            TextField(
                value = email,
                onValueChange = { vm.onaEmailChange(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Enter your email", fontSize = 18.sp) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                colors = fieldColors
            )

            Spacer(Modifier.height(16.dp))

            // Password
            TextField(
                value = password,
                onValueChange = { vm.onaPasswordChange(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Enter your password", fontSize = 18.sp) },
                singleLine = true,
                visualTransformation = if (passwordVisible)
                    VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { onSignIn() }
                ),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible)
                                Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                            contentDescription = if (passwordVisible)
                                "Hide password" else "Show password",
                            tint = Color.White.copy(alpha = 0.7f)
                        )
                    }
                },
                colors = fieldColors
            )

            Spacer(Modifier.height(32.dp))

            // Sign In
            Button(
                onClick = { onSignIn() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = accent,
                    contentColor = Color.Black
                )
            ) {
                Text("Sign In", fontSize = 16.sp, fontWeight = FontWeight.Medium)
            }


        }}}

@Preview
@Composable
private fun Prev(){
    AdminLoginScreen(onSignIn = {},vm = StudentLoginVm())
}