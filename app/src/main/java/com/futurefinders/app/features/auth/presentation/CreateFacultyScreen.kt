package com.futurefinders.app.features.admin.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.futurefinders.app.features.auth.data.model.FacultyClass
import com.futurefinders.app.features.auth.presentation.AdminVm

@Composable
fun CreateFacultyDialog(viewModel: AdminVm, onDismiss: () -> Unit) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var department by rememberSaveable { mutableStateOf("") }

    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) {
            name = ""; email = ""; department = ""
        }
    }

    Surface(
        shape = RoundedCornerShape(24.dp),
        tonalElevation = 6.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Create Faculty", style = MaterialTheme.typography.headlineSmall)

            Field(name, { name = it }, "Full name")
            Field(email, { email = it }, "Email", KeyboardType.Email)
            Field(department, { department = it }, "Department")
val faculty= FacultyClass(name.trim(), email.trim(), department.trim())
            state.message?.let { Text(it) }
            if (state.pendingInviteEmail != null) {
                OutlinedButton(onClick = viewModel::resendInvite, enabled = !state.isLoading) {
                    Text("Resend invite")
                }
            }

            Row(
                modifier = Modifier.align(Alignment.End),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextButton(onClick = onDismiss, enabled = !state.isLoading) {
                    Text("Cancel")
                }
                Button(
                    onClick = { viewModel.create(faculty) },
                    enabled = !state.isLoading
                ) {
                    Text(if (state.isLoading) "Please wait…" else "Create")
                }
            }
        }
    }
}

@Composable
private fun Field(
    value: String,
    onChange: (String) -> Unit,
    label: String,
    keyboard: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboard),
        modifier = Modifier.fillMaxWidth()
    )
}