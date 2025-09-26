//Ejercicio 5: Practica de la estructura de control if

fun main(Args : Array<String>) {
    var saldo: Float = 300.54f
    var entero: Int = 62
    var sueldo: Float = 764.82f
    var nombre:String ="Maria"
    var vip:Boolean = true
    var saludo = "Hola " + nombre
    var inical: Char ='J'

    println(saludo)

    //Estructura de control
    if(vip == true) saludo += ", te queremos"
    else saludo += ", quieres ser vip? pasa la cuota"

    println(saludo)

    val fecha = "11/09/2025"
    var mes = fecha.subSequence(3,5).toString().toInt()

    //La estructura when es un switch  que permite evaluar
    //si el digito esta dentro de cierto rango sin necesidad de un if anidado que es mas complejo
    // y menos eficiente
    when (mes){
        1 -> println("Enero Super oferta del 7% de interes")
        2,3 -> println("En invierno no hay ofertas de inversiones")
        4,5,6 -> println("En primavera hay ofertas de inversiones con el 1.5% de interes")
        7,8,9 -> println("En verano hay ofertas de inversiones con el 2.5% de interes")
        10,11,12 -> println("En otoño hay oferta de inversiones con el 3.5% de inters")
        else -> println("La fecha es incorrecta")
    }

}