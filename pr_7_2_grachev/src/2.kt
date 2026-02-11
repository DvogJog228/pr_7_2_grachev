fun main()
{
    println("введите размеры отверстия A и B:")
    val (A, B) = List(2) { readLine()?.toDoubleOrNull()?: return}

    println("введите размеры кирпича x, y, z:")
    val (x, y, z) = List(3) { readLine()?.toDoubleOrNull()?: return}

    val (h1, h2) = listOf(A, B).sorted()
    val brickSides = listOf(x, y, z).sorted()

    val passes = brickSides[0] <= h1 && brickSides[1] <= h2
    println("Кирпич ${if (passes) "проходит" else "Не проходит"} через отверстие")
}