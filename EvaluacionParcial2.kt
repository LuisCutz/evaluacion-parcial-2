package com.example.noactivity

/**
 * Project: NoActivity
 * From: com.example.noactivity
 * Created by: chich
 * On: 23/06/2026
 * All rights reserved: 2026
 */

val participantes = mutableListOf<String>()
val puntos = mutableListOf<MutableList<Double>>()

val categorias = arrayOf(
    "Leyenda",
    "Experto",
    "Competidor",
    "Novato"
)

fun main() {
    while (true) {
        mostrarMenu()
        val opcion: Int? = readln().toIntOrNull()

        when (opcion) {
            1 -> {
                println("""
                    === REGISTRAR PARTICIPANTE ===
                    Ingrese el nombre del participante: 
                """.trimIndent())
                var nombreParticipante = readln().trim().lowercase()

                while (nombreParticipante.isEmpty() || existeParticipante(nombreParticipante)) {
                    if (nombreParticipante.isEmpty()) {
                        println("El nombre no puede estar vacío, ingrese un nombre: ")
                    } else {
                        println("El participante ya está registrado, ingrese otro nombre: ")
                    }
                    nombreParticipante = readln().trim().lowercase()
                }

                participantes.add(nombreParticipante)
                puntos.add(mutableListOf())
                println("Participante '$nombreParticipante' registrado exitosamente")
            }

            2 -> {
                if (participantes.isEmpty()) {
                    println("""
                        Aún no hay participantes registrados. Registre al menos uno en la opción 1.
                        Regresando al menú principal...
                    """.trimIndent())
                    continue
                }

                println("""
                    === REGISTRAR PUNTOS ===
                    Participantes registrados:
                    $participantes
                    Ingrese el nombre del participante: 
                """.trimIndent())
                val nombreParticipante = readln().trim().lowercase()

                if (!existeParticipante(nombreParticipante)) {
                    println("Registro inválido, el participante no existe. Regresando al menú principal...")
                    continue
                }

                val index = participantes.indexOf(nombreParticipante)
                println("Ingrese la cantidad de puntos para $nombreParticipante: ")

                val cantidadPuntos = readln().toDoubleOrNull()?: 0.0
                if (cantidadPuntos <= 0) {
                    println("Registro inválido, el monto debe ser superior a 0. Regresando al menú principal...")
                    continue
                }

                puntos[index].add(cantidadPuntos)
                println("$cantidadPuntos puntos agregados a $nombreParticipante exitosamente")
            }

            3 -> {
                if (participantes.isEmpty()) {
                    println("""
                        Aún no hay participantes registrados. Registre al menos uno en la opción 1.
                        Regresando al menu principal...
                    """.trimIndent())
                    continue
                }

                var nombreParticipante:String? = null

                println("Ingrese el nombre del participante: ")
                nombreParticipante = readln().trim().lowercase()
                val index = participantes.indexOf(nombreParticipante)

                if (index == -1) {
                    println("El participante no existe, regresando al menu principal...")
                    continue
                }

                val totalPuntos: Double = puntos[index].sum()

                println("""
                    === CONSULTAR PARTICIPANTE ===
                    Nombre: $nombreParticipante
                    Puntos acumulados: $totalPuntos
                """.trimIndent())
                mostrarCategoria(totalPuntos)
            }

            4 -> {
                if (participantes.isEmpty()) {
                    println("""
                        Aún no hay participantes registrados. No hay estadisticas para mostrar.
                        Regresando al menu principal...
                    """.trimIndent())
                    continue
                }

                val cantidadParticipantes: Int = participantes.size
                val totalPuntosAcumulados: Double = puntos.sumOf { it.sum() }
                val promedioPuntosPorParticipante: Double = calcularPromedio(totalPuntosAcumulados, cantidadParticipantes)

                val nombreMayorCantidadPuntos: Int? = puntos.indices.maxByOrNull { puntos[it].sum() }
                val mayorCantidadPuntos: Double? = puntos.maxOfOrNull { it.sum() }

                val nombreMenorCantidadPuntos: Int? = puntos.indices.minByOrNull { puntos[it].sum() }
                val menorCantidadPuntos: Double? = puntos.minOfOrNull { it.sum() }

                var leyenda = 0
                var experto = 0
                var competidor = 0
                var novato = 0

                for (cantidadPuntos in puntos) {
                    val total = cantidadPuntos.sum()
                    if (total >= 1000) leyenda++
                    else if (total >= 500) experto++
                    else if (total >= 200) competidor++
                    else novato++
                }

                println("""
                    ===== ESTADISTICAS DEL TORNEO =====

                    Cantidad total de participantes: $cantidadParticipantes
                    Total de puntos acumulados: $totalPuntosAcumulados
                    Promedio de puntos por participante: $promedioPuntosPorParticipante
                    --------------------------------
                    Participante con mayor cantidad de puntos
                    Nombre: ${nombreMayorCantidadPuntos?.let { participantes[it] }}
                    Puntos acumulados: $mayorCantidadPuntos
                    --------------------------------
                    Participante con menor cantidad de puntos
                    Nombre: ${nombreMenorCantidadPuntos?.let { participantes[it] }}
                    Puntos acumulados: $menorCantidadPuntos
                    --------------------------------
                    Conteo por categorias
                    Leyenda: $leyenda
                    Experto: $experto
                    Competidor: $competidor
                    Novato: $novato
                """.trimIndent())
            }

            5 -> {
                println("¿Estas seguro de salir? (S/N)")
                val confirmacion: Char = readln().uppercase().first()

                if (confirmacion == 'S') {
                    return
                } else if (confirmacion == 'N') {
                    continue
                } else {
                    println("Opcion no existente, regresando al menu principal...")
                }
            }

            6 -> {
                if (participantes.isEmpty()) {
                    println("""
                        Aún no hay participantes registrados para calcular un promedio destacado.
                        Regresando al menu principal...
                    """.trimIndent())
                    continue
                }

                val cantidadParticipantes: Int = participantes.size
                val totalPuntosAcumulados: Double = puntos.sumOf { it.sum() }
                val promedioPuntosPorParticipante: Double = calcularPromedio(totalPuntosAcumulados, cantidadParticipantes)

                println("\n=== PARTICIPANTES DESTACADOS ===")
                println("Promedio general de puntos: $promedioPuntosPorParticipante")
                println("Participantes que superan el promedio:")

                var huboDestacados = false
                for (i in participantes.indices) {
                    val puntosParticipante = puntos[i].sum()
                    if (puntosParticipante > promedioPuntosPorParticipante) {
                        println("- ${participantes[i]} (Puntos: $puntosParticipante)")
                        huboDestacados = true
                    }
                }
                if (!huboDestacados) {
                    println("Ningún participante supera el promedio general actual.")
                }
            }

            else -> println("Opcion no existente, ingrese una opcion del menú (1, 2, 3, 4, 5, 6)")
        }

    }
}

fun mostrarMenu() {
    println("""
        ===== SISTEMA DE GESTION DE PARTICIPANTES PARA UN TORNEO =====
        
        1. Registrar participante
        2. Registrar puntos
        3. Consultar participante
        4. Mostrar estadisticas del torneo
        5. Salir
        6. Mostrar participantes destacados
        
        Seleccione una opcion:
    """.trimIndent())
}

fun existeParticipante(nombre: String): Boolean {
    return participantes.contains(nombre)
}

fun mostrarCategoria(puntos: Double) {
    val categoria: String

    if (puntos >= 1000) {
        categoria = categorias[0] // "Leyenda"
    } else if (puntos >= 500) {
        categoria = categorias[1] // "Experto"
    } else if (puntos >= 200) {
        categoria = categorias[2] // "Competidor"
    } else {
        categoria = categorias[3] // "Novato"
    }

    println("Categoría: $categoria")
}

fun calcularPromedio(total: Double, cantidad: Int): Double {
    return if (cantidad == 0) 0.0 else total / cantidad
}