import kotlin.math.sqrt
open class GeometricObject(
    var color: String = "white",
    var filled: Boolean = false
){
    open override fun toString(): String {
        return "Color: $color, Filled: $filled"
    }
}
class Triangle(
    val side1: Double = 1.0,
    val side2: Double = 1.0,
    val side3: Double = 1.0,
    color: String = "white",
    filled: Boolean = false
) : GeometricObject(color, filled){
    fun getArea(): Double {
        val s = (side1 + side2 + side3) / 2
        return sqrt(s * (s - side1) * (s - side2) * (s - side3))
    }
    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }
    override fun toString(): String {
        return "shapes.Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}
class Rectangle(
    val width: Double = 1.0,
    val height: Double = 1.0,
    color: String = "white",
    filled: Boolean = false
) : GeometricObject(color, filled){
    fun getArea(): Double {
        return width * height
    }
    fun getPerimeter(): Double {
        return 2 * (width + height)
    }
    override fun toString(): String {
        return "shapes.Rectangle: height = $height, width = $width"
    }
}
fun main(){
    val triangle = Triangle(3.0, 4.0, 5.0)
    println(triangle)
    println("Area: ${triangle.getArea()}")
    println("Perimeter: ${triangle.getPerimeter()}")
    println("--------------------")
    val rectangle = Rectangle(5.0, 3.0, "Blue", true)
    println(rectangle)
    println("Area: ${rectangle.getArea()}")
    println("Perimeter: ${rectangle.getPerimeter()}")
}
