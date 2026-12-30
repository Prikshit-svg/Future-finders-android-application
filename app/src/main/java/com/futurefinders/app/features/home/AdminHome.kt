package com.futurefinders.app.features.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.futurefinders.app.core.theme.yellow1

private val ScreenColor = Color(0xFF0B0F19)
private val CardColor = Color(0xFF151722)
private val BorderColor = Color(0xFF2A2D38)
private val AvatarColor = Color(0xFF6C63FF)
private val MutedText = Color(0xFF9A9CA5)

@Composable
fun AdminDashboardScreen(
    email: String,
    onSignOut: () -> Unit,
    onCreateFaculty: () -> Unit = {},
    onAssignCourses: () -> Unit = {},
    onViewUsers: () -> Unit = {},
    onViewFaculty: () -> Unit = {}
) {
    Scaffold(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp, vertical = 14.dp).padding(it)
        ) {
            AdminHeader(email, onSignOut)

            SectionTitle("Management")
            WideCard(
                Icons.Filled.PersonAdd,
                "Create Faculty",
                "Add faculty members",
                onCreateFaculty
            )
            Spacer(Modifier.height(16.dp))
            WideCard(
                Icons.AutoMirrored.Filled.MenuBook,
                "Assign Courses",
                "Allocate courses to faculty",
                onAssignCourses
            )

            SectionTitle("Directory")
            CardRow {
                TallCard(Icons.Outlined.People, "View Users", "All registered users", onViewUsers)
                TallCard(
                    Icons.Outlined.School,
                    "View Faculty",
                    "All faculty members",
                    onViewFaculty
                )
            }
        }
    }
}

@Composable
private fun AdminHeader(email: String, onSignOut: () -> Unit) {
    var menuOpen by remember { mutableStateOf(false) }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(48.dp).background(AvatarColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.AdminPanelSettings, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary)
        }
        Column(Modifier.weight(1f).padding(start = 14.dp)) {
            Text("Admin", color = MaterialTheme.colorScheme.onBackground
                , fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
            Text(
                email,
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Box {
            IconButton(onClick = { menuOpen = true }) {
                Icon(Icons.Filled.MoreVert, contentDescription = "More options", tint = MaterialTheme.colorScheme.onBackground)
            }
            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }, containerColor = MaterialTheme.colorScheme.background) {
                DropdownMenuItem(
                    text = { Text("Sign out",color = MaterialTheme.colorScheme.onBackground) },
                    onClick = {
                        menuOpen = false
                        onSignOut()
                    },

                )
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text,
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 21.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(top = 32.dp, bottom = 20.dp)
    )
}

@Composable
private fun CardRow(content: @Composable RowScope.() -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        content = content
    )
}

@Composable
private fun DashboardCard(
    onClick: () -> Unit,
    modifier: Modifier,
    content: @Composable () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = if (isSystemInDarkTheme()) CardColor else yellow1,
        border = BorderStroke(1.dp, BorderColor),
        content = content
    )
}

@Composable
private fun RowScope.TallCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    DashboardCard(onClick, Modifier.weight(1f).fillMaxHeight()) {
        Column(Modifier.padding(16.dp)) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onBackground, modifier = Modifier.size(28.dp))
            Spacer(Modifier.height(36.dp))
            CardText(title, subtitle)
        }
    }
}

@Composable
private fun WideCard(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    DashboardCard(onClick, Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 22.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onBackground, modifier = Modifier.size(28.dp))
            Column(Modifier.padding(start = 14.dp)) {
                CardText(title, subtitle)
            }
        }
    }
}

@Composable
private fun CardText(title: String, subtitle: String) {
    Text(title, color = MaterialTheme.colorScheme.onBackground, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
    Spacer(Modifier.height(4.dp))
    Text(subtitle, color = MutedText, fontSize = 12.sp)
}






@Preview(widthDp = 360, heightDp = 750)
@Composable
private fun AdminDashboardPreview() {
    MaterialTheme {
        AdminDashboardScreen(email = "admin@futurefinders.com", onSignOut = {})
    }
}