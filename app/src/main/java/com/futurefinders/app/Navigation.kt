package com.futurefinders.app

import com.futurefinders.app.features.auth.domain.UserRole
import com.futurefinders.app.features.home.RoleDashboard
import android.widget.Toast
import android.app.Activity
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.futurefinders.app.core.navigation.AppDestinations
import com.futurefinders.app.features.auth.data.GoogleAuthClient
import com.futurefinders.app.features.auth.domain.SessionUiState
import com.futurefinders.app.features.auth.presentation.AdminLoginScreen
import com.futurefinders.app.features.auth.presentation.AuthViewModel
import com.futurefinders.app.features.auth.presentation.EmailVerificationScreen
import com.futurefinders.app.features.auth.presentation.FacultyLoginScreen
import com.futurefinders.app.features.auth.presentation.ForgotPasswordScreen
import com.futurefinders.app.features.auth.presentation.LoginScreen
import com.futurefinders.app.features.auth.presentation.RegisterScreen
import com.futurefinders.app.features.auth.presentation.SessionViewModel
import com.futurefinders.app.features.auth.presentation.StudentLoginScreen
import com.futurefinders.app.features.auth.presentation.StudentLoginVm
import com.futurefinders.app.features.auth.presentation.StudentSignUpScreen
import com.futurefinders.app.features.home.HomeScreen
import kotlinx.coroutines.launch

@Composable
fun Navigation(modifier: Modifier= Modifier,vm: StudentLoginVm,authViewModel: AuthViewModel,
               googleAuthClient: GoogleAuthClient,context: Context,activity: Activity,
               sessionViewModel: SessionViewModel
){
    val navController = rememberNavController()
    val scope = rememberCoroutineScope()


    val sessionState by sessionViewModel.sessionState
        .collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {

        val observer = LifecycleEventObserver { _, event ->

            if (event == Lifecycle.Event.ON_RESUME) {

                if (
                    sessionState is
                            SessionUiState.EmailVerificationRequired
                ) {
                    sessionViewModel.checkSession()
                }
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }




    LaunchedEffect(sessionState) {

        val destination = when (sessionState) {

            is SessionUiState.Unauthenticated ->
                AppDestinations.Register

            is SessionUiState.Authenticated ->
                when ((sessionState as SessionUiState.Authenticated).user.role) {
                    UserRole.Faculty -> AppDestinations.FacultyHome
                    UserRole.Admin -> AppDestinations.AdminHome
                    else -> AppDestinations.Home
                }

            is SessionUiState.EmailVerificationRequired ->
                AppDestinations.EmailVerification

            else -> null
        }

        destination?.let {
            navController.navigate(it.route) {
                popUpTo(navController.graph.id) {
                    inclusive = true
                }

                launchSingleTop = true
            }
        }
    }
    // Login and sign-up screens don't all show errors yet, so surface them here.
    val authUiState by authViewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(authUiState.errorMessage) {
        authUiState.errorMessage?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
        }
    }

    LaunchedEffect(sessionState) {
        (sessionState as? SessionUiState.Error)?.let {
            Toast.makeText(context, it.message, Toast.LENGTH_LONG).show()
        }
    }

    NavHost(navController = navController, startDestination = AppDestinations.Register.route){

        composable(AppDestinations.Register.route){
            RegisterScreen(onCreateAccount = {   navController.navigate(AppDestinations.CreateAccount.route)  },
                onGuest = {
                    navController.navigate(AppDestinations.Home.route)
                },onSignIn = {navController.navigate(AppDestinations.Login.route)})

        }

        composable (AppDestinations.Login.route){
            LoginScreen(onUserLogin = {navController.navigate(AppDestinations.UserLogin.route)},
                onFacultyLogin = {navController.navigate(AppDestinations.FacultyLogin.route)},
                onAdminLogin = {navController.navigate(AppDestinations.AdminLogin.route)})
        }

        composable(AppDestinations.UserLogin.route){
            StudentLoginScreen(onSignIn = {
                authViewModel.login(vm.emailState.value,vm.passwordState.value)
            },{
                scope.launch {
                    try
                    {
                        val user = googleAuthClient.getGoogleTokenId(activity)
                        authViewModel.signInWithGoogle(user.id)
                    }catch (e: Exception){
                        Toast.makeText(context, "Google sign-in failed", Toast.LENGTH_SHORT).show()


                    }
                }
            },vm,{
                navController.navigate(AppDestinations.ForgotPass.route)
            })
        }

        composable(AppDestinations.FacultyLogin.route){
            FacultyLoginScreen(onSignIn = {
                authViewModel.login(vm.fEmailState.value, vm.fPasswordState.value)
            },vm)
        }

        composable(AppDestinations.AdminLogin.route){
            AdminLoginScreen(onSignIn = {
                authViewModel.login(vm.aEmailState.value, vm.aPasswordState.value)
            },vm)
        }

        composable(AppDestinations.CreateAccount.route){
            StudentSignUpScreen({
                authViewModel.register(
                    vm.emailState.value,
                    vm.passwordState.value,
                    confirmPassword = vm.confirmPasswordState.value
                )
            },
                onGoogleSignIn = {
                    scope.launch {
                        try
                        {
                            val user = googleAuthClient.getGoogleTokenId(activity)
                            authViewModel.signInWithGoogle(user.id)
                        }catch (e: Exception){
                            Toast.makeText(context, "Google sign-in failed", Toast.LENGTH_SHORT).show()


                        }
                    }
                },vm,authViewModel)
        }

        composable(AppDestinations.EmailVerification.route){
            EmailVerificationScreen(authViewModel,onVerified = { sessionViewModel.checkSession() },
                onBackToLogin = {
                    authViewModel.resetState()
                    sessionViewModel.logout()
                }, onBackToRegister = {
                    authViewModel.resetState()
                    sessionViewModel.logout()
                }
                )
        }

        composable(AppDestinations.ForgotPass.route){
            ForgotPasswordScreen(authViewModel,vm)
        }

        composable(AppDestinations.FacultyHome.route){
            RoleDashboard("Faculty Dashboard") {
                authViewModel.resetState()
                sessionViewModel.logout()
            }
        }

        composable(AppDestinations.AdminHome.route){
            RoleDashboard("Admin Dashboard") {
                authViewModel.resetState()
                sessionViewModel.logout()
            }
        }

        composable(AppDestinations.Home.route){
            HomeScreen(onNavigate = {}, onFreeDemo = {}, onOnlineCourses = {}, onWhatsApp = {},
                onLogout = {
                    authViewModel.resetState()
                    sessionViewModel.logout()
                })
        }

    }
}