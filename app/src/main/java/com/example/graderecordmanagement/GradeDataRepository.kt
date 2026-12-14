
package com.example.graderecordmanagement

import android.content.Context
import com.example.graderecordmanagement.screens.User
import com.example.graderecordmanagement.screens.Student
import com.example.graderecordmanagement.screens.Subject
import com.example.graderecordmanagement.screens.Grade
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class GradeDataRepository(context: Context) {

    private val sharedPreferences = context.getSharedPreferences(
        "StudentData",
        Context.MODE_PRIVATE
    )

    private val gson = Gson()

    // LOAD USERS
    fun loadUsers(): List<User> {
        val savedData = sharedPreferences.getString("users", null)
            ?: return emptyList()

        val type = object : TypeToken<List<User>>() {}.type
        return gson.fromJson<List<User>>(savedData, type) ?: emptyList()
    }

    // SAVE USERS
    fun saveUsers(users: List<User>) {
        sharedPreferences.edit()
            .putString("users", gson.toJson(users))
            .apply()
    }

    // LOAD STUDENTS
    fun loadStudents(): List<Student> {
        val savedData = sharedPreferences.getString("students", null)
            ?: return emptyList()

        val type = object : TypeToken<List<Student>>() {}.type
        return gson.fromJson<List<Student>>(savedData, type) ?: emptyList()
    }

    // SAVE STUDENTS
    fun saveStudents(students: List<Student>) {
        sharedPreferences.edit()
            .putString("students", gson.toJson(students))
            .apply()
    }

    // LOAD SUBJECTS
    fun loadSubjects(): List<Subject> {
        val savedData = sharedPreferences.getString("subjects", null)
            ?: return emptyList()

        val type = object : TypeToken<List<Subject>>() {}.type
        return gson.fromJson<List<Subject>>(savedData, type) ?: emptyList()
    }

    // SAVE SUBJECTS
    fun saveSubjects(subjects: List<Subject>) {
        sharedPreferences.edit()
            .putString("subjects", gson.toJson(subjects))
            .apply()
    }

    // LOAD GRADES
    fun loadGrades(): List<Grade> {
        val savedData = sharedPreferences.getString("grades", null)
            ?: return emptyList()

        val type = object : TypeToken<List<Grade>>() {}.type
        return gson.fromJson<List<Grade>>(savedData, type) ?: emptyList()
    }

    // SAVE GRADES
    fun saveGrades(grades: List<Grade>) {
        sharedPreferences.edit()
            .putString("grades", gson.toJson(grades))
            .apply()
    }
}
