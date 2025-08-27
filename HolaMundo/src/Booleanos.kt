fun main (args: Array<String>) {
    val llueve: Boolean = true
    val bublado: Boolean = true
    val haceFrio: Boolean = true

    if (llueve || haceFrio) {
        println("no voy a salir")
    }

    if (bublado && haceFrio) {
        println("seguramente va a llover")
    }

    if (!llueve)
        println("no necesito la sombrilla")
}