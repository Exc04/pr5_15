import java.lang.NumberFormatException

fun main(){
    try {
        var num: Int
        var A: Int
        var ed: Int
        var des: Int
        var sto: Int
        var proizved: Int
        println("Введите число:")
        num = readln()!!.toInt()
        println("Введите цифру:")
        A = readln()!!.toInt()

        ed = num % 10
        des = (num / 10) % 10
        sto = (num / 100) % 100

        proizved = ed * des * sto

        if ((proizved % A) == 0)
        {
            println("Произведение цифр числа $num кратно числу $A")
        }
        else {
            println("Произведение цифр числа $num не кратно числу $A")
        }





    }catch (e:NumberFormatException){
        println("Не число!")
    }
}