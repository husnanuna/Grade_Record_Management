package com.example.graderecordmanagement.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.graderecordmanagement.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun LoginScreen(

    onLoginSuccess: (
        email: String,
        password: String,
        role: String
    ) -> Unit,

    onNavigateToSignUp: () -> Unit,

    onNavigateToForgotPassword: () -> Unit

) {

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    // ROLE DROPDOWN
    var selectedRole by remember {
        mutableStateOf("Student")
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    val roles = listOf(
        "Student",
        "Lecturer"
    )

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPink),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        // TOP HEADER
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(HotPink)
                .padding(vertical = 24.dp),

            contentAlignment = Alignment.Center

        ) {

            Text(

                text = "GRADE RECORD MANAGEMENT",

                color = BackgroundPink,

                fontSize = 22.sp,

                fontWeight = FontWeight.Bold,

                fontFamily = FontFamily.Serif
            )
        }

        Spacer(modifier = Modifier.height(45.dp))

        // PROFILE ICON
        Box(

            modifier = Modifier
                .size(100.dp)
                .background(White, shape = CircleShape),

            contentAlignment = Alignment.Center

        ) {

            Text(
                text = "👤",
                fontSize = 46.sp
            )
        }

        Spacer(modifier = Modifier.height(35.dp))

        // EMAIL
        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)

        ) {

            Text(

                text = "Email:",

                color = Color.Black,

                fontSize = 14.sp,

                fontWeight = FontWeight.SemiBold,

                fontFamily = FontFamily.SansSerif,

                modifier = Modifier.padding(
                    start = 12.dp,
                    bottom = 6.dp
                )
            )

            OutlinedTextField(

                value = email,

                onValueChange = {
                    email = it
                },

                shape = RoundedCornerShape(28.dp),

                colors = TextFieldDefaults.colors(
                    focusedContainerColor = FieldBackground,
                    unfocusedContainerColor = FieldBackground,
                    focusedIndicatorColor = PrimaryPink,
                    unfocusedIndicatorColor = Color.Transparent
                ),

                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // PASSWORD
        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)

        ) {

            Text(

                text = "Password:",

                color = Color.Black,

                fontSize = 14.sp,

                fontWeight = FontWeight.SemiBold,

                fontFamily = FontFamily.SansSerif,

                modifier = Modifier.padding(
                    start = 12.dp,
                    bottom = 6.dp
                )
            )

            OutlinedTextField(

                value = password,

                onValueChange = {
                    password = it
                },

                visualTransformation = PasswordVisualTransformation(),

                shape = RoundedCornerShape(28.dp),

                colors = TextFieldDefaults.colors(
                    focusedContainerColor = FieldBackground,
                    unfocusedContainerColor = FieldBackground,
                    focusedIndicatorColor = PrimaryPink,
                    unfocusedIndicatorColor = Color.Transparent
                ),

                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ROLE
        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)

        ) {

            Text(

                text = "Role:",

                color = Color.Black,

                fontSize = 14.sp,

                fontWeight = FontWeight.SemiBold,

                fontFamily = FontFamily.SansSerif,

                modifier = Modifier.padding(
                    start = 12.dp,
                    bottom = 6.dp
                )
            )

            ExposedDropdownMenuBox(

                expanded = expanded,

                onExpandedChange = {

                    expanded = !expanded
                }

            ) {

                OutlinedTextField(

                    value = selectedRole,

                    onValueChange = {},

                    readOnly = true,

                    trailingIcon = {

                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expanded
                        )
                    },

                    shape = RoundedCornerShape(28.dp),

                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = FieldBackground,
                        unfocusedContainerColor = FieldBackground,
                        focusedIndicatorColor = PrimaryPink,
                        unfocusedIndicatorColor = Color.Transparent
                    ),

                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(

                    expanded = expanded,

                    onDismissRequest = {

                        expanded = false
                    }

                ) {

                    roles.forEach { role ->

                        DropdownMenuItem(

                            text = {
                                Text(role)
                            },

                            onClick = {

                                selectedRole = role
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(35.dp))

        // LOGIN BUTTON
        Button(

            onClick = {

                onLoginSuccess(
                    email,
                    password,
                    selectedRole
                )
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = HotPink
            ),

            shape = RoundedCornerShape(28.dp),

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 55.dp)
                .height(50.dp)

        ) {

            Text(

                text = "LOGIN",

                color = Color.Black,

                fontSize = 16.sp,

                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // NAVIGATION LINKS
        TextButton(
            onClick = onNavigateToSignUp
        ) {

            Text(
                text = "Don't have an account? Sign Up Here",
                color = Color.Blue
            )
        }

        TextButton(
            onClick = onNavigateToForgotPassword
        ) {

            Text(
                text = "Forgot Password?",
                color = Color.Blue
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {

    LoginScreen(

        onLoginSuccess = { _, _, _ -> },

        onNavigateToSignUp = {},

        onNavigateToForgotPassword = {}
    )
}