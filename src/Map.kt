fun main(){
    val numbersMap = mapOf("key1" to 1, "key2" to 2)
    println(numbersMap["key1"])

    val mutableMap = mutableMapOf("one" to 1)
    mutableMap["one"] = 11
    println(mutableMap)
}