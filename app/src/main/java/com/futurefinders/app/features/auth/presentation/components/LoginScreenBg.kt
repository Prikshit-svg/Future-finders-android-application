package com.futurefinders.app.features.auth.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.futurefinders.app.R
import com.futurefinders.app.features.auth.presentation.LoginCard
import com.futurefinders.app.features.auth.presentation.StudentLoginVm

@Composable
fun LoginScreenBg(onSignIn: () -> Unit, content:@Composable ()-> Unit, vm: StudentLoginVm) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0b0f1a))
            .padding(24.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.fflogo),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 48.dp)
                .fillMaxWidth()
        )
        Card(modifier = Modifier.align(Alignment.Center).clip(RoundedCornerShape(24.dp))) {
            Column(Modifier.fillMaxWidth()){
               content()
            }
        }
    }
}