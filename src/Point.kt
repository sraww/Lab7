class Point(val x: Int, val y: Int) {
    constructor(value: Int) : this(value, value)
}
fun main() {
    val first = Point(3, 7)
    val second = Point(5)
    println("${first.x}, ${first.y}")
    println("${second.x}, ${second.y}")
}