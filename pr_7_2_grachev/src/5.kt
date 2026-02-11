fun main()
{
    println("введите номер дня недели (1-7):")
    val day = readLine()!!.toInt()

    val isWeekend = day == 6 || day == 7
    println(if(isWeekend) "Выходной" else "Рабочий")
}