package org.iesra.revilofe

import org.iesra.revilofe.un4.eje4_4.reverse

abstract class Pila<T>(vararg datos: T) : List<T>
{
//    constructor(datos: List<T>) : this() {
//        var pila: List<T> = datos
//    }

    private var pila: MutableList<T> = mutableListOf(datos) as MutableList<T>

    fun Tope(): T
    {
        if (pila.isEmpty()) throw NoSuchElementException()

        return pila[pila.size - 1]
    }

    fun Push(dato: T) = pila.add(dato)

    fun Pop()
    {
        if (pila.isEmpty() || ) throw NoSuchElementException()


    }
}


fun main() {
    val numbers = listOf("one", "two", "three", "four")
    val numbersRev = reverse(numbers)

    if (listOf("four", "three", "two", "one") != numbersRev) {
        println("Error")
    } else {
        println("Correcto")
    }

    println(numbersRev)
}
