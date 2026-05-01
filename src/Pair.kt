fun main(args: Array<String>) {

    val (x, y) = bigSmall(5, 3)

    println("Nilai x = $x")
    println("Nilai y = $y")
}

fun bigSmall(a: Int, b: Int): Pair<Int, Int> {
    return if (a > b) {
        Pair(a, b)
    } else {
        Pair(b, a)
    }
}