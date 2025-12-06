fun main() {
    println("=== Тестирование класса Student ===")

    val denis = Student()
    denis.name = "Денис"
    denis.age = 18

    denis.introduce()
    denis.haveBirthday()
}