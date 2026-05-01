import kotlin.math.*

fun main(args: Array<String>) {

    // Constants
    println("Pi: $PI")
    println("e: $E")

    // Contoh fungsi matematika
    // min(), max(), round(), ceil(), floor(), truncate()
    val varDouble = 2.72
    val roundResult: Int = round(varDouble).toInt()
    println("Pembulatan round $varDouble adalah $roundResult")

    // pow() dan sqrt()
    println("Nilai 2 pangkat 3 adalah ${2.0.pow(3)}")

    // 8^(1/3)
    println("Nilai 8 pangkat 1/3 adalah ${8.0.pow(1.0 / 3.0)}")

    // Division
    val a = 5 / 2          // hasil: 2 (integer division)
    val b = 5.0 / 2        // hasil: 2.5
    val c = 5 / 2.0        // hasil: 2.5
    val d = 5.0 / 2.0      // hasil: 2.5

    // val e: Int = 5 / 2.0  // ERROR
    // val f: Double = 5 / 2 // diperbolehkan, hasil 2.0

    println("$a")
    println("$b")
    println("$c")
    println("$d")
}