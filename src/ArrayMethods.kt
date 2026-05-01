fun main(args: Array<String>) {
    val simpsonsA = arrayOf("Homer", "Marge", "Bart", "Lisa", "Meggie")
    simpsonsA.sort()
    for (simpson in simpsonsA) print(simpson + ' ')

    val simpsonsB = arrayOf("Homer", "Marge", "Bart", "Lisa", "Meggie")
    val simpsons_sorted = simpsonsB.sortedArray()
    for (simpson in simpsons_sorted) print(simpson + ' ')

    val simpsonsC = arrayOf("Homer", "Marge", "Bart", "Lisa", "Meggie")
    simpsonsC.sort()
    simpsonsC.reverse()
    for (simpson in simpsonsC) print(simpson + ' ')

    val simpsonsD = arrayOf("Homer", "Marge", "Bart", "Lisa", "Meggie")
    val position = simpsonsD.indexOf("Lisa")
    println(position)

    val simpsonsE = arrayOf("Homer", "Marge", "Bart", "Lisa", "Meggie")
    println(simpsonsE.size)
    println(simpsonsE.min())
    println(simpsonsE.max())
    println(simpsonsE.first())
    println(simpsonsE.last())
    println(simpsonsE.contains("Marge"))
}