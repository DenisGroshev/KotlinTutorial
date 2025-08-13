fun main() {
    val child = Person("Tom", "Jones", 5)
    val p1 = Person("Denis", "Groshev", 24, child)

    var rectangle = Rectangle(5.0, 5.0)
    var rectangle1 = Rectangle(5.0, 5.5)

    println(rectangle.high.equals(rectangle1.high))

    println(p1.age)
}
// Primary Constructor
class Person(val firstName: String,
             val lastName: String,
             var age: Int) {
    var children: MutableList<Person> = mutableListOf()

    init {
        println("Person is created ${firstName}")
    }

    constructor(firstName: String, lastName: String, age: Int, child: Person):
            this(firstName, lastName, age) {
        children.add(child)

    }
// Constructor without args
    constructor():
    this("","",-1)
 }

data class Rectangle(val high: Double,
    val length: Double){
    var perimeter = (high + length) * 2

    var test = 1
        get() = field + 1
        set(value) {
            if(value == 0) "Negative value"
            field = value
        }
    fun area() = high * length
}

