fun main() {
    whenExpression(1)
    whenExpression("Hello")
    whenExpression(15)
}
fun whenExpression(input: Any){
    when(input){
        1 -> println("Yes, it's 1")
        2 -> println("Yes, it's 2")
        in 10..20 -> println("От 10 до 20")
        is String -> println("Была введена строка ${input.length}")
        else -> println("Что-то ещё")
    }
}