import java.lang.NumberFormatException

fun main(){
    try {
        var m: Int
        var n: Int
        println("Введите вес первого пакета с рисом:")
        m = readln()!!.toInt()
        println("Введите вес второго пакета с рисом:")
        n = readln()!!.toInt()

        when
        {
            m > n -> println("Первый пакет с рисом тяжелее второго")
            n > m -> println("Второй пакет с рисом тяжелее первого")
            else -> println("Вес пакетов одинаковый")
        }


    }catch (e:NumberFormatException){
        println("Не число!")
    }
}