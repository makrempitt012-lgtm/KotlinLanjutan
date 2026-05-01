fun main(args: Array<String>){
    var cinema = arrayOf<Array<Int>>()

    for (i in 0..4) {
        var array = arrayOf<Int>()
        for (j in 0..4) {
            array += 0
        }
        cinema += array
    }

    for (array in cinema) {
        for (value in array) print("$value ")
        println()
    }

    cinema[2][2] = 1
}