package com.futurefinders.app.features.auth.presentation

import com.futurefinders.app.R
import androidx.compose.ui.tooling.preview.Preview
import com.futurefinders.app.core.theme.FutureFindersTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.futurefinders.app.features.auth.presentation.components.LoginOptionCard
import kotlinx.coroutines.delay
@Composable
fun LoginScreen(modifier: Modifier = Modifier,
    onUserLogin: () -> Unit,
    onFacultyLogin: () -> Unit,
    onAdminLogin: () -> Unit
) {
    var showOptions by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(1200) // hold the splash, then reveal
        showOptions = true
    }

    val progress by animateFloatAsState(
        targetValue = if (showOptions) 1f else 0f,
        animationSpec = tween(700, easing = FastOutSlowInEasing),
        label = "progress"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B1A33))
    ) {
        Image(
            painter = painterResource(R.drawable.gemini_generated_image_full),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    transformOrigin = TransformOrigin(0.5f, 0f) // scale from the top
                    val s = 1f + 0.15f * progress
                    scaleX = s
                    scaleY = s
                    translationY = -size.height * 0.14f * progress // logo moves up
                },
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
                .graphicsLayer {
                    alpha = progress
                    translationY = (1f - progress) * 60.dp.toPx()
                },
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LoginOptionCard("User Login", Icons.Outlined.Person, onUserLogin)
            LoginOptionCard("Faculty Login", Icons.Outlined.School, onFacultyLogin)
            LoginOptionCard("Admin Login", Icons.Outlined.AdminPanelSettings, onAdminLogin)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    FutureFindersTheme {
        LoginScreen(
            onUserLogin = {},
            onFacultyLogin = {},
            onAdminLogin = {}
        )
    }
}

