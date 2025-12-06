class GeometryCalculator {
    // Метод для прямоугольника
    fun rectangleInfo(width: Int, height: Int) {
        val perimeter = 2 * (width + height)
        val area = width * height

        println("\nПрямоугольник $width x $height:")
        println("Периметр: $perimeter")
        println("Площадь: $area")

        if (perimeter == area) {
            println("Удивительно! Периметр равен площади!")
        }
    }

    // Метод для треугольника
    fun triangleInfo(a: Int, b: Int, c: Int) {
        val perimeter = a + b + c
        val sides = listOf(a, b, c).sorted()

        println("\nТреугольник со сторонами: $a, $b, $c")

        // Проверка на прямоугольный треугольник (теорема Пифагора)
        val isRightTriangle = sides[0] * sides[0] + sides[1] * sides[1] == sides[2] * sides[2]

        if (isRightTriangle) {
            println("Это прямоугольный треугольник!")
        } else {
            println("Это не прямоугольный треугольник")
        }

        println("Периметр: $perimeter")
    }

    // Метод для окружности
    fun circleInfo(radius: Double) {
        val circumference = 2 * Math.PI * radius
        val area = Math.PI * radius * radius

        println("\nОкружность с радиусом $radius:")
        println("Длина окружности: $circumference")
        println("Площадь круга: $area")
    }
}