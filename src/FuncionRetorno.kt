//Ejercicio 10: Practica de funciones que rretornan un valor

fun main(args : Array<String>){
    retirarDinero(60.8f)
}

//Funciones que retornan un valor
fun retirarDinero(cant: Float){
    if(verificarCant(cant)){
        sald -=cant
        println("Tienes $sald $moneda")
        mostrarSaldo()
    }
}

fun verificarCant(cant: Float):Boolean{
    if(cant > sald) return false
    else return true
}