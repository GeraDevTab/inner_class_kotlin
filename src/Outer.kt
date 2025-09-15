class Outer {
    private val text = "Outer text"
    inner class Inner {
        fun show() = text
    }
}

fun main() {
    val inner = Outer().Inner()
    println(inner.show())
}