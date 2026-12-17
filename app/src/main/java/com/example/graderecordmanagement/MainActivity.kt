package com.example.graderecordmanagement

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Assessment
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier


import com.example.graderecordmanagement.screens.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class BottomNavItem(
    val title: String,
    val screen: String
)

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)


        setContent {


            MaterialTheme {


                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {


                    var currentScreen by remember {
                        mutableStateOf("login")
                    }

                    val bottomNavItems = listOf(
                        BottomNavItem("Dashboard", "dashboard"),
                        BottomNavItem("Students", "students"),
                        BottomNavItem("Subjects", "subjects"),
                        BottomNavItem("Grades", "grades"),
                        BottomNavItem("Reports", "reports")
                    )


                    // CURRENT USER
                    var currentUserEmail by remember {
                        mutableStateOf("")
                    }


                    var currentUserName by remember {
                        mutableStateOf("")
                    }


                    var currentUserRole by remember {
                        mutableStateOf("")
                    }


                    val repository = remember {
                        GradeDataRepository(applicationContext)
                    }


                    // LOAD SAVED USERS
                    val users = remember {
                        mutableStateListOf<User>().apply {
                            addAll(repository.loadUsers())
                        }
                    }


                    // LOAD SAVED STUDENTS
                    val students: SnapshotStateList<Student> = remember {
                        mutableStateListOf<Student>().apply {
                            addAll(repository.loadStudents())
                        }
                    }

                    // LOAD SAVED SUBJECTS
                    val subjects = remember {
                        mutableStateListOf<Subject>().apply {
                            addAll(repository.loadSubjects())
                        }
                    }

                    // LOAD SAVED GRADES
                    val grades = remember {
                        mutableStateListOf<Grade>().apply {
                            addAll(repository.loadGrades())
                        }
                    }


                    // AUTO SAVE USERS
                    LaunchedEffect(users.size) {
                        repository.saveUsers(users.toList())
                    }


                    // AUTO SAVE STUDENTS
                    LaunchedEffect(students.size) {
                        repository.saveStudents(students.toList())
                    }

                    // AUTO SAVE SUBJECTS
                    LaunchedEffect(subjects.size) {
                        repository.saveSubjects(subjects.toList())
                    }

                    // AUTO SAVE GRADES
                    LaunchedEffect(grades.toList()) {
                        repository.saveGrades(grades.toList())
                    }


                    // FILTER CURRENT LECTURER STUDENTS
                    val lecturerStudents = students.filter {


                        it.ownerEmail == currentUserEmail
                    }

                    val lecturerSubjects = subjects.filter {
                        it.ownerEmail == currentUserEmail
                    }

                    val lecturerGrades = grades.filter {
                        it.ownerEmail == currentUserEmail
                    }

                    val showBottomBar = currentScreen in bottomNavItems.map { it.screen }


                    Scaffold(
                        bottomBar = {
                            if (showBottomBar) {
                                NavigationBar {
                                    bottomNavItems.forEach { item ->
                                        NavigationBarItem(
                                            selected = currentScreen == item.screen,
                                            onClick = {
                                                currentScreen = item.screen
                                            },
                                            icon = {
                                                when (item.screen) {
                                                    "dashboard" -> Icon(
                                                        Icons.Filled.Dashboard,
                                                        contentDescription = "Dashboard"
                                                    )

                                                    "students" -> Icon(
                                                        Icons.Filled.People,
                                                        contentDescription = "Students"
                                                    )

                                                    "subjects" -> Icon(
                                                        Icons.Filled.Book,
                                                        contentDescription = "Subjects"
                                                    )

                                                    "grades" -> Icon(
                                                        Icons.Filled.School,
                                                        contentDescription = "Grades"
                                                    )

                                                    "reports" -> Icon(
                                                        Icons.Filled.Assessment,
                                                        contentDescription = "Reports"
                                                    )
                                                }
                                            },
                                            label = {
                                                Text(item.title)
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    ) { innerPadding ->

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {

                            when (currentScreen) {

                        "forgotPassword" -> {

                            ForgotPasswordScreen(

                                onBackToLogin = {

                                    currentScreen = "login"
                                },

                                onRecoverPassword = { email ->

                                    val user = users.find {

                                        it.email.equals(
                                            email,
                                            ignoreCase = true
                                        )
                                    }

                                    if (user != null) {

                                        Toast.makeText(
                                            this@MainActivity,
                                            "Password: ${user.password}",
                                            Toast.LENGTH_LONG
                                        ).show()

                                    } else {

                                        Toast.makeText(
                                            this@MainActivity,
                                            "Email not found!",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                }
                            )
                        }

                        // LOGIN
                        "login" -> {


                            LoginScreen(


                                onLoginSuccess = { email, password, selectedRole ->


                                    val user = users.find {


                                        it.email == email &&
                                                it.password == password
                                    }


                                    if (user != null) {


                                        // WRONG ROLE
                                        if (user.role != selectedRole) {


                                            Toast.makeText(
                                                this@MainActivity,
                                                "Wrong role selected!",
                                                Toast.LENGTH_LONG
                                            ).show()


                                        } else {


                                            currentUserEmail = user.email
                                            currentUserName = user.fullName
                                            currentUserRole = user.role


                                            Toast.makeText(
                                                this@MainActivity,
                                                "Logged in as ${user.role}!",
                                                Toast.LENGTH_SHORT
                                            ).show()


                                            // ONLY LECTURER ACCESS
                                            if (user.role == "Lecturer") {


                                                currentScreen = "dashboard"


                                            } else {
                                                currentScreen = "studentDashboard"
                                            }
                                        }


                                    } else {

                                        Toast.makeText(
                                            this@MainActivity,
                                            "Invalid email or password!",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                },


                                onNavigateToSignUp = {


                                    currentScreen = "signup"
                                },


                                onNavigateToForgotPassword = {
                                    currentScreen = "forgotPassword"
                                }
                            )
                        }


                        // SIGN UP
                        "signup" -> {


                            SignUpScreen(


                                onBackToLogin = {


                                    currentScreen = "login"
                                },


                                onCreateAccount = { fullName, email, password, role, studentID, course, semester ->


                                    val existingUser = users.find {


                                        it.email == email
                                    }


                                    if (existingUser != null) {


                                        Toast.makeText(
                                            this@MainActivity,
                                            "Email already registered!",
                                            Toast.LENGTH_LONG
                                        ).show()


                                    } else {


                                        users.add(


                                            User(
                                                fullName,
                                                email,
                                                password,
                                                role
                                            )
                                        )

                                        if (role == "Student") {

                                            students.add(

                                                Student(

                                                    id = studentID,

                                                    name = fullName,

                                                    email = email,

                                                    course = course,

                                                    semester = semester,

                                                    ownerEmail = ""
                                                )
                                            )
                                        }

                                        Toast.makeText(
                                            this@MainActivity,
                                            "Account Created Successfully!",
                                            Toast.LENGTH_SHORT
                                        ).show()


                                        currentScreen = "login"
                                    }
                                }
                            )
                        }


                        // DASHBOARD
                        "dashboard" -> {


                            LecturerDashboardScreen(
                                lecturerName = currentUserName,
                                students = lecturerStudents,
                                subjects = lecturerSubjects,
                                grades = lecturerGrades,
                                studentCount = lecturerStudents.size,
                                subjectCount = lecturerSubjects.size,
                                gradeCount = lecturerGrades.size,


                                onStudentsClick = {
                                    currentScreen = "students"
                                },

                                onSubjectsClick = {
                                    currentScreen = "subjects"
                                },

                                onGradesClick = {
                                    currentScreen = "grades"
                                },

                                onReportsClick = {
                                    currentScreen = "reports"
                                },

                                onLogoutClick = {
                                    currentScreen = "login"
                                }
                            )
                        }


                        // STUDENTS
                        "students" -> {

                            StudentDirectoryScreen(
                                students = students,
                                currentLecturerEmail = currentUserEmail,

                                onDashboardClick = {
                                    currentScreen = "dashboard"
                                },

                                onSubjectsClick = {
                                    currentScreen = "subjects"
                                },

                                onGradesClick = {
                                    currentScreen = "grades"
                                }
                            )
                        }

                        "subjects" -> {

                            SubjectDirectoryScreen(
                                subjects = subjects,
                                currentLecturerEmail = currentUserEmail,

                                onDashboardClick = {
                                    currentScreen = "dashboard"
                                },

                                onStudentsClick = {
                                    currentScreen = "students"
                                },

                                onGradesClick = {
                                    currentScreen = "grades"
                                },

                                onReportsClick = {
                                    currentScreen = "reports"
                                },

                                onLogoutClick = {
                                    currentScreen = "login"
                                }

                                )
                        }

                        "grades" -> {

                            GradeDirectoryScreen(

                                grades = grades,

                                students = lecturerStudents.toMutableList(),

                                subjects = subjects,

                                currentLecturerEmail = currentUserEmail,

                                onDashboardClick = {
                                    currentScreen = "dashboard"
                                },

                                onStudentsClick = {
                                    currentScreen = "students"
                                },

                                onSubjectsClick = {
                                    currentScreen = "subjects"
                                },

                                onGradesClick = {
                                    currentScreen = "grades"
                                },

                                onReportsClick = {
                                    currentScreen = "reports"
                                },

                                onLogoutClick = {
                                    currentScreen = "login"
                                }
                            )
                        }

                        "reports" -> {

                            ReportScreen(

                                grades = grades,
                                subjects = subjects,

                                onDashboardClick = {
                                    currentScreen = "dashboard"
                                },

                                onStudentsClick = {
                                    currentScreen = "students"
                                },

                                onSubjectsClick = {
                                    currentScreen = "subjects"
                                },

                                onGradesClick = {
                                    currentScreen = "grades"
                                },

                                onLogoutClick = {
                                    currentScreen = "login"
                                }
                            )
                        }


                                "studentDashboard" -> {

                                    val currentStudent = students.find {
                                        it.email == currentUserEmail
                                    }

                                    val studentGrades = grades.filter {
                                        it.studentID == currentStudent?.id
                                    }

                                    StudentDashboardScreen(
                                        studentName = currentUserName,
                                        studentEmail = currentUserEmail,
                                        studentID = currentStudent?.id ?: "",
                                        course = currentStudent?.course ?: "",
                                        semester = currentStudent?.semester ?: "",
                                        grades = studentGrades,
                                        subjects = subjects,

                                        onLogoutClick = {
                                            currentUserEmail = ""
                                            currentUserName = ""
                                            currentUserRole = ""

                                            currentScreen = "login"
                                        }
                                    )
                                }
                            } // closes when
                        } // closes Box
                    } // closes Scaffold

                } // closes Surface
            } // closes MaterialTheme
        } // closes setContent
    } // closes onCreate
} // closes MainActivity
