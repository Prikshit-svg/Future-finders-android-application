package com.futurefinders.app.features.auth.presentation



import android.annotation.SuppressLint
import com.futurefinders.app.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.futurefinders.app.core.theme.FutureFindersTheme
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.futurefinders.app.features.auth.data.AuthRepositoryImpl
import com.futurefinders.app.features.auth.data.FirebaseAuthDataSource
import com.futurefinders.app.features.auth.domain.AuthRepository
import com.futurefinders.app.features.auth.presentation.components.LoginScreenBg
import com.google.firebase.auth.FirebaseAuth

@Composable
fun StudentSignUpScreen(onSignIn: () -> Unit,onGoogleSignIn: () -> Unit,
                       vm: StudentLoginVm,authViewModel: AuthViewModel) {

    LoginScreenBg(
        onSignIn,{

            SignUpCard(
                vm,
                onSignUp =  onSignIn,
                onGoogleSignIn = onGoogleSignIn,
authViewModel
            )
        },vm)
}


@Composable
fun SignUpCard(
    vm: StudentLoginVm,
    onSignUp: () -> Unit,
    onGoogleSignIn: () -> Unit,
    authViewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by authViewModel.uiState.collectAsStateWithLifecycle()
    val email = vm.emailState.collectAsState().value
    var password =vm.passwordState.collectAsState().value
    val confirmPassword = vm.confirmPasswordState.collectAsState().value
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
            // Email
            TextField(
                value = email,
                onValueChange = { vm.onEmailChange(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Enter your email", fontSize = 18.sp) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                colors = fieldColors,
                isError = uiState.emailError != null,
                supportingText = {
                    uiState.emailError?.let {
                        Text(it)
                    }
                }
            )

            Spacer(Modifier.height(16.dp))

            // Password
            TextField(
                value = password,
                onValueChange = { vm.onPasswordChange(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Enter your password", fontSize = 18.sp) },
                singleLine = true,
                visualTransformation = if (passwordVisible)
                    VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next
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
                isError = uiState.passwordError != null,
                supportingText = {
                    uiState.passwordError?.let {
                        Text(it)
                    }
                },

                colors = fieldColors
            )
            Spacer(modifier = Modifier.height(16.dp))
            //Confirm Password
            TextField(
                value = confirmPassword,
                onValueChange = { vm.onConfirmPasswordChange(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Confirm your password", fontSize = 18.sp) },
                singleLine = true,
                visualTransformation = if (passwordVisible)
                    VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { onSignUp() }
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
                isError = uiState.confirmPasswordError != null,
                supportingText = {
                    uiState.confirmPasswordError?.let {
                        Text(it)
                    }
                },
                colors = fieldColors
            )
            Spacer(Modifier.height(32.dp))

            // Sign In
            Button(
                onClick = { onSignUp()
                },
                enabled=!uiState.isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = accent,
                    contentColor = Color.Black
                )
            ) {

                Text(if (uiState.isLoading) "Creating account..."
                else "Register", fontSize = 16.sp, fontWeight = FontWeight.Medium)
            }


            Spacer(Modifier.height(8.dp))

            // OR divider
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = Color.White.copy(alpha = 0.2f)
                )
                Text(
                    "OR",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = Color.White.copy(alpha = 0.6f),
                    fontSize = 14.sp
                )
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = Color.White.copy(alpha = 0.2f)
                )
            }

            Spacer(Modifier.height(20.dp))

            // Google button
            Button(
                onClick = onGoogleSignIn,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = accent,
                    contentColor = Color.White
                ),
                enabled = !uiState.isLoading
            ) {
                Image(
                    painter = painterResource(R.drawable.google_ic),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    "Sign up with Google",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StudentSignUpScreenPrev() {
    FutureFindersTheme {

        StudentSignUpScreen(onSignIn = {},vm = StudentLoginVm(),
            onGoogleSignIn = {},authViewModel = AuthViewModel(AuthRepositoryImpl(
                FirebaseAuthDataSource(FirebaseAuth.getInstance())
            ),AuthValidator()))
    }
}
