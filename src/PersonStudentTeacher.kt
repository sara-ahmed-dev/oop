open class Person(
    var name: String,
    var address: String
) {
    override fun toString(): String {
        return "$name($address)"
    }
}
class Student(
    name: String,
    address: String
) : Person(name, address) {
    var numCourses: Int = 0
    val courses = mutableListOf<String>()
    val grades = mutableListOf<Int>()
    override fun toString(): String {
        return "Student: $name($address)"
    }
    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }
    fun printGrades() {
        for (i in grades) {
            println(i)
        }
    }
    fun getAverageGrades(): Double {
        if (grades.isEmpty()) {
            return 0.0
        }
        return grades.average()
    }
}
class Teacher(
    name: String,
    address: String
) : Person(name, address) {
    var numCourses: Int = 0
    val courses = mutableListOf<String>()
    override fun toString(): String {
        return "Teacher: $name($address)"
    }
    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) {
            return false
        }
        courses.add(course)
        numCourses++
        return true
    }
    fun removeCourse(course: String): Boolean {
        if (!courses.contains(course)) {
            return false
        }
        courses.remove(course)
        numCourses--
        return true
    }
}
fun main() {
    val student = Student("Sara", "Cairo")
    student.addCourseGrade("Flutter", 90)
    student.addCourseGrade("Java", 80)
    student.addCourseGrade("Android", 100)
    println(student)
    student.printGrades()
    println("Average Grades: ${student.getAverageGrades()}")
    println("Number of Courses: ${student.numCourses}")
    println("--------------------")
    val teacher = Teacher("Ahmed", "Giza")
    println(teacher)
    println(teacher.addCourse("Flutter"))
    println(teacher.addCourse("Java"))
    println(teacher.addCourse("Flutter"))
    println(teacher.removeCourse("Java"))
    println(teacher.removeCourse("Python"))
    println("Number of Courses: ${teacher.numCourses}")
}
