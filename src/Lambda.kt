fun main(args: Array<String>) {
    val mylambda :(String)->Unit = {s:String->print(s)}
    mylambda("Hello")
}