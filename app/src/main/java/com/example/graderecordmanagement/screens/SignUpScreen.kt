package com.example.graderecordmanagement.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.graderecordmanagement.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun SignUpScreen(

    onBackToLogin: () -> Unit,

    onCreateAccount: (

        fullName: String,
        email: String,
        password: String,
        role: String,
        studentID: String,
        course: String,
        semester: String

    ) -> Unit

) {

    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var studentID by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var semester by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("Student") }
    var expanded by remember { mutableStateOf(false) }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPink)
            .padding(20.dp)
            .verticalScroll(rememberScrollState())

    ) {

        Spacer(modifier = Modifier.height(70.dp))

        Text(
            text = "Sign Up",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = HotPink
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text("Full Name:", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(5.dp))

        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text("Email:", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(5.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text("Create Password:", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(5.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text("Confirm Password:", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(5.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text("Role:", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(5.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = {
                expanded = !expanded
            }
        ) {

            OutlinedTextField(
                value = role,
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = {
                    expanded = false
                }
            ) {

                DropdownMenuItem(
                    text = { Text("Student") },
                    onClick = {
                        role = "Student"
                        expanded = false
                    }
                )

                DropdownMenuItem(
                    text = { Text("Lecturer") },
                    onClick = {
                        role = "Lecturer"
                        expanded = false
                    }
                )
            }
        }

        if (role == "Student") {

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                "Student ID:",
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(5.dp))

            OutlinedTextField(
                value = studentID,
                onValueChange = {
                    studentID = it
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                "Course:",
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(5.dp))

            OutlinedTextField(
                value = course,
                onValueChange = {
                    course = it
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                "Semester:",
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(5.dp))

            OutlinedTextField(
                value = semester,
                onValueChange = {
                    semester = it
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            )
        }

        Spacer(modifier = Modifier.height(35.dp))

        Button(

            onClick = {

                if (
                    fullName.isNotEmpty() &&
                    email.isNotEmpty() &&
                    password.isNotEmpty() &&
                    confirmPassword.isNotEmpty() &&
                    password == confirmPassword
                ) {

                    onCreateAccount(
                        fullName,
                        email,
                        password,
                        role,
                        studentID,
                        course,
                        semester
                    )
                }
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = HotPink
            ),

            shape = RoundedCornerShape(30.dp)

        ) {

            Text("Create Account")
        }

        Spacer(modifier = Modifier.height(10.dp))

        TextButton(
            onClick = onBackToLogin
        ) {

            Text("← Back to Login")
        }
    }
}