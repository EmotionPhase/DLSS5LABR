class StreamDispatcher(private val state: Int = 63) {
    fun load(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 63) % 997
        }
        return result
    }
}

fun main() {
    println(StreamDispatcher().load(63))
}
