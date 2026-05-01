fun main(args: Array<String>) {
    returnLoop()
}

fun returnLoop(){
    for(x in 1..10) {
        if(x > 5) return
        print("$x ")
    }
}