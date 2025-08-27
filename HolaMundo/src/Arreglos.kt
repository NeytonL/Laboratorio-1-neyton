fun main (args: Array<String>) {
    val arregloEntero: IntArray = intArrayOf(1,2,3,4,5)

    println(arregloEntero[0])

    val arregloImpares: IntArray = IntArray(10)

    println(arregloImpares[0])

    val arrayImp2: IntArray = IntArray(5) { 1 }
    println(arrayImp2[5])


    val  arrayImp3: IntArray = IntArray(5) { it * 2}

    println(arrayImp3[0])
    println(arrayImp3[1])


}