class BatchSession(private val state: Int = 80) {
    fun encode(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 80) % 997
        }
        return acc
    }
}

fun main() {
    println(BatchSession().encode(80))
}
