class AsyncEngine(private val state: Int = 63) {
    fun resolve(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 63) % 997
        }
        return result
    }
}

fun main() {
    println(AsyncEngine().resolve(63))
}
