fun main() {
    println("=== Тестирование классов Student и Group ===")

    // Создание студентов
    val ivan = Student()
    ivan.name = "Иван"
    ivan.age = 19

    val denis = Student()
    denis.name = "Денис"
    denis.age = 20

    // Создание группы
    val group = Group()
    group.groupName = "ИСП-231"

    // Добавление студентов в группу
    group.addStudent(ivan)
    group.addStudent(denis)

    // Вывод списка студентов
    group.listStudents()

    // Празднование дней рождения
    group.celebrateBirthdays()

    // Вывод обновленного списка
    group.listStudents()
}