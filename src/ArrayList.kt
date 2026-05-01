fun main(args: Array<String>) {
    val arrayList = arrayListOf(1, 2, 3)
    arrayList += 9
    arrayList.reverse()
    arrayList -= 1
    arrayList += (1..5)
    println(arrayList)
}