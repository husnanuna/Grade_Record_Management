
package com.example.graderecordmanagement

import com.example.graderecordmanagement.screens.Grade
import com.example.graderecordmanagement.screens.Subject

object GradeCalculator {

    fun getGradePoint(grade: String): Double {
        return when (grade) {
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
    }

    private fun getCreditHour(
        grade: Grade,
        subjects: List<Subject>
    ): Double {
        val subject = subjects.firstOrNull {
            it.code == grade.subjectCode &&
                    it.semester == grade.semester &&
                    it.ownerEmail == grade.ownerEmail
        }

        return subject?.creditHour?.toDoubleOrNull() ?: 0.0
    }

    fun calculateGPA(
        grades: List<Grade>,
        subjects: List<Subject>
    ): Double {

        var totalPoints = 0.0
        var totalCredits = 0.0

        grades.forEach { grade ->
            val credits = getCreditHour(grade, subjects)
            val points = getGradePoint(grade.grade)

            totalPoints += points * credits
            totalCredits += credits
        }

        return if (totalCredits > 0) {
            totalPoints / totalCredits
        } else {
            0.0
        }
    }

    fun calculateTotalCredits(
        grades: List<Grade>,
        subjects: List<Subject>
    ): Double {
        return grades.sumOf {
            getCreditHour(it, subjects)
        }
    }
}


