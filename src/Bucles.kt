//Ejercicio 7: Practica de bucle do while

fun main(arg: Array<String>) {

    var pin: Int = 1234
    var intent: Int = 0
    var clave_ing: Int = 1230

    do{
        println("Intento: " + intent);
        println("Ingrese el Pin: " + pin)
        println("Clave ingresada: " + clave_ing)
        intent++
    }while(intent < 3 && clave_ing != pin)

    if(intent == 3) println("Tarjeta Bloqueda")
}