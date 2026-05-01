fun main(args: Array<String>) {

    println("Example of Break and Continue in For-Loop")

    for (x in 1..10) {

        if (x == 7) {
            break
        }

        if (x == 3) {
            continue
        }

        print("$x ")
    }

    println()
}