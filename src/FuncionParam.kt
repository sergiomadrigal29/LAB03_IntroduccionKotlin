//Ejercicio 9: Practica de funcion con parametros



fun main(arg: Array<String>) {
    ingresarDinero(400.52f)
    retirarSaldo(350.62f)
}

 //Funciones que reciben un parametro
 fun ingresarDinero(cant : Float){
     sald += cant
     println("Se ha ingredaso $cant $moneda")
     //kotlin lee las funciones y variables globales que se
     //encuentran en otras clases libres por eso
     //me permite llamar a mostrarSaldo el cual pertenece
     //al archivo ProgramModular y las variables
     mostrarSaldo()
 }

fun retirarSaldo(cant : Float){
    sald -= cant
    println("Se ha retirado $cant $moneda")
    mostrarSaldo()
}

