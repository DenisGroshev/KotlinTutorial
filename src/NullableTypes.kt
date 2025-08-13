fun main() {
    var b: String = "Hello"
//    b=null NPE EXCEPTION
    b.length


    var g: String? = "Hello"

    g = null

    g?.length // Safe callable

    val l = g?.length ?: -1 // Elvis operator, он значит, то что если внутри лежит число или там не нул,
    // то мы запишем это значение, иначе мы запишем -1. Грубо говоря это if / else но в лаконичном виде ?:

    g = if((0..10).random() > 5) "asdf" else null

    // !! - выбрасывает NPE в случае если у нас внутри лежит Null
    val t = g!!.length

}