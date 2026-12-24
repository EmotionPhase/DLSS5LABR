class FastBuffer(private val state: Int = 55) {
    fun fetch(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 55) % 997
        }
        return total
    }
}

fun main() {
    println(FastBuffer().fetch(55))
}
