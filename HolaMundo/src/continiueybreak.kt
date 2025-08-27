fun main (args: Array<String>) {

    loop@ for (i in  1..10){
        for (j in 1..10){
            if (i == 5 && j == 5){
                println("Estamos a la mitad")
                break@loop
            } else
                println("i = $i, j = $j")

        }
    }
}