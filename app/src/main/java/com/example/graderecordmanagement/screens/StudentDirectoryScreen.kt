package com.example.graderecordmanagement.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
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

data class Student(

    val id: String,
    val name: String,
    val email: String,
    val course: String,
    val semester: String,
    val ownerEmail: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentDirectoryScreen(

    students: MutableList<Student>,

    currentLecturerEmail: String,

    onDashboardClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onGradesClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {

    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )

    val scope = rememberCoroutineScope()

    var showDialog by remember {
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

    // SEARCH TEXT
    var searchText by remember {
        mutableStateOf("")
    }

    // FILTERED STUDENTS
    val filteredStudents = students.filter {

        it.ownerEmail == currentLecturerEmail && (

                it.name.contains(searchText, ignoreCase = true) ||
                        it.id.contains(searchText, ignoreCase = true) ||
                        it.course.contains(searchText, ignoreCase = true)
                )
    }

    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    if (showDialog) {

        AddStudentScreen(

            ownerEmail = currentLecturerEmail,

            student = if (editingIndex >= 0)
                students[editingIndex]
            else
                null,

            onClose = {

                showDialog = false
                editingIndex = -1
            },

            onSaveStudent = { student ->

                if (editingIndex >= 0) {

                    students[editingIndex] = student

                } else {

                    students.add(student)
                }

                showDialog = false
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

                Text("Delete Student")
            },

            text = {

                Text(
                    "Are you sure you want to delete this student?"
                )
            },

            confirmButton = {

                Button(

                    onClick = {

                        if (deletingIndex >= 0) {

                            students.removeAt(deletingIndex)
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

                // TITLE
                Row(

                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement = Arrangement.SpaceBetween,

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    Column {

                        Text(
                            text = "Students",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Manage student records and information",
                            color = HotPink,
                            fontSize = 13.sp
                        )
                    }

                    // ADD BUTTON
                    Button(
                        onClick = {
                            editingIndex = -1
                            showDialog = true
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
                                contentDescription = "Add Student",
                                modifier = Modifier.size(16.dp),
                                tint = Color.Black
                            )

                            Spacer(modifier = Modifier.width(2.dp))

                            Text(
                                text = "Add Student",
                                color = Color.Black,
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // SEARCH BAR
                OutlinedTextField(

                    value = searchText,

                    onValueChange = {

                        searchText = it
                    },

                    placeholder = {
                        Text("Search by name, ID, or course...")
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

                // TABLE
                Row(

                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .background(
                            Color(0xFFFFD9E5),
                            RoundedCornerShape(20.dp)
                        )
                        .padding(10.dp)

                ) {

                    Column {

                        // HEADER
                        Row(

                            modifier = Modifier
                                .background(
                                    color = HotPink,
                                    shape = RoundedCornerShape(15.dp)
                                )
                                .padding(vertical = 10.dp)

                        ) {

                            HeaderCell("Student ID")
                            HeaderCell("Full Name")
                            HeaderCell("Email")
                            HeaderCell("Course")
                            HeaderCell("Sem")
                            ActionHeaderCell()
                        }

                        // ROWS
                        filteredStudents.forEach { student ->

                            Row(

                                modifier = Modifier
                                    .background(Color(0xFFFFEAF1))
                                    .padding(vertical = 8.dp)

                            ) {

                                TableCell(student.id)
                                TableCell(student.name)
                                TableCell(student.email)
                                TableCell(student.course)
                                TableCell(student.semester)

                                // ACTIONS
                                Row(

                                    modifier = Modifier.width(80.dp),

                                    horizontalArrangement = Arrangement.SpaceEvenly,

                                    verticalAlignment = Alignment.CenterVertically

                                ) {

                                    // EDIT
                                    IconButton(

                                        onClick = {

                                            editingIndex = students.indexOf(student)
                                            showDialog = true
                                        }

                                    ) {

                                        Icon(
                                            Icons.Default.Edit,
                                            contentDescription = "Edit",
                                            tint = HotPink,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }

                                    // DELETE
                                    IconButton(

                                        onClick = {

                                            deletingIndex = students.indexOf(student)
                                            showDeleteDialog = true
                                        }

                                    ) {

                                        Icon(
                                            Icons.Default.Delete,
                                            contentDescription = "Delete",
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

// HEADER CELL
@Composable
fun HeaderCell(text: String) {

    Text(

        text = text,

        modifier = Modifier
            .width(70.dp)
            .padding(6.dp),

        color = White,

        fontWeight = FontWeight.Bold,

        fontSize = 11.sp,

        textAlign = TextAlign.Center
    )
}

// ACTION HEADER
@Composable
fun ActionHeaderCell() {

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

// NORMAL CELL
@Composable
fun TableCell(text: String) {

    Text(

        text = text,

        modifier = Modifier
            .width(70.dp)
            .padding(6.dp),

        fontSize = 10.sp,

        textAlign = TextAlign.Center,

        maxLines = 2
    )
}