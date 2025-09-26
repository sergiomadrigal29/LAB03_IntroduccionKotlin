//Ejercicio 8: Practica de programacion  modular
//A traves de funciones

var sald: Float = 300.54f
var sueld: Float = 764.82f

fun main(arg: Array<String>) {

    println("Pruebas Funciones")
    mostrarSaldo()
    ingresarSueldo()
}

fun mostrarSaldo(){
    println("Tienes $sald $moneda")
}

fun ingresarSueldo(){
    sald += sueld
    println("Se ha ingresado tu sueldo de $sueld $moneda")
    mostrarSaldo()
}