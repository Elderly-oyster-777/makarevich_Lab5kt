fun main() {
    val quests = mutableListOf<Quest>()

    println("=== Добавление квестов ===")

    // Добавление 3 квестов
    for (i in 1..3) {
        println("\nДобавим квест #$i")
        val q = Quest()

        print("Название: ")
        val title = readln()
        print("Время (ч): ")
        val duration = readln().toInt()
        print("Награда: ")
        val reward = readln().toInt()
        print("Сложность: ")
        val difficulty = readln()

        q.init(title, duration, reward, difficulty)
        quests.add(q)
    }

    // Вывод всех квестов
    println("\n=== Все доступные квесты ===")
    for (q in quests) {
        q.printInfo()
    }

    // Поиск квестов по сложности
    println("\n=== Поиск сложных квестов ===")
    val hardQuests = quests.filter { it.difficulty.lowercase() == "тяжёлый" || it.difficulty.lowercase() == "сложный" }
    if (hardQuests.isNotEmpty()) {
        println("Найдено ${hardQuests.size} сложных квестов:")
        hardQuests.forEach { it.printInfo() }
    } else {
        println("Сложных квестов не найдено")
    }
}