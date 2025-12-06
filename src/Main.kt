fun main() {
    // Создание объектов
    val naruto = Hero()
    naruto.name = "Наруто Узумаки"
    naruto.gender = "Мужской"
    naruto.role = "Хокаге"
    naruto.hp = 200
    naruto.mp = 150
    naruto.level = 50
    naruto.element = "Ветер"

    println("Имя: ${naruto.name}")
    println("Пол: ${naruto.gender}")
    println("Класс: ${naruto.role}")
    println("Здоровье: ${naruto.hp}")
    println("Мана: ${naruto.mp}")
    println("Уровень: ${naruto.level}")
    println("Стихия: ${naruto.element}")
    println()

    // Второй герой
    val sasuke = Hero()
    sasuke.name = "Саске Учиха"
    sasuke.gender = "Мужской"
    sasuke.role = "Шино-отступник"
    sasuke.hp = 120
    sasuke.mp = 180
    sasuke.level = 45
    sasuke.element = "Огонь"

    println("Имя: ${sasuke.name}")
    println("Пол: ${sasuke.gender}")
    println("Класс: ${sasuke.role}")
    println("Здоровье: ${sasuke.hp}")
    println("Мана: ${sasuke.mp}")
    println("Уровень: ${sasuke.level}")
    println("Стихия: ${sasuke.element}")
    println()

    // Третий герой (Годжо Сатору)
    val gojo = Hero()
    gojo.name = "Годжо Сатору"
    gojo.gender = "Мужской"
    gojo.role = "Маг Проклятий"
    gojo.hp = 160
    gojo.mp = 300
    gojo.level = 60
    gojo.element = "Пространство"

    println("Имя: ${gojo.name}")
    println("Пол: ${gojo.gender}")
    println("Класс: ${gojo.role}")
    println("Здоровье: ${gojo.hp}")
    println("Мана: ${gojo.mp}")
    println("Уровень: ${gojo.level}")
    println("Стихия: ${gojo.element}")
    println()

    // Создание героя с вводом от пользователя
    val customHero = Hero()
    print("Введите имя героя: ")
    customHero.name = readln()
    print("Введите пол героя: ")
    customHero.gender = readln()
    print("Введите класс героя: ")
    customHero.role = readln()
    print("Введите здоровье героя: ")
    customHero.hp = readln().toInt()
    print("Введите ману героя: ")
    customHero.mp = readln().toInt()
    print("Введите уровень героя: ")
    customHero.level = readln().toInt()
    print("Введите стихию героя: ")
    customHero.element = readln()

    println("\nВаш герой:")
    println("Имя: ${customHero.name}")
    println("Пол: ${customHero.gender}")
    println("Класс: ${customHero.role}")
    println("Здоровье: ${customHero.hp}")
    println("Мана: ${customHero.mp}")
    println("Уровень: ${customHero.level}")
    println("Стихия: ${customHero.element}")
}