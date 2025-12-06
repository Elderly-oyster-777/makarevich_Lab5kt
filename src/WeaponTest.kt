fun main() {
    val sword = Weapon()
    sword.name = "Меч дракона"
    sword.damage = 25
    sword.type = "Эпическое"

    println("=== Тестирование оружия ===")
    sword.showInfo()

    println("\n=== Использование оружия ===")
    repeat(5) {
        sword.use()
    }

    println("\n=== Улучшение оружия ===")
    sword.upgrade(bonus = 15)
    sword.showInfo()

    println("\n=== Использование до поломки ===")
    while (sword.durability > 0) {
        sword.use()
    }
}