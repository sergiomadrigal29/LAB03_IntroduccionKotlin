//Ejercicio 3: Practica de operadores de calculo

fun main(array: Array<String>) {

    val a:Int = 5 + 5 //Operador de suma
    val b:Int = 10 - 2 //Operador de resta
    val c:Int = 3 * 4 //Operador de multiplicacion
    val d:Int = 10 / 5 //Operador de division
    val e:Int = 10 % 3 //Operador de modulo /almacena el resto
    val f:Int = 10 / 6 //Division infinita se queda con la parte entera

    var aPreInc: Int = 5
    var bPreInc: Int = 5
    var cPostInc: Int = 5
    var dPostInc: Int = 5

    //Operaciones normales
    println("Operaciones Tradicionales")
    println(a)
    println(b)
    println(c)
    println(d)
    println(e)
    println(f)

    println("Operaciones Pre Incremento A")
    println(aPreInc)
    println(++aPreInc)
    println(aPreInc)

    println("Operaciones Pre Decremento B")
    println(bPreInc)
    println(--bPreInc)
    println(bPreInc)

    println("Operaciones Post Incremento C")
    println(cPostInc)
    println(cPostInc++)
    println(cPostInc)

    println("Operaciones Post Decremento D")
    println(dPostInc)
    println(dPostInc--)
    println(dPostInc)
}