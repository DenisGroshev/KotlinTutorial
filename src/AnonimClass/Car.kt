package AnonimClass

import kotlin.random.Random.Default.nextInt

class Car(override var name: String = "Car"): Vehicle(name) {
    override fun drive() {
        println("Car is driving")
    }
    fun startEngine(): Boolean {
        println("Start engine")
        return true
    }

}