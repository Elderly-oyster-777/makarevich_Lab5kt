class Group {
    var groupName: String = "Без названия"
    val students: MutableList<Student> = mutableListOf()

    // Блок init
    init {
        println("Создана группа")
    }

    // Метод добавления студента
    fun addStudent(student: Student) {
        students.add(student)
        println("Студент ${student.name} добавлен в группу $groupName")
    }

    // Метод вывода списка студентов
    fun listStudents() {
        println("\nСтуденты группы $groupName:")
        for (student in students) {
            student.introduce()
        }
    }

    // Метод празднования дней рождения
    fun celebrateBirthdays() {
        println("\nВ группе $groupName празднуют дни рождения!")
        for (student in students) {
            student.haveBirthday()
        }
    }
}