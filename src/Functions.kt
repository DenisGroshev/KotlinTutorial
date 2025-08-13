fun main() {
    val x = 10
    val y = 15
    val z = 13
    println(sum(x, y))

    println(testString(x))

    println(testNameArguments(x = x, y = z,z = y))

    testNamedArguments(1,2,3,4,5,6,7,8,9,10)
}
fun sum(x: Int , y: Int): Int{
    return x + y
}
fun testString(x: Int): String{
    return "String is: ${x}"
}

fun testNameArguments(x: Int, y: Int, z: Int): List<Int> {
    return listOf(x,y,z)
}

fun testNamedArguments(vararg x: Int){
    x.forEach { e -> if(e % 2 == 0) println(e) }
}