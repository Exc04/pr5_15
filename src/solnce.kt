import java.lang.NumberFormatException

fun main(){
    try {
        var num: Int
        var num2: Int
        println("Введите первое число:")
        num = readln()!!.toInt()
        println("Введите второе число:")
        num2 = readln()!!.toInt()

        if (num > num2)
        {
            num += 1
            println("Первое число больше: $num")
        }
        else{
            if (num2 > num)
            {
                num2 += 1
                println("Второе число больше: $num2")
            }
            else
            {
                num = (num * num * num)
                println("Числа равны: $num")
            }
        }

    }catch (e:NumberFormatException){
        println("Не число!")
    }
}