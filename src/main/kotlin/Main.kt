import java.lang.Exception
import javax.swing.plaf.DesktopIconUI

fun main(args: Array<String>) {
    val sum = readln().toDouble()
    val post = readln().toBoolean()
    val message = "Покупатель заплатил $sum и он "+ if (post) "является постоянным: " + "скидка ${skidka(sum, post)}, итого ${sum-skidka(sum, post)}" else "не является постоянным: "+ "скидка ${skidka(sum, post)}, итого ${sum-skidka(sum, post)}"
    println(message)
}

fun skidka(n:Double, a:Boolean) :Double{
    var skid:Double  = when{
        n in 0.0..1000.0 ->0.0
        n in 1001.0..10000.0 -> 100.0
        n in 10001.0..Double.MAX_VALUE ->n * 0.05
        else ->0.0
    }
    if (a) {
        skid += n * 0.01
        return skid
    }
    else{
        return skid
    }
}