import java.lang.NumberFormatException

fun main(){
    try {
        var x: Double
        var result: Double
        println("Введите число:")
        x = readln()!!.toDouble()

        when
        {
            x > 3 -> println("Ответ: F(x) = " + (-3 * x + 9))
            x <= 3 -> println("Ответ: F(x) = " + ((x*x*x)/((x*x)+8)))
        }





    }catch (e:NumberFormatException){
        println("Не число!")
    }
}