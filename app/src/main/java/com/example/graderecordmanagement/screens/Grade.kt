package com.example.graderecordmanagement.screens

data class Grade(

    val studentName: String,
    val studentID: String,
    val subjectName: String,
    val subjectCode: String,

    val semester: String,

    val quiz1: Int,
    val quiz2: Int,
    val assignment: Int,
    val midterm: Int,
    val finalExam: Int,

    val grade: String,

    val ownerEmail: String
)