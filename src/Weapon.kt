class Weapon {
    var name: String = "Оружие"
    var damage: Int = 10
    var durability: Int = 100
    var type: String = "Обычное"

    // Метод показа информации
    fun showInfo() {
        println("Название: $name | Урон: $damage | Прочность: $durability | Тип: $type")
    }

    // Метод использования
    fun use() {
        if (durability > 0) {
            durability -= 10
            println("$name использовано. Прочность: $durability")
            if (durability <= 0) {
                durability = 0
                println("Оружие сломано!")
            }
        } else {
            println("Оружие сломано и не может быть использовано!")
        }
    }

    // Метод улучшения
    fun upgrade(bonus: Int) {
        damage += bonus
        println("$name улучшено! Новый урон: $damage")
    }
}