
package com.example.graderecordmanagement.screens

import com.example.graderecordmanagement.GradeCalculator
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.filled.Menu
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import kotlinx.coroutines.launch
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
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
fun ReportScreen(

    grades: List<Grade>,
    subjects: List<Subject>,

    onDashboardClick: () -> Unit = {},
    onStudentsClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onGradesClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}

) {
    var showExportDialog by remember {
        mutableStateOf(false)
    }

    val drawerState = rememberDrawerState(
        DrawerValue.Closed
    )

    val scope = rememberCoroutineScope()

    var searchStudentID by remember {
        mutableStateOf("")
    }

    var selectedSemester by remember {
        mutableStateOf("")
    }

    var semesterExpanded by remember {
        mutableStateOf(false)
    }

    val filteredStudents = grades.filter {

        it.studentID.contains(
            searchStudentID,
            ignoreCase = true
        ) &&
                (
                        selectedSemester.isBlank() ||
                                it.semester == selectedSemester
                        )

    }.distinctBy {
        it.studentID
    }

    val gradeDistribution = grades
        .filter {
            selectedSemester.isBlank() ||
                    it.semester == selectedSemester
        }
        .groupingBy { it.grade }
        .eachCount()

    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    if (showExportDialog) {

        AlertDialog(

            onDismissRequest = {
                showExportDialog = false
            },

            title = {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {

                    IconButton(
                        onClick = {
                            showExportDialog = false
                        }
                    ) {

                        Icon(
                            Icons.Default.Close,
                            contentDescription = null
                        )
                    }
                }
            },

            text = {

                Text(
                    "Do you want to download\n\"${searchStudentID}_Report.csv\"?"
                )
            },

            confirmButton = {

                TextButton(

                    onClick = {

                        showExportDialog = false

                        // CSV export code later
                    }

                ) {

                    Text(
                        text = "Download",
                        color = Color(0xFF42A5F5)
                    )
                }
            },

            dismissButton = {}
        )
    }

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

    ModalNavigationDrawer(

        drawerState = drawerState,

        drawerContent = {

            SideDrawerContent(

                onDashboardClick = {
                    onDashboardClick()
                },

                onStudentsClick = {
                    onStudentsClick()
                },

                onSubjectsClick = {
                    onSubjectsClick()
                },

                onGradesClick = {
                    onGradesClick()
                },

                onReportsClick = {
                    onReportsClick()
                },

                onLogoutClick = {
                    showLogoutDialog = true
                }
            )
        }

    ) {

        Scaffold(

            topBar = {

                TopAppBar(

                    title = {

                        Text(
                            text = "GRADE RECORD MANAGEMENT",
                            color = BackgroundPink,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        )
                    },

                    navigationIcon = {

                        IconButton(
                            onClick = {

                                scope.launch {
                                    drawerState.open()
                                }
                            }
                        ) {

                            Icon(
                                Icons.Default.Menu,
                                contentDescription = null,
                                tint = White
                            )
                        }
                    },

                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = HotPink
                    )
                )
            }

        ) { padding ->

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .background(BackgroundPink)
                    .padding(padding)
                    .padding(16.dp)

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
                            text = "Report",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Generate report for grades",
                            color = HotPink,
                            fontSize = 12.sp
                        )
                    }

                    Button(

                        onClick = {
                            if (
                                searchStudentID.isNotBlank() &&
                                selectedSemester.isNotBlank()
                            ) {
                                showExportDialog = true
                            }
                        },

                        colors = ButtonDefaults.buttonColors(
                            containerColor = HotPink
                        )

                    ) {

                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = Color.Black
                        )

                        Spacer(
                            modifier = Modifier.width(2.dp)
                        )

                        Text(
                            text = "Export CSV",
                            color = Color.Black,
                            fontSize = 13.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    OutlinedTextField(

                        value = searchStudentID,

                        onValueChange = {
                            searchStudentID = it
                        },

                        modifier = Modifier.weight(1f),

                        placeholder = {
                            Text("Student ID")
                        },

                        leadingIcon = {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = null
                            )
                        },

                        shape = RoundedCornerShape(20.dp)
                    )

                    ExposedDropdownMenuBox(

                        expanded = semesterExpanded,

                        onExpandedChange = {
                            semesterExpanded = !semesterExpanded
                        }

                    ) {

                        OutlinedTextField(

                            value =
                                if (selectedSemester.isEmpty())
                                    "Semester"
                                else
                                    "Semester $selectedSemester",

                            onValueChange = {},

                            readOnly = true,

                            modifier = Modifier
                                .width(160.dp)
                                .height(56.dp)
                                .menuAnchor(),

                            singleLine = true,

                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(
                                    expanded = semesterExpanded
                                )
                            },

                            shape = RoundedCornerShape(20.dp)
                        )

                        ExposedDropdownMenu(

                            expanded = semesterExpanded,

                            onDismissRequest = {
                                semesterExpanded = false
                            }

                        ) {

                            listOf(
                                "1", "2", "3", "4",
                                "5", "6", "7", "8"
                            ).forEach { semester ->

                                DropdownMenuItem(

                                    text = {
                                        Text("Semester $semester")
                                    },

                                    onClick = {

                                        selectedSemester = semester

                                        semesterExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // REPORT TABLE
                Row(
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .background(
                            Color(0xFFFFD9E5),
                            RoundedCornerShape(25.dp)
                        )
                        .padding(10.dp)
                ) {

                    Column {

                        Row(
                            modifier = Modifier
                                .background(
                                    HotPink,
                                    RoundedCornerShape(15.dp)
                                )
                                .padding(vertical = 10.dp)
                        ) {

                            ReportHeader("Student", 180.dp)
                            ReportHeader("GPA", 80.dp)
                            ReportHeader("CGPA", 80.dp)
                            ReportHeader("Credits", 100.dp)
                            ReportHeader("Status", 120.dp)
                        }

                        filteredStudents.forEach { student ->

                            val studentSemesterGrades = grades.filter {
                                it.studentID == student.studentID &&
                                        (
                                                selectedSemester.isBlank() ||
                                                        it.semester == selectedSemester
                                                )
                            }

                            val studentAllGrades = grades.filter {
                                it.studentID == student.studentID
                            }

                            val gpa = GradeCalculator.calculateGPA(
                                studentSemesterGrades,
                                subjects
                            )

                            val cgpa = GradeCalculator.calculateGPA(
                                studentAllGrades,
                                subjects
                            )

                            val credits = GradeCalculator.calculateTotalCredits(
                                studentSemesterGrades,
                                subjects
                            )

                            Row(
                                modifier = Modifier
                                    .background(Color(0xFFFFEAF1))
                                    .padding(vertical = 8.dp)
                            ) {

                                ReportCell(
                                    student.studentName,
                                    180.dp
                                )

                                ReportCell(
                                    String.format("%.2f", gpa),
                                    80.dp
                                )

                                ReportCell(
                                    String.format("%.2f", cgpa),
                                    80.dp
                                )

                                ReportCell(
                                    String.format("%.1f", credits),
                                    100.dp
                                )

                                ReportCell(
                                    "N/A",
                                    120.dp
                                )
                            }
                        }
                    }
                } // END REPORT TABLE ROW

                // GRADE DISTRIBUTION SUMMARY
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Color(0xFFFFD9E5),
                            RoundedCornerShape(20.dp)
                        )
                        .padding(16.dp)
                ) {

                    Text(
                        text = "Grade Distribution",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 10.dp)
                    )

                    val gradeOrder = listOf(
                        "A", "A-", "B+", "B",
                        "B-", "C+", "C", "D"
                    )

                    gradeOrder.forEach { grade ->

                        val count = gradeDistribution[grade] ?: 0

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Text(text = grade)

                            Text(text = count.toString())
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ReportHeader(
    text: String,
    width: Dp
) {

    Text(
        text = text,

        modifier = Modifier
            .width(width)
            .padding(6.dp),

        color = White,

        fontWeight = FontWeight.Bold,

        fontSize = 11.sp,

        textAlign = androidx.compose.ui.text.style.TextAlign.Center
    )
}

@Composable
fun ReportCell(
    text: String,
    width: Dp
) {

    Text(
        text = text,

        modifier = Modifier
            .width(width)
            .padding(6.dp),

        fontSize = 10.sp,

        textAlign = androidx.compose.ui.text.style.TextAlign.Center,

        maxLines = 2
    )
}
