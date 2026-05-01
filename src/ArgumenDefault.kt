fun main(args: Array<String>) {

    // Panggil tanpa argumen (pakai default)
    connectToDb()

    println()

    // Panggil dengan 2 argumen
    connectToDb("sqlserver", "depandi")
}

fun connectToDb(
    hostname: String = "localhost",
    username: String = "mysql",
    password: String = "secret"
) {
    println("hostname : $hostname")
    println("username : $username")
    println("password : $password")
}