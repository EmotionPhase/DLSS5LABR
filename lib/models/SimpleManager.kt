class AtomicSession(private val state: Int = 79) {
    fun build(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 79) % 997
        }
        return acc
    }
}

fun main() {
    println(AtomicSession().build(79))
}
