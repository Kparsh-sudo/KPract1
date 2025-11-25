import java.lang.Exception

fun main(args: Array<String>) {
    val amount = try {
        readln().toDouble()
    } catch (e: Exception){
        0.0
    }
    println("Комимисия от ${amount} составит ${Comisia(amount)}")
}

fun Comisia(n: Double): Double{
    return when {

        n in 50.0..100.0 -> 35.0
        n in 101.0..Double.MAX_VALUE && n * 0.075 > 35 -> n * 0.075
        n in 101.0..Double.MAX_VALUE && n * 0.075 < 35 -> 35.0
        else ->  0.0
    }
}