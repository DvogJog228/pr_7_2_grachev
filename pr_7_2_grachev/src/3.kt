fun main()
{
    println("Введите коэффиценты a, b, c первого уравнения (ax + by = c):")
    val a = readLine()!!.toDouble()
    val b = readLine()!!.toDouble()
    val c = readLine()!!.toDouble()

    println("Введите коэффиценты d, e, f второгоуравнения (dx + ey = f):")
    val d = readLine()!!.toDouble()
    val e = readLine()!!.toDouble()
    val f = readLine()!!.toDouble()

    val det = a * e - b * d

    if (det == 0.0)
    {
        if (a * f == d * c && b * f == e * c)
        {
            println("Система имеет бесконечно много решений")
        }
        else
        {
            println("Система не имеет решений")
        }

    }
    else
    {
        val x = (c * e - b * f) / det
        val y = (a * f - c * d) / det

        println("Решение системы:")
        println("x = $x")
        println("y = $y")
    }
}