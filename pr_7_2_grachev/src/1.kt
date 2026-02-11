fun main()
{
    println("Введите первое число:")
    val a = readLine()?.toDoubleOrNull()

    println("Введите второе число:")
    val b = readLine()?.toDoubleOrNull()

    if (a == null || b == null)
    {
        println("Ошибка: введите корректные числа")
        return
    }

    println("\nИсходные значения:")
    println("a = $a, b = $b")

    val resultA = if (a <= b) 0.0 else a
    val resultB = b

    println("\nПосле преобразования:")
    println("a = $resultA, b = $resultB")

    if (a <= b)
    {
        println("Условие выполнено: $a <= $b,  поэтому a заменено на 0")
    }
    else
    {
        println("Условия не выполнено: $a > $b, числа оставлены без изменений")
    }
}