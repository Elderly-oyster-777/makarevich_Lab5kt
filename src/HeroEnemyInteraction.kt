fun main() {
    // Создание героев
    val naruto = Hero()
    naruto.name = "Наруто"
    naruto.role = "Шиноби"
    naruto.element = "Ветер"
    naruto.mp = 100

    val kakashi = Hero()
    kakashi.name = "Какаши"
    kakashi.role = "Шиноби"
    kakashi.element = "Молния"
    kakashi.mp = 100

    // Создание врага
    val orochimaru = Enemy()
    orochimaru.name = "Орочимару"
    orochimaru.element = "Ветер"

    // Демонстрация взаимодействия
    println("=== Демонстрация взаимодействия объектов ===")
    naruto.showStats()
    println("Наруто увидел врага ${orochimaru.name}! Его здоровье - ${orochimaru.hp}")

    // Атака
    naruto.attack(enemy = orochimaru, damage = 25)

    // Магическая атака
    println("\n=== Магическая атака ===")
    naruto.castSpellOn(enemy = orochimaru, spellName = "Расенган", damage = 30)

    // Дуэль героев
    println("\n=== Дуэль героев ===")
    naruto.duel(opponent = kakashi)

    // Тестирование приветствия
    println("\n=== Приветствия ===")
    naruto.greet(name = naruto.name)
    naruto.greet(name = "Саске")
}