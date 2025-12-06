fun main() {
    println("=== Создание квеста ===")

    // Создание квеста с вводом данных
    val quest = Quest()

    print("Введите название квеста: ")
    val title = readln()
    print("Введите время выполнения (в часах): ")
    val duration = readln().toInt()
    print("Введите награду (в монетах): ")
    val reward = readln().toInt()
    print("Введите уровень сложности: ")
    val difficulty = readln()

    // Инициализация с помощью метода init
    quest.init(title, duration, reward, difficulty)

    // Вывод информации
    println("\n=== Информация о квесте ===")
    quest.printInfo()

    // Пример с именованными параметрами
    println("\n=== Создание квеста с именованными параметрами ===")
    val quest2 = Quest()
    quest2.init(
        title = "Охота на тролля",
        reward = 500,
        duration = 3,
        difficulty = "Средний"
    )
    quest2.printInfo()
}