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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import com.example.graderecordmanagement.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDirectoryScreen(
    subjects: MutableList<Subject>,
    currentLecturerEmail: String,
    onDashboardClick: () -> Unit = {},
    onStudentsClick: () -> Unit = {},
    onGradesClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}

) {

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    var searchText by remember { mutableStateOf("") }

    var showAddScreen by remember { mutableStateOf(false) }

    var editingIndex by remember { mutableStateOf(-1) }

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    var deletingIndex by remember {
        mutableStateOf(-1)
    }

    val filteredSubjects = subjects.filter {

        it.ownerEmail == currentLecturerEmail &&
                (
                        it.code.contains(searchText, true) ||
                                it.name.contains(searchText, true) ||
                                it.lecturer.contains(searchText, true)
                        )
    }

    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    if (showAddScreen) {

        AddSubjectScreen(
            subject = if (editingIndex >= 0)
                subjects[editingIndex]
            else
                null,

            ownerEmail = currentLecturerEmail,

            onClose = {
                showAddScreen = false
                editingIndex = -1
            },

            onSaveSubject = { subject ->

                if (editingIndex >= 0) {
                    subjects[editingIndex] = subject
                } else {
                    if (
                        subjects.none {
                            it.code.equals(subject.code, ignoreCase = true)
                        }
                    ) {
                        subjects.add(subject)
                    }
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
                Text("Delete Subject")
            },

            text = {
                Text(
                    "Are you sure you want to delete this subject?"
                )
            },

            confirmButton = {

                Button(

                    onClick = {

                        if (deletingIndex >= 0) {
                            subjects.removeAt(deletingIndex)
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
                onDashboardClick = onDashboardClick,

                onStudentsClick = {
                    onStudentsClick()
                },

                onSubjectsClick = {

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
                                null,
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
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Column {

                        Text(
                            "Subjects",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "Manage course and subject catalog",
                            color = HotPink,
                            fontSize = 12.sp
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
                        ),

                        modifier = Modifier.height(36.dp)
                    ) {

                        Icon(
                            Icons.Default.Add,
                            contentDescription = "Add Subject",
                            modifier = Modifier.size(16.dp),
                            tint = Color.Black
                        )

                        Spacer(modifier = Modifier.width(2.dp))

                        Text(
                            text = "Add Subject",
                            color = Color.Black,
                            fontSize = 13.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {

                    SmallDashboardCard(
                        title = "Total Subjects",
                        value = filteredSubjects.size.toString()
                    )

                    SmallDashboardCard(
                        title = "Total Credit Hours",
                        value = filteredSubjects.sumOf {
                            it.creditHour.toIntOrNull() ?: 0
                        }.toString()
                    )

                    SmallDashboardCard(
                        title = "Active Semesters",
                        value = filteredSubjects
                            .map { it.semester }
                            .distinct()
                            .size
                            .toString()
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = searchText,
                    onValueChange = {
                        searchText = it
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(28.dp),

                    placeholder = {
                        Text("Search subject...")
                    },

                    leadingIcon = {
                        Icon(Icons.Default.Search, null)
                    }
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
                ){

                    Column {

                        Row(
                            modifier = Modifier
                                .background(
                                    color = HotPink,
                                    shape = RoundedCornerShape(15.dp)
                                )
                                .padding(vertical = 10.dp)
                        ) {

                            HeaderCell("Code")
                            HeaderCell("Subject")
                            HeaderCell("Credit")
                            HeaderCell("Lecturer")
                            HeaderCell("Sem")
                            ActionHeaderCell()
                        }

                        filteredSubjects.forEach { subject ->

                            Row(
                                modifier = Modifier
                                    .background(Color(0xFFFFEAF1))
                                    .padding(vertical = 8.dp)
                            ){

                                TableCell(subject.code)
                                TableCell(subject.name)
                                TableCell(subject.creditHour)
                                TableCell(subject.lecturer)
                                TableCell(subject.semester)

                                Row(
                                    modifier = Modifier.width(80.dp)
                                ) {

                                    IconButton(
                                        onClick = {

                                            editingIndex =
                                                subjects.indexOf(subject)

                                            showAddScreen = true
                                        }
                                    ) {

                                        Icon(
                                            Icons.Default.Edit,
                                            null,
                                            tint = HotPink
                                        )
                                    }

                                    IconButton(
                                        onClick = {

                                            deletingIndex =
                                                subjects.indexOf(subject)

                                            showDeleteDialog = true
                                        }
                                    ) {

                                        Icon(
                                            Icons.Default.Delete,
                                            null,
                                            tint = Color.Red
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

@Composable
fun SmallDashboardCard(
    title: String,
    value: String
) {

    Card(
        modifier = Modifier
            .width(95.dp)
            .height(90.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = FlamingoPink
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = title,
                fontSize = 14.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = value,
                fontSize = 20.sp,
                color = PrimaryPink,
                fontWeight = FontWeight.Bold
            )
        }
    }
}