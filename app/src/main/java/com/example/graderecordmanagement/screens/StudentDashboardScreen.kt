package com.example.graderecordmanagement.screens

import com.example.graderecordmanagement.GradeCalculator
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.graderecordmanagement.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentDashboardScreen(

    studentName: String,

    studentEmail: String,

    studentID: String,

    course: String,

    semester: String,

    grades: List<Grade>,

    subjects: List<Subject>,


    onLogoutClick: () -> Unit
) {


    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    var showExportDialog by remember {
        mutableStateOf(false)
    }

    var selectedSemester by remember {
        mutableStateOf(semester)
    }

    var semesterExpanded by remember {
        mutableStateOf(false)
    }

// Calculate academic session

    val intakeYear = ("20" + studentID.substring(2, 4)).toInt()

    val sem = selectedSemester.toIntOrNull() ?: 1

    val yearOffset = (sem - 1) / 2

    val startYear = intakeYear + yearOffset

    val endYear = startYear + 1

    val sessionNumber =
        if (sem % 2 == 1) "1"
        else "2"

    val academicSession =
        "$sessionNumber-$startYear/$endYear"

// Filter grades by semester

    val filteredGrades = grades.filter {

        it.semester == selectedSemester
    }

    // GPA for selected semester
    val gpa = GradeCalculator.calculateGPA(
        filteredGrades,
        subjects
    )

// CGPA across all semesters
    val cgpa = GradeCalculator.calculateGPA(
        grades,
        subjects
    )


    if (showLogoutDialog) {

        AlertDialog(

            onDismissRequest = {
                showLogoutDialog = false
            },

            title = {
                Text("Logout")
            },

            text = {
                Text("Are you sure you want to logout?")
            },

            confirmButton = {

                Button(

                    onClick = {

                        showLogoutDialog = false

                        onLogoutClick()
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFF8C8D8)
                    )

                ) {

                    Text("YES")
                }
            },

            dismissButton = {

                Button(

                    onClick = {
                        showLogoutDialog = false
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = HotPink
                    )

                ) {

                    Text("NO")
                }
            }
        )
    }

    if (showExportDialog) {

        AlertDialog(

            onDismissRequest = {
                showExportDialog = false
            },

            title = {
                Text("Export CSV")
            },

            text = {
                Text(
                    "Do you want to download you report?"
                )
            },

            confirmButton = {

                Button(

                    onClick = {

                        showExportDialog = false

                        // CSV export later

                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFF8C8D8)
                    )

                ) {

                    Text("YES")
                }
            },

            dismissButton = {

                Button(

                    onClick = {
                        showExportDialog = false
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = HotPink
                    )

                ) {

                    Text("NO")
                }
            }
        )
    }

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {

                    Text(
                        text = "GRADE RECORD MANAGEMENT",
                        color = BackgroundPink,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif
                    )
                },

                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = HotPink
                )
            )
        }

    ) { paddingValues ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundPink)
                .padding(paddingValues)
                .padding(20.dp)

        ) {

            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween,

                verticalAlignment =
                    Alignment.CenterVertically

            ) {

                Column {

                    Text(
                        text = "Welcome, $studentName!",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryPink
                    )

                    Text(
                        text = studentID,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = HotPink
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Dashboard",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                ExposedDropdownMenuBox(
                    expanded = semesterExpanded,
                    onExpandedChange = {
                        semesterExpanded = !semesterExpanded
                    },
                    modifier = Modifier.weight(1f)
                ) {

                    OutlinedTextField(
                        value = academicSession,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        label = { Text("Session") }
                    )

                    ExposedDropdownMenu(
                        expanded = semesterExpanded,
                        onDismissRequest = {
                            semesterExpanded = false
                        }
                    ) {

                        (1..8).forEach { semNo ->

                            val offset = (semNo - 1) / 2
                            val start = intakeYear + offset
                            val end = start + 1

                            val session =
                                "${if (semNo % 2 == 1) 1 else 2}-$start/$end"

                            DropdownMenuItem(
                                text = { Text(session) },
                                onClick = {
                                    selectedSemester = semNo.toString()
                                    semesterExpanded = false
                                }
                            )
                        }
                    }
                }

                DashboardMiniCard(
                    title = "GPA:",
                    value = String.format("%.2f", gpa),
                    modifier = Modifier.weight(1f)
                )

                DashboardMiniCard(
                    title = "CGPA:",
                    value = String.format("%.2f", cgpa),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp),

                border = BorderStroke(
                    1.dp,
                    Color.Black),

                    shape = RoundedCornerShape(8.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFF7C9D7)
                    )

                ) {

                    Column {

                        Row(

                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFF3C0D0))
                                .padding(8.dp)

                        ) {

                            StudentTableHeader(
                                "Subject Code",
                                Modifier.weight(1f)
                            )

                            StudentTableHeader(
                                "Subject Name",
                                Modifier.weight(1.5f)
                            )

                            StudentTableHeader(
                                "Grade Point",
                                Modifier.weight(1f)
                            )

                            StudentTableHeader(
                                "Credits",
                                Modifier.weight(0.7f)
                            )
                        }

                        filteredGrades.forEach { grade ->

                            Row(

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp)

                            ) {

                                StudentTableCell(
                                    grade.subjectCode,
                                    Modifier.weight(1f)
                                )

                                StudentTableCell(
                                    grade.subjectName,
                                    Modifier.weight(1.5f)
                                )

                                StudentTableCell(
                                    grade.grade,
                                    Modifier.weight(1f)
                                )

                                StudentTableCell(
                                    subjects.firstOrNull {
                                        it.code == grade.subjectCode &&
                                                it.semester == grade.semester &&
                                                it.ownerEmail == grade.ownerEmail
                                    }?.creditHour ?: "0",
                                    Modifier.weight(0.7f)
                                )
                            }

                            HorizontalDivider(
                                thickness = 0.5.dp
                            )
                        }
                    }
                }

            Spacer(modifier = Modifier.height(50.dp))

            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.Center

            ) {

                Button(

                    onClick = {
                        showLogoutDialog = true
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = HotPink
                    )

                ) {

                    Text(
                        text = "Logout",
                        color = Color.Black
                    )
                }

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

                Button(

                    onClick = {
                        showExportDialog = true
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = HotPink
                    )

                ) {

                    Text(
                        text = "Export CSV",
                        color = Color.Black
                    )
                }
            }

            }
        }
    }
@Composable
fun DashboardMiniCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {

    Card(

        modifier = modifier.height(65.dp),

        shape = RoundedCornerShape(14.dp),

        border = BorderStroke(
            1.dp,
            Color.Black
        ),

        colors = CardDefaults.cardColors(
            containerColor = FlamingoPink
        )

    ){

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),

            verticalArrangement =
                Arrangement.SpaceEvenly,

            horizontalAlignment =
                Alignment.CenterHorizontally

        ) {

            Text(
                text = title,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}



@Composable
fun StudentInfoCard(

    studentID: String,

    course: String,

    semester: String

) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = FlamingoPink
        )

    ) {

        Column(

            modifier = Modifier.padding(16.dp)

        ) {

            Text(
                text = "Student ID: $studentID"
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = "Course: $course"
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = "Semester: $semester"
            )
        }
    }
}

@Composable
fun StudentTableHeader(

    text: String,

    modifier: Modifier

) {

    Text(

        text = text,

        modifier = modifier,

        fontWeight = FontWeight.Bold,

        fontSize = 11.sp
    )
}

@Composable
fun StudentTableCell(

    text: String,

    modifier: Modifier

) {

    Text(

        text = text,

        modifier = modifier,

        fontSize = 11.sp
    )
}