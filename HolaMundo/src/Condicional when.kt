fun main (args: Array<String>) {
    var contrasena = "fffjhfjgjgjiulhigil"

    when (contrasena.length) {
        0 -> println("Contrasena vacia")
        in 1..4 -> println("Contrasena  muy debil")
        in 5..8 -> println("Contrasena debil")
        else -> println("Contrasena segura")
    }

    esPar(6667)
}

fun esPar (numero:Int) = when(numero % 2){
    0 -> println("El numero es par")
    else -> println("El numero es imparr")
}