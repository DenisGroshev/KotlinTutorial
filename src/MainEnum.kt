import Month.*
import Season.*

fun main() {
    val month = SEPTEMBER
    val season = when (month){
        DECEMBER, JANUARY, FEBRUARY -> WINTER
        MARCH, MAI, APRIL -> SPRING
        JUNE, JULY, AUGUST -> SUMMER
        SEPTEMBER, OCTOBER, NOVEMBER -> AUTUMN
    }

    println(season)
    println(month.tempAverage)
}
