package org.iesra.revilofe.un4.eje4_4

import java.util.NoSuchElementException // Importación necesaria

class Pila<T> : Iterable<T> {
    private val elementos = mutableListOf<T>()

    val size: Int
        get() = elementos.size

    fun isEmpty(): Boolean = elementos.isEmpty()

    fun pop(): T 
    {
        // Para que pase los test he puesto NoSuchElementException no deja con Exception de forma generica
        if (isEmpty()) throw NoSuchElementException("[ERROR] Pila Vacia") 
        return elementos.removeAt(elementos.size - 1)
    }

    fun peek(): T 
    {
        if (isEmpty()) throw NoSuchElementException("[ERROR] Pila vacia")
        return elementos[elementos.size - 1]
    }
    

    fun push(elemento: T) = elementos.add(elemento)
    
    override fun iterator(): Iterator<T> = iterator {
        for (i in elementos.size - 1 downTo 0) {
            /*
            * La unica forma que he encontrado de implementar la devolucion de un
            * objeto iterator usando for es con la funcion `yiled()` que automatiza la logica (a lo mejor no he ententido el ejercicio correctamente)
            * */
            yield(elementos[i])
        }
    }
}

fun <T> reverse(lista: List<T>): List<T> {
    val pila = Pila<T>()
    val listaInvertida = mutableListOf<T>()
    
    for (elemento in lista) { pila.push(elemento) }
    for (elemento in pila) { listaInvertida.add(elemento) }

    return listaInvertida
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