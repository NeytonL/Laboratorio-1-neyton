fun main (args: Array<String>) {
    val nombre1 = "pepe"
    val nombre2 = "pepe2"

    getnombreLargo(nombre1, nombre2)
    getnombreLargo(nombre1, nombre2)
    getnombreLargoLargo3(nombre1, nombre2)

}

fun getnombreLargoLargo3(nombre1: String, nombre2: String) {
    var long = if (nombre1.length > nombre2.length) {
        nombre1
        println("El nombre mas largo es: $nombre1")
    }
    else{
        nombre2
        println("El nombre mas largo es: $nombre2")
    }
}


fun getnombreLargo(nombre1: String, nombre2: String) {
    var long = nombre2
    if (nombre1.length > nombre2.length) long = nombre1

    println("El nombre mas largo es: $long")
}


fun getnombreLargoLargo2(nombre1: String, nombre2: String) {
    var long = ""
    if (nombre1.length > nombre2.length){
        long = nombre1
    } else{
        long = nombre2
    }

    println("El nombre mas largo es: $long")
}