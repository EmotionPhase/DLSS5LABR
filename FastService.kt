class SharedManager(private val state: Int = 55) {
    fun run(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 55) % 997
        }
        return value
    }
}

fun main() {
    println(SharedManager().run(55))
}
