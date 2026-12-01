package com.example.graderecordmanagement.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.graderecordmanagement.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddStudentScreen(

    student: Student? = null,

    ownerEmail: String,

    onClose: () -> Unit,

    onSaveStudent: (Student) -> Unit

) {

    var fullName by remember {
        mutableStateOf(student?.name ?: "")
    }

    var studentId by remember {
        mutableStateOf(student?.id ?: "")
    }

    var email by remember {
        mutableStateOf(student?.email ?: "")
    }

    var course by remember {
        mutableStateOf(student?.course ?: "")
    }

    var semester by remember {
        mutableStateOf(student?.semester ?: "")
    }

    var semesterExpanded by remember {
        mutableStateOf(false)
    }

    val semesterOptions = listOf(
        "1", "2", "3", "4",
        "5", "6", "7", "8"
    )

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)

    ) {

        // TOP BAR
        Row(

            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically

        ) {

            Text(

                text = if (student == null)
                    "Add New Student"
                else
                    "Edit Student",

                fontSize = 26.sp,

                fontWeight = FontWeight.Bold
            )

            IconButton(
                onClick = onClose
            ) {

                Icon(
                    Icons.Default.Close,
                    contentDescription = null
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // FULL NAME
        Text(
            text = "Full Name",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(

            value = fullName,

            onValueChange = {
                fullName = it
            },

            modifier = Modifier.fillMaxWidth(),

            placeholder = {
                Text("Enter student name")
            },

            shape = RoundedCornerShape(20.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = FieldBackground,
                unfocusedContainerColor = FieldBackground
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        // STUDENT ID
        Text(
            text = "Student ID",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(

            value = studentId,

            onValueChange = {
                studentId = it
            },

            modifier = Modifier.fillMaxWidth(),

            placeholder = {
                Text("Enter student ID")
            },

            shape = RoundedCornerShape(20.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = FieldBackground,
                unfocusedContainerColor = FieldBackground
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        // EMAIL
        Text(
            text = "Email",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(

            value = email,

            onValueChange = {
                email = it
            },

            modifier = Modifier.fillMaxWidth(),

            placeholder = {
                Text("Enter email")
            },

            shape = RoundedCornerShape(20.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = FieldBackground,
                unfocusedContainerColor = FieldBackground
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        // COURSE
        Text(
            text = "Course / Program",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(

            value = course,

            onValueChange = {
                course = it
            },

            modifier = Modifier.fillMaxWidth(),

            placeholder = {
                Text("Enter course")
            },

            shape = RoundedCornerShape(20.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = FieldBackground,
                unfocusedContainerColor = FieldBackground
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        // SEMESTER
        Text(
            text = "Current Semester",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        ExposedDropdownMenuBox(
            expanded = semesterExpanded,
            onExpandedChange = {
                semesterExpanded = !semesterExpanded
            }
        ) {

            OutlinedTextField(

                value = semester,

                onValueChange = {},

                readOnly = true,

                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),

                placeholder = {
                    Text("Select Semester")
                },

                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = semesterExpanded
                    )
                },

                shape = RoundedCornerShape(20.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = FieldBackground,
                    unfocusedContainerColor = FieldBackground
                )
            )

            ExposedDropdownMenu(
                expanded = semesterExpanded,
                onDismissRequest = {
                    semesterExpanded = false
                }
            ) {

                semesterOptions.forEach { option ->

                    DropdownMenuItem(

                        text = {
                            Text("Semester $option")
                        },

                        onClick = {

                            semester = option

                            semesterExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // BUTTONS
        Row(

            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.SpaceEvenly

        ) {

            // CANCEL
            Button(

                onClick = onClose,

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.LightGray
                ),

                shape = RoundedCornerShape(30.dp)

            ) {

                Text(
                    "Cancel",
                    color = Color.Black
                )
            }

            // SAVE
            Button(

                onClick = {

                    if (

                        fullName.isNotEmpty() &&
                        studentId.isNotEmpty() &&
                        email.isNotEmpty() &&
                        course.isNotEmpty() &&
                        semester.isNotEmpty()

                    ) {

                        onSaveStudent(

                            Student(
                                studentId,
                                fullName,
                                email,
                                course,
                                semester,
                                ownerEmail
                            )
                        )

                        onClose()
                    }
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = HotPink
                ),

                shape = RoundedCornerShape(30.dp)

            ) {

                Text(

                    text = if (student == null)
                        "Add Student"
                    else
                        "Save Changes"
                )
            }
        }
    }
}