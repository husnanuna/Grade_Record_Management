package com.example.graderecordmanagement.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material.icons.filled.Close
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.graderecordmanagement.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddGradeScreen(

    ownerEmail: String,

    grade: Grade? = null,

    students: List<Student>,

    subjects: List<Subject>,

    onClose: () -> Unit,

    onSaveGrade: (Grade) -> Unit

) {
    var selectedStudent by remember {

    mutableStateOf(
        grade?.studentName ?: ""
    )
   }

    var selectedStudentID by remember {
        mutableStateOf(
            grade?.studentID ?: ""
        )
    }

    var selectedSubject by remember {
        mutableStateOf(
            grade?.subjectName ?: ""
        )
    }

    var selectedSubjectCode by remember {
        mutableStateOf(
            grade?.subjectCode ?: ""
        )
    }

    var selectedSubjectSemester by remember {
        mutableStateOf(
            grade?.semester ?: ""
        )
    }

    var quiz1 by remember {
        mutableStateOf(
            grade?.quiz1?.toString() ?: ""
        )
    }

    var quiz2 by remember {
        mutableStateOf(
            grade?.quiz2?.toString() ?: ""
        )
    }

    var assignment by remember {
        mutableStateOf(
            grade?.assignment?.toString() ?: ""
        )
    }

    var midterm by remember {
        mutableStateOf(
            grade?.midterm?.toString() ?: ""
        )
    }

    var finalExam by remember {
        mutableStateOf(
            grade?.finalExam?.toString() ?: ""
        )
    }

    var gradeResult by remember {
        mutableStateOf(
            grade?.grade ?: ""
        )
    }

    var studentExpanded by remember {
        mutableStateOf(false)
    }

    var subjectExpanded by remember {
        mutableStateOf(false)
    }

    var studentSearch by remember {
        mutableStateOf("")
    }

    val totalMarks =
        (quiz1.toIntOrNull() ?: 0) +
                (quiz2.toIntOrNull() ?: 0) +
                (assignment.toIntOrNull() ?: 0) +
                (midterm.toIntOrNull() ?: 0) +
                (finalExam.toIntOrNull() ?: 0)

    val autoGrade = when {
        totalMarks >= 80 -> "A"
        totalMarks >= 75 -> "A-"
        totalMarks >= 70 -> "B+"
        totalMarks >= 65 -> "B"
        totalMarks >= 60 -> "B-"
        totalMarks >= 55 -> "C+"
        totalMarks >= 50 -> "C"
        else -> "F"
    }

    val pointer = when (autoGrade) {
        "A" -> "4.0"
        "A-" -> "3.67"
        "B+" -> "3.33"
        "B" -> "3.00"
        "B-" -> "2.67"
        "C+" -> "2.33"
        "C" -> "2.00"
        else -> "0.00"
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // TOP BAR
        Row(

            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically

        ) {

            Text(

                text = if (grade == null)
                    "Add New Grade"
                else
                    "Edit Grade",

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

        Text(
            text = "Student",
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(

            value = studentSearch,

            onValueChange = {
                studentSearch = it
            },

            modifier = Modifier.fillMaxWidth(),

            placeholder = {
                Text("Search student name or ID")
            },

            shape = RoundedCornerShape(20.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = FieldBackground,
                unfocusedContainerColor = FieldBackground
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        val filteredStudents = students.filter {

            it.name.contains(
                studentSearch,
                ignoreCase = true
            ) ||

                    it.id.contains(
                        studentSearch,
                        ignoreCase = true
                    )
        }

        ExposedDropdownMenuBox(
            expanded = studentExpanded,
            onExpandedChange = {
                studentExpanded = !studentExpanded
            }
        ) {

            OutlinedTextField(

                value = selectedStudent,

                onValueChange = {},

                readOnly = true,

                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),

                placeholder = {
                    Text("Select Student")
                },

                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = studentExpanded
                    )
                },

                shape = RoundedCornerShape(20.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = FieldBackground,
                    unfocusedContainerColor = FieldBackground
                )
            )

            ExposedDropdownMenu(
                expanded = studentExpanded,
                onDismissRequest = {
                    studentExpanded = false
                }
            ) {

                filteredStudents.forEach { student ->

                    DropdownMenuItem(

                        text = {
                            Text(student.name)
                        },

                        onClick = {

                            selectedStudent = student.name
                            selectedStudentID = student.id

                            studentExpanded = false
                        }
                    )

                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Subject",
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(6.dp))

        ExposedDropdownMenuBox(
            expanded = subjectExpanded,
            onExpandedChange = {
                subjectExpanded = !subjectExpanded
            }
        ) {

            OutlinedTextField(

                value = if (
                    selectedSubject.isEmpty()
                ) ""
                else "$selectedSubjectCode - $selectedSubject",

                onValueChange = {},

                readOnly = true,

                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),

                placeholder = {
                    Text("Select Subject")
                },

                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = subjectExpanded
                    )
                },

                shape = RoundedCornerShape(20.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = FieldBackground,
                    unfocusedContainerColor = FieldBackground
                )
            )

            ExposedDropdownMenu(
                expanded = subjectExpanded,
                onDismissRequest = {
                    subjectExpanded = false
                }
            ) {

                subjects.forEach { subject ->

                    DropdownMenuItem(

                        text = {
                            Text(
                                "${subject.code} - ${subject.name}"
                            )
                        },

                        onClick = {

                            selectedSubject = subject.name
                            selectedSubjectCode = subject.code

                            selectedSubjectSemester = subject.semester

                            subjectExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Quiz 1 (Max 5)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = quiz1,
                    onValueChange = { quiz1 = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("0-5")
                    },
                    shape = RoundedCornerShape(20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = FieldBackground,
                        unfocusedContainerColor = FieldBackground
                    )
                )
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Quiz 2 (Max 5)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = quiz2,
                    onValueChange = { quiz2 = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("0-5")
                    },
                    shape = RoundedCornerShape(20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = FieldBackground,
                        unfocusedContainerColor = FieldBackground
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Midterm (Max 30)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = midterm,
                    onValueChange = { midterm = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("0-30") },
                    shape = RoundedCornerShape(20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = FieldBackground,
                        unfocusedContainerColor = FieldBackground
                    )
                )
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Assignment (Max 20)",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = assignment,
                    onValueChange = { assignment = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("0-20") },
                    shape = RoundedCornerShape(20.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = FieldBackground,
                        unfocusedContainerColor = FieldBackground
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Final Exam (Max 40)",
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = finalExam,
            onValueChange = { finalExam = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("0-40") },
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = FieldBackground,
                unfocusedContainerColor = FieldBackground
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE8B7B7)
            ),
            shape = RoundedCornerShape(8.dp)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Total Marks", fontSize = 10.sp)
                    Text(
                        "$totalMarks",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Letter Grade", fontSize = 10.sp)
                    Text(
                        autoGrade,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Pointer", fontSize = 10.sp)
                    Text(
                        pointer,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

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
                    text = "Cancel",
                    color = Color.Black
                )
            }

            Button(
                onClick = {

                    onSaveGrade(

                        Grade(

                            studentName = selectedStudent,
                            studentID = selectedStudentID,
                            subjectName = selectedSubject,
                            subjectCode = selectedSubjectCode,

                            semester = selectedSubjectSemester,

                            quiz1 = quiz1.toIntOrNull() ?: 0,
                            quiz2 = quiz2.toIntOrNull() ?: 0,
                            assignment = assignment.toIntOrNull() ?: 0,
                            midterm = midterm.toIntOrNull() ?: 0,
                            finalExam = finalExam.toIntOrNull() ?: 0,
                            grade = autoGrade,
                            ownerEmail = ownerEmail
                        )
                    )

                    onClose()
                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = FlamingoPink
                ),

                shape = RoundedCornerShape(30.dp)

            ) {

                Text(
                    text = if (grade == null)
                        "Add Grade"
                    else
                        "Update Grade"
                )
            }
        }
    }
}

