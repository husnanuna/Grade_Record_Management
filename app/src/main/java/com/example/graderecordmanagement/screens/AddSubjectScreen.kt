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
fun AddSubjectScreen(
    subject: Subject? = null,
    ownerEmail: String,
    onClose: () -> Unit,
    onSaveSubject: (Subject) -> Unit
) {

    var code by remember {
        mutableStateOf(subject?.code ?: "")
    }

    var name by remember {
        mutableStateOf(subject?.name ?: "")
    }

    var creditHour by remember {
        mutableStateOf(subject?.creditHour ?: "")
    }

    var lecturer by remember {
        mutableStateOf(subject?.lecturer ?: "")
    }

    var semester by remember {
        mutableStateOf(subject?.semester ?: "")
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
                text = if (subject == null)
                    "Add New Subject"
                else
                    "Edit Subject",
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

        // SUBJECT CODE
        Text(
            text = "Subject Code",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = code,
            onValueChange = {
                code = it
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Enter subject code")
            },
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = FieldBackground,
                unfocusedContainerColor = FieldBackground
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        // SUBJECT NAME
        Text(
            text = "Subject Name",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Enter subject name")
            },
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = FieldBackground,
                unfocusedContainerColor = FieldBackground
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        // CREDIT HOURS
        Text(
            text = "Credit Hours",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = creditHour,
            onValueChange = {
                creditHour = it
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Enter credit hours")
            },
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = FieldBackground,
                unfocusedContainerColor = FieldBackground
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        // LECTURER
        Text(
            text = "Lecturer",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = lecturer,
            onValueChange = {
                lecturer = it
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Enter lecturer name")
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
            text = "Semester",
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

                value = if (semester.isEmpty())
                    ""
                else
                    "Semester $semester",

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

            Button(
                onClick = {

                    if (
                        code.isNotEmpty() &&
                        name.isNotEmpty() &&
                        creditHour.isNotEmpty() &&
                        semester.isNotEmpty()
                    ) {

                        onSaveSubject(
                            Subject(
                                code,
                                name,
                                creditHour,
                                lecturer,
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
                    text = if (subject == null)
                        "Add Subject"
                    else
                        "Save Changes"
                )
            }
        }
    }
}