fun main()
{
    println("введите a и b (a < b):")
    val a = readLine()!!.toDouble()
    val b = readLine()!!.toDouble()
    println("введите c и d (c < d):")
    val c = readLine()!!.toDouble()
    val d = readLine()!!.toDouble()
    println("введите x:")
    val x = readLine()!!.toDouble()

    val in1 = x in a..b
    val in2 = x in c..d
    val inBoth = in1 && in2

    when
    {
        inBoth -> println("x принадлежит общей чисти отрезков")
        in1 -> println("x принадлежит только отрезку")
        in2 -> println("x принадлежит только второму отрезку")
        else -> println("x не принимает ни одного отрезка")
    }
}