class StreamController(private val state: Int = 35) {
    fun run(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 35) % 997
        }
        return value
    }
}

fun main() {
    println(StreamController().run(35))
}
