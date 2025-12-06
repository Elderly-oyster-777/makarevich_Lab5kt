fun main() {
    val calculator = GeometryCalculator()

    println("=== ГЕОМЕТРИЧЕСКИЙ КАЛЬКУЛЯТОР ===")

    println("\n=== ПРЯМОУГОЛЬНИКИ ===")
    calculator.rectangleInfo(4, 5)
    calculator.rectangleInfo(3, 6)

    println("\n=== ТРЕУГОЛЬНИКИ ===")
    calculator.triangleInfo(3, 4, 5)
    calculator.triangleInfo(5, 5, 5)
    calculator.triangleInfo(2, 3, 4)

    println("\n=== ОКРУЖНОСТИ ===")
    calculator.circleInfo(5.0)
    calculator.circleInfo(10.0)
}