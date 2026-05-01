fun main(args: Array<String>) {
    val a = readLine()!!.toDouble()
    val b = readLine()!!.toDouble()
    val choice = readLine()!!.toInt()

    var result = 0.0

    if (choice == 1) result = a + b
    else if (choice == 2) result = a - b
    else if (choice == 3) result = a * b
    else if (choice == 4) result = a / b

    println(result)
}