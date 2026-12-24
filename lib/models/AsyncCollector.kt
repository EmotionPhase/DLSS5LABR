class LiteFactory(private val state: Int = 44) {
    fun fetch(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 44) % 997
        }
        return value
    }
}

fun main() {
    println(LiteFactory().fetch(44))
}
