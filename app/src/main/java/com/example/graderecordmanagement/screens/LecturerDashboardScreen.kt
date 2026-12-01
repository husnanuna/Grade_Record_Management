package com.example.graderecordmanagement.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.nativeCanvas
import android.graphics.Paint
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch


import com.example.graderecordmanagement.ui.theme.*


@OptIn(ExperimentalMaterial3Api::class)


@Composable
fun LecturerDashboardScreen(


    lecturerName: String,

    students: List<Student>,

    grades: List<Grade>,

    subjects: List<Subject>,



    studentCount: Int,
    subjectCount: Int,
    gradeCount: Int,


    onStudentsClick: () -> Unit = {},
    onSubjectsClick: () -> Unit = {},
    onGradesClick: () -> Unit = {},
    onReportsClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}

){


    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )


    val scope = rememberCoroutineScope()

    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    val gradeDistribution = mapOf(
        "A" to grades.count { it.grade == "A" },
        "A-" to grades.count { it.grade == "A-" },
        "B+" to grades.count { it.grade == "B+" },
        "B" to grades.count { it.grade == "B" },
        "B-" to grades.count { it.grade == "B-" },
        "C+" to grades.count { it.grade == "C+" },
        "C" to grades.count { it.grade == "C" },
        "F" to grades.count { it.grade == "F" }
    )

    val averageGpa = if (grades.isNotEmpty()) {

        grades.map {

            when (it.grade) {

                "A"  -> 4.00
                "A-" -> 3.67
                "B+" -> 3.33
                "B"  -> 3.00
                "B-" -> 2.67
                "C+" -> 2.33
                "C"  -> 2.00
                "D"  -> 1.00
                else -> 0.00
            }

        }.average()

    } else {

        0.0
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
                    scope.launch {
                        drawerState.close()
                    }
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
                    .padding(20.dp)


            ) {


                // WELCOME
                Text(
                    text = "Welcome, $lecturerName!",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryPink
                )


                Spacer(modifier = Modifier.height(6.dp))


                Text(
                    text = "Dashboard",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.Black
                )


                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "System Overview and Key Metrics",
                    fontSize = 15.sp,
                    color = HotPink
                )


                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    DashboardMetricCard(
                        title = "Total\nStudents",
                        value = studentCount.toString(),
                        modifier = Modifier.weight(1f)
                    )

                    DashboardMetricCard(
                        title = "Total\nSubjects",
                        value = subjectCount.toString(),
                        modifier = Modifier.weight(1f)
                    )

                    DashboardMetricCard(
                        title = "Grade\nRecords",
                        value = gradeCount.toString(),
                        modifier = Modifier.weight(1f)
                    )

                    DashboardMetricCard(
                        title = "Average\nGPA",
                        value = String.format("%.2f", averageGpa),
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(220.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = FlamingoPink
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {

                            Text(
                                text = "Grade Distribution",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = Color.Black
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        BackgroundPink,
                                        RoundedCornerShape(16.dp)
                                    )
                                    .padding(10.dp),
                                verticalArrangement = Arrangement.Center
                            ) {

                                gradeDistribution.forEach { (grade, count) ->

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {

                                        Text(
                                            text = grade,
                                            modifier = Modifier.width(25.dp),
                                            fontSize = 10.sp
                                        )

                                        LinearProgressIndicator(
                                            progress = {

                                                val maxValue = gradeDistribution.values.maxOrNull() ?: 0

                                                if (maxValue > 0) {

                                                    count.toFloat() / maxValue.toFloat()

                                                } else {

                                                    0f
                                                }
                                            },
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(12.dp),
                                            color = HotPink
                                        )

                                        Spacer(
                                            modifier = Modifier.width(6.dp)
                                        )

                                        Text(
                                            text = count.toString(),
                                            fontSize = 10.sp
                                        )
                                    }

                                    Spacer(
                                        modifier = Modifier.height(6.dp)
                                    )
                                }
                            }
                        }
                    }

                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(220.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = FlamingoPink
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = "Performance Overview",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = Color.Black
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        BackgroundPink,
                                        RoundedCornerShape(16.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {

                                GradePieChart(
                                    grades = grades
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = FlamingoPink
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(
                            text = "Semester Overview",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    BackgroundPink,
                                    RoundedCornerShape(16.dp)
                                )
                                .padding(12.dp)
                        ) {

                            Column {

                                Row {

                                    Box(
                                        modifier = Modifier
                                            .size(12.dp)
                                            .background(Color(0xFF4CAF50))
                                    )

                                    Spacer(modifier = Modifier.width(4.dp))

                                    Text("Enrollment")

                                    Spacer(modifier = Modifier.width(16.dp))

                                    Box(
                                        modifier = Modifier
                                            .size(12.dp)
                                            .background(HotPink)
                                    )

                                    Spacer(modifier = Modifier.width(4.dp))

                                    Text("Subjects")
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(150.dp)
                                ) {

                                    SemesterOverviewChart(
                                        students = students,
                                        subjects = subjects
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


@Composable
fun DashboardCard(


    title: String,


    value: String


) {


    Card(


        modifier = Modifier
            .width(150.dp)
            .height(120.dp),


        shape = RoundedCornerShape(24.dp),


        colors = CardDefaults.cardColors(
            containerColor = FlamingoPink
        )


    ) {

        Column(


            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),


            verticalArrangement = Arrangement.SpaceBetween


        ) {


            Text(
                text = title,
                color = White,
                fontSize = 16.sp
            )


            Text(
                text = value,
                color = White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun DashboardMetricCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier.height(95.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = FlamingoPink
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {

            Text(
                text = title,
                color = Color.Black,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = value,
                color = PrimaryPink,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun AnalyticsCard(
    title: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier.height(220.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = FlamingoPink
        )
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        BackgroundPink,
                        RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Chart Here",
                    color = Color.Gray
                )
            }
        }
    }
}

@Composable
fun GradePieChart(
    grades: List<Grade>
) {

    val gradeCounts = listOf(
        grades.count { it.grade == "A" }.toFloat(),
        grades.count { it.grade == "A-" }.toFloat(),
        grades.count { it.grade == "B+" }.toFloat(),
        grades.count { it.grade == "B" }.toFloat(),
        grades.count { it.grade == "B-" }.toFloat(),
        grades.count { it.grade == "C+" }.toFloat(),
        grades.count { it.grade == "C" }.toFloat(),
        grades.count { it.grade == "F" }.toFloat()
    )

    val total = gradeCounts.sum()

    if (total == 0f) {
        Box(
            modifier = Modifier.size(170.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("No grade data")
        }
        return
    }

    val distribution = gradeCounts.map {
        (it / total) * 100f
    }

    val colors = listOf(
        Color(0xFF4285F4),
        Color(0xFF34A853),
        Color(0xFFFBBC05),
        Color(0xFFFF6D01),
        Color(0xFFEA4335),
        Color(0xFF9C27B0),
        Color(0xFF00BCD4),
        Color(0xFF795548)
    )

    Canvas(
        modifier = Modifier.size(170.dp)
    ) {

        var startAngle = 0f

        distribution.forEachIndexed { index, value ->

            if (value == 0f) return@forEachIndexed

            val sweepAngle = value / 100f * 360f

            drawArc(
                color = colors[index],
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = true
            )

// TEXT POSITION
            val angle = Math.toRadians(
                (startAngle + sweepAngle / 2).toDouble()
            )

            val radius = size.minDimension * 0.30f

            val x = center.x + radius * cos(angle).toFloat()

            val y = center.y + radius * sin(angle).toFloat()

            val labels = listOf(
                "A",
                "A-",
                "B+",
                "B",
                "B-",
                "C+",
                "C",
                "F"
            )

            drawContext.canvas.nativeCanvas.drawText(
                "${labels[index]} ${value.toInt()}%",
                x,
                y,
                Paint().apply {
                    color = android.graphics.Color.WHITE
                    textSize = 20f
                    textAlign = Paint.Align.CENTER
                    isFakeBoldText = true
                }
            )

            startAngle += sweepAngle
        }
    }
}

@Composable
fun SemesterOverviewChart(


        students: List<Student>,

        subjects: List<Subject>

    ) {

        val enrollmentData = (1..8).map { sem ->

            students.count {

                it.semester == sem.toString()

            }.toFloat()
        }

        val subjectData = (1..8).map { sem ->

            subjects.count {

                it.semester == sem.toString()

            }.toFloat()
        }

        val semesters = listOf(
            "SEM1","SEM2","SEM3","SEM4",
            "SEM5","SEM6","SEM7","SEM8"
        )

    Canvas(
        modifier = Modifier.fillMaxSize()
    ) {

        val leftPadding = 80f
        val bottomPadding = 50f

        val chartWidth =
            size.width - leftPadding

        val chartHeight =
            size.height - bottomPadding

        val maxValue = 4f

        val widthStep =
            chartWidth / (semesters.size - 1)

        val paint = Paint().apply {
            color = android.graphics.Color.BLACK
            textSize = 26f
            textAlign = Paint.Align.CENTER
        }

        // Y AXIS
        drawLine(
            color = Color.Black,
            start = androidx.compose.ui.geometry.Offset(
                leftPadding,
                0f
            ),
            end = androidx.compose.ui.geometry.Offset(
                leftPadding,
                chartHeight
            ),
            strokeWidth = 3f
        )

        // X AXIS
        drawLine(
            color = Color.Black,
            start = androidx.compose.ui.geometry.Offset(
                leftPadding,
                chartHeight
            ),
            end = androidx.compose.ui.geometry.Offset(
                size.width,
                chartHeight
            ),
            strokeWidth = 3f
        )

        // Y LABELS + GRID
        for (i in 0..8) {

            val value = i * 0.5f

            val y =
                chartHeight -
                        (value / maxValue * chartHeight)

            drawLine(
                color = Color.LightGray,
                start = androidx.compose.ui.geometry.Offset(
                    leftPadding,
                    y
                ),
                end = androidx.compose.ui.geometry.Offset(
                    size.width,
                    y
                ),
                strokeWidth = 1f
            )

            drawContext.canvas.nativeCanvas.drawText(
                value.toString(),
                25f,
                y + 8f,
                paint
            )
        }

        // X LABELS
        semesters.forEachIndexed { index, sem ->

            val x =
                leftPadding + index * widthStep

            drawContext.canvas.nativeCanvas.drawText(
                sem,
                x,
                chartHeight + 35f,
                paint
            )
        }

        // GREEN LINE
        for (i in 0 until enrollmentData.size - 1) {

            drawLine(
                color = Color(0xFF4CAF50),

                start = androidx.compose.ui.geometry.Offset(
                    leftPadding + i * widthStep,
                    chartHeight -
                            (enrollmentData[i] / maxValue * chartHeight)
                ),

                end = androidx.compose.ui.geometry.Offset(
                    leftPadding + (i + 1) * widthStep,
                    chartHeight -
                            (enrollmentData[i + 1] / maxValue * chartHeight)
                ),

                strokeWidth = 6f
            )
        }

        // PINK LINE
        for (i in 0 until subjectData.size - 1) {

            drawLine(
                color = HotPink,

                start = androidx.compose.ui.geometry.Offset(
                    leftPadding + i * widthStep,
                    chartHeight -
                            (subjectData[i] / maxValue * chartHeight)
                ),

                end = androidx.compose.ui.geometry.Offset(
                    leftPadding + (i + 1) * widthStep,
                    chartHeight -
                            (subjectData[i + 1] / maxValue * chartHeight)
                ),

                strokeWidth = 6f
            )
        }

        // GREEN POINTS
        enrollmentData.forEachIndexed { index, value ->

            drawCircle(
                color = Color(0xFF4CAF50),
                radius = 8f,
                center = androidx.compose.ui.geometry.Offset(
                    leftPadding + index * widthStep,
                    chartHeight -
                            (value / maxValue * chartHeight)
                )
            )
        }

        // PINK POINTS
        subjectData.forEachIndexed { index, value ->

            drawCircle(
                color = HotPink,
                radius = 8f,
                center = androidx.compose.ui.geometry.Offset(
                    leftPadding + index * widthStep,
                    chartHeight -
                            (value / maxValue * chartHeight)
                )
            )
        }
    }
}