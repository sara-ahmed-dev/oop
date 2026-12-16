package shapes

abstract class Shape(
    var color: String
) {
    abstract fun getArea(): Double

    override fun toString(): String {
        return "Color: $color"
    }
}
class Rectangle(
    var length: Int,
    var width: Int,
    color: String
) : Shape(color) {
    override fun getArea(): Double {
        return (length * width).toDouble()
    }
    override fun toString(): String {
        return "shapes.Rectangle: length = $length, width = $width, color = $color"
    }
}
class Triangle(
    var base: Int,
    var height: Int,
    color: String
) : Shape(color) {
    override fun getArea(): Double {
        return 0.5 * base * height
    }
    override fun toString(): String {
        return "shapes.Triangle: base = $base, height = $height, color = $color"
    }
}
fun main() {
    val rectangle = Rectangle(5, 4, "Blue")
    val triangle = Triangle(6, 3, "Red")
    println(rectangle)
    println("Area: ${rectangle.getArea()}")
    println("--------------------")
    println(triangle)
    println("Area: ${triangle.getArea()}")
    println("--------------------")
    val shapes: List<Shape> = listOf(rectangle, triangle)
    for (shape in shapes) {
        println(shape)
        println("Area: ${shape.getArea()}")
    }
}
