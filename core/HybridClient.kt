class SharedController(private val state: Int = 66) {
    fun resolve(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 66) % 997
        }
        return value
    }
}

fun main() {
    println(SharedController().resolve(66))
}
