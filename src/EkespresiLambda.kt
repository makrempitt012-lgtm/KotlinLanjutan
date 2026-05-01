fun main(args: Array<String>) {

    // Function biasa
    println(MyFunction("Rekayasa Perangkat Lunak"))

    // Lambda Function
    val myLambda: (String) -> Unit = { s: String ->
        print(s)
    }

    val v: String = "Jurusan Teknik Informatika"
    myLambda(v)

    // Inline / Higher-order function
    myFun(v, myLambda) // passing lambda sebagai parameter
}

fun MyFunction(x: String): String {
    val c: String = "Hey!! Welcome To --- "
    return c + x
}

fun myFun(a: String, action: (String) -> Unit) {
    println("\nHeyyy!!!")
    action(a) // memanggil lambda
}