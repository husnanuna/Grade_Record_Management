package com.example.graderecordmanagement.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.border
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Delete
import androidx.compose.ui.unit.Dp
import androidx.compose.material3.*
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

import com.example.graderecordmanagement.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GradeDirectoryScreen(

    grades: MutableList<Grade>,

    students: MutableList<Student>,
    subjects: MutableList<Subject>,
    currentLecturerEmail: String,
    onDashboardClick: () -> Unit = {},
    onStudentsClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onGradesClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}

) {

    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )

    val scope = rememberCoroutineScope()

    var searchText by remember {
        mutableStateOf("")
    }

    var showAddScreen by remember {
        mutableStateOf(false)
    }

    var editingIndex by remember {
        mutableStateOf(-1)
    }

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    var deletingIndex by remember {
        mutableStateOf(-1)
    }

    val filteredGrades = grades.filter {

        it.ownerEmail == currentLecturerEmail && (

                it.studentName.contains(
                    searchText,
                    ignoreCase = true
                ) ||

                        it.studentID.contains(
                            searchText,
                            ignoreCase = true
                        ) ||

                        it.subjectName.contains(
                            searchText,
                            ignoreCase = true
                        ) ||

                        it.subjectCode.contains(
                            searchText,
                            ignoreCase = true
                        )
                )
    }

    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    if (showAddScreen) {

        AddGradeScreen(

            ownerEmail = currentLecturerEmail,

            grade = if (editingIndex >= 0)
                grades[editingIndex]
            else
                null,

            students = students,

            subjects = subjects.filter {
                it.ownerEmail == currentLecturerEmail
            }.toMutableList(),

            onClose = {

                showAddScreen = false
                editingIndex = -1
            },

            onSaveGrade = { grade ->

                if (editingIndex >= 0) {

                    grades[editingIndex] = grade

                } else {

                    grades.add(grade)
                }

                showAddScreen = false
                editingIndex = -1
            }
        )

        return
    }

    if (showDeleteDialog) {

        AlertDialog(

            onDismissRequest = {
                showDeleteDialog = false
            },

            title = {
                Text("Delete Grade")
            },

            text = {
                Text(
                    "Are you sure you want to delete this grade?"
                )
            },

            confirmButton = {

                Button(

                    onClick = {

                        if (deletingIndex >= 0) {

                            grades.removeAt(deletingIndex)
                        }

                        showDeleteDialog = false
                    }

                ) {

                    Text("Delete")
                }
            },

            dismissButton = {

                TextButton(

                    onClick = {

                        showDeleteDialog = false
                    }

                ) {

                    Text("Cancel")
                }
            }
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

        ) { paddingValues ->

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .background(BackgroundPink)
                    .padding(paddingValues)
                    .padding(16.dp)

            ) {

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement = Arrangement.SpaceBetween,

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    Column {

                        Text(
                            text = "Grades",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Enter and manage student grades",
                            color = HotPink,
                            fontSize = 13.sp
                        )
                    }

                    Button(
                     onClick = {

                        editingIndex = -1

                        showAddScreen = true
                    },

                        colors = ButtonDefaults.buttonColors(
                            containerColor = HotPink
                        ),

                        shape = RoundedCornerShape(18.dp),

                        contentPadding = PaddingValues(
                            horizontal = 8.dp,
                            vertical = 2.dp
                        )

                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                Icons.Default.Add,
                                contentDescription = null,
                                tint = Color.Black,
                                modifier = Modifier.size(16.dp)
                            )

                            Spacer(modifier = Modifier.width(2.dp))

                            Text(
                                text = "Add Grade",
                                color = Color.Black,
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(

                    value = searchText,

                    onValueChange = {
                        searchText = it
                    },

                    placeholder = {
                        Text("Search by student or subject...")
                    },

                    leadingIcon = {

                        Icon(
                            Icons.Default.Search,
                            contentDescription = null
                        )
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(30.dp),

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = White,
                        unfocusedContainerColor = White
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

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

                        // TABLE HEADER
                        Row(
                            modifier = Modifier
                                .background(
                                    color = HotPink,
                                    shape = RoundedCornerShape(15.dp)
                                )
                                .padding(vertical = 10.dp)
                        ) {

                            GradeHeaderCell("Student", 180.dp)
                            GradeHeaderCell("Subject", 180.dp)
                            GradeHeaderCell("Quiz 1", 80.dp)
                            GradeHeaderCell("Quiz 2", 80.dp)
                            GradeHeaderCell("Assignment", 100.dp)
                            GradeHeaderCell("Midterm", 100.dp)
                            GradeHeaderCell("Final Exam", 100.dp)
                            GradeHeaderCell("Grade", 80.dp)
                            GradeActionHeaderCell()
                        }

                        if (filteredGrades.isEmpty()) {

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFFFEAF1))
                                    .padding(20.dp),

                                horizontalArrangement = Arrangement.Center
                            ) {

                                Text(
                                    text = "No grades available",
                                    color = Color.Gray
                                )
                            }

                        } else {

                            filteredGrades.forEach { grade ->

                                Row(
                                    modifier = Modifier
                                        .background(Color(0xFFFFEAF1))
                                        .padding(vertical = 8.dp)
                                ) {

                                    GradeTableCell(
                                        "${grade.studentName} ${grade.studentID}",
                                        180.dp
                                    )

                                    GradeTableCell(
                                        "${grade.subjectCode} - ${grade.subjectName}",
                                        180.dp
                                    )

                                    GradeTableCell(
                                        grade.quiz1.toString(),
                                        80.dp
                                    )

                                    GradeTableCell(
                                        grade.quiz2.toString(),
                                        80.dp
                                    )

                                    GradeTableCell(
                                        grade.assignment.toString(),
                                        100.dp
                                    )

                                    GradeTableCell(
                                        grade.midterm.toString(),
                                        100.dp
                                    )

                                    GradeTableCell(
                                        grade.finalExam.toString(),
                                        100.dp
                                    )

                                    GradeTableCell(
                                        grade.grade,
                                        80.dp
                                    )

                                    Row(
                                        modifier = Modifier
                                            .width(80.dp)
                                            .border(
                                                1.dp,
                                                Color.LightGray
                                            ),

                                        horizontalArrangement =
                                            Arrangement.SpaceEvenly,

                                        verticalAlignment =
                                            Alignment.CenterVertically
                                    ) {

                                        IconButton(
                                            onClick = {

                                                editingIndex = grades.indexOf(grade)

                                                showAddScreen = true
                                            }
                                        ) {

                                            Icon(
                                                Icons.Default.Edit,
                                                contentDescription = null,
                                                tint = HotPink,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }

                                        IconButton(
                                            onClick = {

                                                deletingIndex =
                                                    grades.indexOf(grade)

                                                showDeleteDialog = true
                                            }
                                        ) {

                                            Icon(
                                                Icons.Default.Delete,
                                                contentDescription = null,
                                                tint = Color.Red,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun GradeHeaderCell(
    text: String,
    width: Dp = 100.dp
) {
    Text(
        text = text,
        modifier = Modifier
            .width(width)
            .padding(6.dp),
        color = White,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        textAlign = TextAlign.Center
    )
}

@Composable
fun GradeActionHeaderCell() {

    Text(
        text = "Actions",
        modifier = Modifier
            .width(80.dp)
            .padding(6.dp),
        color = White,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        textAlign = TextAlign.Center
    )
}
@Composable
fun GradeTableCell(
    text: String,
    width: Dp = 100.dp
) {

    Text(

        text = text,

        modifier = Modifier
            .width(width)
            .padding(6.dp),

        fontSize = 10.sp,

        textAlign = TextAlign.Center,

        maxLines = 2
    )
}