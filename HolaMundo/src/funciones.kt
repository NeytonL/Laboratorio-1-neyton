fun main (args: Array<String>) {
    var titulo = "Las aventuras de "
    var subtitulo = "oscar"
    println(printheader(titulo, subtitulo))
    println(printfooter(titulo))
}


fun printheader(titulo: String, subtitulo: String) {
    println("Titulo: " + titulo)
    println("Subtitulo: " + subtitulo)
}


fun printfooter(titulo: String) : String {
    var nuevoTitulo = titulo
    nuevoTitulo = "las aventuras de pedro"

    return nuevoTitulo

}



