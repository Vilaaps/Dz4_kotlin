//fun main() {
//       #1
//    //showGameLogo()
//    //showGameLogo()


//    #2
//    //showEnemy("Гоблин", 3)
//    //showEnemy("Тролль", 7)


//    #3
//    spawnEnemy("Скелет")
//    spawnEnemy("Дракон", isBoss = true)


//    #4
//    spawnEnemy("Орк", health = 300)
//    spawnEnemy("Король Тьмы", health = 500, isBoss = true)


//    #5
//    val xp = calculateXP(5)
//    println("Опыт для 5 уровня: $xp")


//    #6
//    println("Меч в инвентаре? ${checkInventory("Меч")}")
//    println("Зелье в инвентаре? ${checkInventory("Зелье")}")


//    #7
//    castSpell()
//    castSpell("Огненный шар")
//    castSpell("Ледяная стрела", 85)


//    #8
//    println(createWeapon("Кинжал"))
//    println(createWeapon("Молот", 45))
//    println(createWeapon(60, true))
//    println(createWeapon(30, false))


//    #9
//    heal()
//    heal(25)
//    heal(50, isPotion = true)
//    heal(30, isPotion = false)
//}



//        #1
//fun showGameLogo() {
//    println("=== EPIC QUEST ===")
//}



//        #2
//fun showEnemy(name: String, level: Int) {
//    println("Враг: $name (Уровень: $level)")
//}


//      # 3 и 4
//fun spawnEnemy(name: String, health: Int = 100, isBoss: Boolean = false) {
//    if (isBoss) {
//        println("Враг: $name (Здоровье: $health HP | БОСС!)")
//    } else {
//        println("Враг: $name (Здоровье: $health HP)")
//    }
//}


//        #5
//fun calculateXP(level: Int): Int {
//    return level * 1000
//}


//        #6
//fun checkInventory(item: String): Boolean {
//    if (item == "Меч") {
//        return true
//    } else {
//        return false
//    }
//}


//       #7
//fun castSpell() {
//    println("Каст случайного заклинания!")
//}
//
//fun castSpell(spell: String) {
//    println("Каст заклинания $spell!")
//}
//
//fun castSpell(spell: String, power: Int) {
//    println("Каст $spell с силой $power!")
//}
//


//      #8
//fun createWeapon(name: String): String {
//    return "Оружие: $name"
//}
//
//fun createWeapon(name: String, damage: Int): String {
//    return "Оружие: $name (Урон: $damage)"
//}
//
//fun createWeapon(damage: Int, isMagic: Boolean): String {
//    if (isMagic) {
//        return "Магическое оружие (Урон: $damage)"
//    } else {
//        return "Обычное оружие (Урон: $damage)"
//    }
//}
//



//     #9
//fun heal() {
//    println("Лечение: +10 HP")
//}
//
//fun heal(amount: Int) {
//    println("Лечение: +$amount HP")
//}
//
//fun heal(amount: Int, isPotion: Boolean) {
//    if (isPotion) {
//        println("Выпито зелье (+$amount HP)")
//    } else {
//        println("Заклинание лечения (+$amount HP)")
//    }
//}