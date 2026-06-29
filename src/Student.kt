class Student {
    var name: String = "Неизвестно"
    var age: Int = 0
    fun showInfo() {
        println("Студент: $name, возраст: $age")
    }
}
fun main() {
    val student = Student()
    student.name = "Анна"
    student.age = 19
    student.showInfo()
}