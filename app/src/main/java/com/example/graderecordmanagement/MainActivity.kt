package com.example.graderecordmanagement


import android.content.Context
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


                    val sharedPreferences = getSharedPreferences(
                        "StudentData",
                        Context.MODE_PRIVATE
                    )


                    val gson = Gson()


                    // LOAD SAVED USERS
                    val users = remember {


                        val savedUsers = sharedPreferences.getString(
                            "users",
                            null
                        )


                        if (savedUsers != null) {


                            val type = object : TypeToken<List<User>>() {}.type


                            val userList: List<User> =
                                gson.fromJson(savedUsers, type)


                            mutableStateListOf<User>().apply {


                                addAll(userList)
                            }


                        } else {


                            mutableStateListOf<User>()
                        }
                    }


                    // LOAD SAVED STUDENTS
                    val students: SnapshotStateList<Student> = remember {


                        val savedData = sharedPreferences.getString(
                            "students",
                            null
                        )


                        if (savedData != null) {


                            val type = object : TypeToken<List<Student>>() {}.type


                            val savedStudents: List<Student> =
                                gson.fromJson(savedData, type)


                            mutableStateListOf<Student>().apply {


                                addAll(savedStudents)
                            }


                        } else {


                            mutableStateListOf<Student>()
                        }
                    }

                    val subjects = remember {

                        val savedSubjects = sharedPreferences.getString(
                            "subjects",
                            null
                        )

                        if (savedSubjects != null) {

                            val type = object : TypeToken<List<Subject>>() {}.type

                            val subjectList: List<Subject> =
                                gson.fromJson(savedSubjects, type)

                            mutableStateListOf<Subject>().apply {
                                addAll(subjectList)
                            }

                        } else {

                            mutableStateListOf<Subject>()
                        }
                    }

                    val grades = remember {

                        val savedGrades = sharedPreferences.getString(
                            "grades",
                            null
                        )

                        if (savedGrades != null) {

                            val type = object : TypeToken<List<Grade>>() {}.type

                            val gradeList: List<Grade> =
                                gson.fromJson(savedGrades, type)

                            mutableStateListOf<Grade>().apply {
                                addAll(gradeList)
                            }

                        } else {

                            mutableStateListOf<Grade>()
                        }
                    }


                    // AUTO SAVE USERS
                    LaunchedEffect(users.size) {


                        val userJson = gson.toJson(users)


                        sharedPreferences.edit()
                            .putString("users", userJson)
                            .apply()
                    }


                    // AUTO SAVE STUDENTS
                    LaunchedEffect(students.size) {


                        val json = gson.toJson(students)


                        sharedPreferences.edit()
                            .putString("students", json)
                            .apply()
                    }

                    // AUTO SAVE SUBJECTS
                    LaunchedEffect(subjects.size) {

                        val json = gson.toJson(subjects)

                        sharedPreferences.edit()
                            .putString("subjects", json)
                            .apply()
                    }

                    LaunchedEffect(grades.toList()) {

                        val json = gson.toJson(grades)

                        sharedPreferences.edit()
                            .putString("grades", json)
                            .apply()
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
                                            this,
                                            "Password: ${user.password}",
                                            Toast.LENGTH_LONG
                                        ).show()

                                    } else {

                                        Toast.makeText(
                                            this,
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
                                                this,
                                                "Wrong role selected!",
                                                Toast.LENGTH_LONG
                                            ).show()


                                        } else {


                                            currentUserEmail = user.email
                                            currentUserName = user.fullName
                                            currentUserRole = user.role


                                            Toast.makeText(
                                                this,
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
                                            this,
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
                                            this,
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
                                            this,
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

                                onLogoutClick = {

                                    currentUserEmail = ""
                                    currentUserName = ""
                                    currentUserRole = ""

                                    currentScreen = "login"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
