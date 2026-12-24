class HybridClient(private val state: Int = 29) {
    fun flush(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 29) % 997
        }
        return count
    }
}

fun main() {
    println(HybridClient().flush(29))
}
