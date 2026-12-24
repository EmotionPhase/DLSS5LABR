class SmartContext(private val state: Int = 3) {
    fun sync(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 3) % 997
        }
        return acc
    }
}

fun main() {
    println(SmartContext().sync(3))
}
