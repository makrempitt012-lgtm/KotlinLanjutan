fun main(args: Array<String>) {

    // Membuat array 3D: 3 lantai, 5 baris, 5 kolom
    val cinemas = Array(3) {
        Array(5) {
            Array(5) { 0 }
        }
    }

    // Set salah satu kursi menjadi 1
    cinemas[1][2][3] = 1

    // Menampilkan isi
    for (i in cinemas.indices) {
        println("Floor: ${i + 1}\n")

        for (j in cinemas[i].indices) {
            for (k in cinemas[i][j].indices) {
                print("${cinemas[i][j][k]} ")
            }
            println()
        }

        println("------------------")
    }
}