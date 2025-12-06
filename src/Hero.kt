class Hero {
    var name: String = "Неизвестный"
    var gender: String = "Не указан"
    var role: String = "Бродяга"
    var hp: Int = 100
    var mp: Int = 50
    var level: Int = 1
    var element: String = "Без стихии"

    // Существующие методы...

    // Метод приветствия с параметром
    fun greet(name: String) {
        println("Привет, $name!")
    }

    // Метод получения урона с параметром
    fun takeDamage(amount: Int) {
        println("$name получает $amount урона!")
        hp -= amount
        if (hp < 0) hp = 0
        println("Осталось здоровья: $hp")
        if (hp <= 0) {
            die()
        }
    }

    // Метод смерти
    fun die() {
        println("Герой $name умер!")
    }

    // Метод атаки врага
    fun attack(enemy: Enemy, damage: Int) {
        println("$name атакует врага ${enemy.name}!")
        enemy.takeDamage(amount = damage)
    }

    // Метод магической атаки
    fun castSpellOn(enemy: Enemy, spellName: String, damage: Int) {
        println("$name использует заклинание '$spellName' против ${enemy.name}!")

        if (element == enemy.element) {
            println("Стихии совпадают! Урон снижен.")
            val reducedDamage = damage / 2
            enemy.takeDamage(amount = reducedDamage)
        } else {
            enemy.takeDamage(amount = damage)
        }

        // Тратим ману
        mp -= 10
        if (mp < 0) mp = 0
        println("Осталось маны: $mp")
    }

    // Метод дуэли
    fun duel(opponent: Hero) {
        println("Дуэль между $name и ${opponent.name} начинается!")

        println("$name атакует первым!")
        opponent.takeDamage(amount = 15)

        println("${opponent.name} отвечает!")
        this.takeDamage(amount = 15)

        println("Дуэль завершена.")
        println("Состояние героев:")
        this.showStats()
        opponent.showStats()
    }

    // Существующие методы (добавлены для полноты)
    fun sayHello() {
        println("Я – $name, мой путь только начинается!")
    }

    fun showStats() {
        println("Имя: $name | Класс: $role | HP: $hp | MP: $mp | Уровень: $level | Стихия: $element")
    }

    fun meditate() {
        println("$name медитирует...")
        mp += 20
        println("Мана восстановлена! Текущая мана: $mp")
    }

    fun castSpell() {
        if (mp >= 10) {
            mp -= 10
            println("$name применяет магию! Осталось маны: $mp")
        } else {
            println("Недостаточно маны! Текущая мана: $mp")
        }
    }

    fun heal() {
        if (mp >= 10) {
            mp -= 10
            hp += 10
            println("Лечусь! Восстановлено здоровье, потрачено 10 маны.")
            println("Здоровье: $hp | Мана: $mp")
        } else {
            println("Недостаточно маны! У вас только $mp маны.")
        }
    }
}