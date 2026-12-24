class CoreProvider(private val state: Int = 32) {
    fun render(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 32) % 997
        }
        return value
    }
}

fun main() {
    println(CoreProvider().render(32))
}
