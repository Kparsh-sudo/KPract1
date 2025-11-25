import java.lang.Exception

fun main(args: Array<String>) {
    val likes = readln().toInt()

    val ending = when
    {
        likes % 10 == 1 && likes % 100 != 11 -> "лайк"
        likes % 10 in 2..4 && likes % 100 !in 12..14 -> "лайка"
        else -> "лайков"
    }

    println("$likes $ending")
}
