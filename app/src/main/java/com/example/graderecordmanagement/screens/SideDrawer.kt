package com.example.graderecordmanagement.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SideDrawerContent(
    onDashboardClick: () -> Unit,
    onStudentsClick: () -> Unit,
    onSubjectsClick: () -> Unit,
    onGradesClick: () -> Unit,
    onReportsClick: () -> Unit,
    onLogoutClick: () -> Unit
) {

    ModalDrawerSheet(
        modifier = Modifier.width(250.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // HEADER
        Text(
            text = "Grade Record\nManagement System",
            modifier = Modifier.padding(start = 16.dp),
            fontSize = 18.sp,
            fontFamily = FontFamily.Serif,
            color = Color(0xFFE91E63)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Spacer(modifier = Modifier.height(12.dp))

        DrawerMenuItem(
            text = "Dashboard",
            onClick = onDashboardClick
        )

        DrawerMenuItem(
            text = "Students",
            onClick = onStudentsClick
        )

        DrawerMenuItem(
            text = "Subjects",
            onClick = onSubjectsClick
        )

        DrawerMenuItem(
            text = "Grades",
            onClick = onGradesClick
        )

        DrawerMenuItem(
            text = "Reports",
            onClick = onReportsClick
        )

        DrawerMenuItem(
            text = "Logout",
            onClick = onLogoutClick
        )

        HorizontalDivider(
            thickness = 3.dp,
            color = Color.DarkGray
        )
    }
}

@Composable
fun DrawerMenuItem(
    text: String,
    onClick: () -> Unit
) {

    HorizontalDivider(
        thickness = 3.dp,
        color = Color.DarkGray
    )

    TextButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {

        Text(
            text = text,
            fontFamily = FontFamily.Serif,
            color = Color.Black,
            fontSize = 16.sp
        )
    }
}