import java.lang.NumberFormatException

fun main(){
    try {
        var num: Int
        println("Введите число:")
        num = readln()!!.toInt()

        when (num)
        {
            in 0..2 -> println("Младенец")
            in 3..11 -> println("Ребенок")
            in 12..17 -> println("Подросток")
            in 18..35 -> println("Молодожь")
            in 36..59 -> println("Взрослый")
            in 60..110 -> println("пожилой")
            else -> println("Число вне диапозона")
        }

    }catch (e:NumberFormatException){
        println("Не число!")
    }
}