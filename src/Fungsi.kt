fun main(args: Array<String>) {
    displayMessage("Hello", 3)
}

fun displayMessage(msg: String, count: Int) {
    for(i in 1..count) println(msg)
}