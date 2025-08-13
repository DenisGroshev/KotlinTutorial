fun main() {
    val list = listOf(1,2,3,4,5)

    list.forEach { e -> println(e) }

    println(list.map { e -> e*2 })

    println(list.filter { e -> e % 2 == 0 })

    println(list.reduce { sum, e -> sum + e })

    list.sortedByDescending { it } // сортировка внутри итератора

    list.any { it > 10 } // ищет одно число которое соответствует условию

    list.all { it < 10 } // все элементы должны соответствовать условию

    list.sum() // сумирует все элементы в коллекции

    val numbers = listOf(1,28,-11,26,350)

    val (positive, negative) = numbers.partition { it > 0 } // разделяем список на положительные и отрицательные числа

    println(positive)
    println(negative)

    val words = listOf("aa", "ccc", "bb", "da").groupBy { it.length }

    println(words)

    
}