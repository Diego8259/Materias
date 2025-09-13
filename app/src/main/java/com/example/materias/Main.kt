package com.example.materias

fun main() {
    val analizador = AnalizadorCalificaciones()

    println("===Ingreso de calificaciones===")
    for (i in 1..7) {
        print("Ingresa la calificacion #$i:")
        val calificacion = readln().toFloat()
        analizador.agregarCalificacion(calificacion)
    }
    println("\n===Resultados de calificaciones ===")
    println("Promedio final: ${analizador.calcularPromedio()}")
    println("Materias aprobadas:${analizador.contarAprobadas()}")
    println("Materias reprobadas:${analizador.contarReprobadas()}")
    println("Calificacion mas alta:${analizador.obtenerCalificacionMaxima()}")
    println("Calificacion mas baja: ${analizador.obtenerCalificacionMinima()}")
}