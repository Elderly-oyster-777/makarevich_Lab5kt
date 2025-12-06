class Student {
    var name: String = "Неизвестно"
    var age: Int = 0

    // Блок init
    init {
        println("Создан студент")
    }

    // Метод представления
    fun introduce() {
        println("Меня зовут $name, мне $age лет")
    }

    // Метод дня рождения
    fun haveBirthday() {
        age++
        println("$name празднует день рождения! Теперь ему $age лет")
    }
}