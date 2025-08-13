package AnonimClass

fun main() {
    travel(object : Vehicle("Bus") {
        override fun drive() {
            println("Bus is drivin'")
        }
    })

    val sportsman = Sportsman()
    sportsman.invokeWaterBoy(object : WaterBoy {
        override fun bringWater() {
            print("Water is here")
        }
    })
}

fun travel(vehicle: Vehicle) {
    vehicle.drive()
}