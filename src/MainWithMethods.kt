fun main() {
    val hero = Hero()
    hero.name = "Артур"
    hero.hp = 100
    hero.mp = 50

    hero.sayHello()
    hero.showStats()
    hero.meditate()
    hero.takeDamage()

    // Тестирование castSpell()
    println("\nТестирование магии:")
    repeat(10) {
        hero.castSpell()
    }

    // Тестирование heal()
    println("\nТестирование лечения:")
    hero.hp = 50
    hero.mp = 20
    hero.heal()
    hero.heal()
    hero.heal() // Последний вызов должен показать недостаток маны
}