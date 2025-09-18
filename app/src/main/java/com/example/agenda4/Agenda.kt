package com.example.agenda4


fun main() {
    val miAgenda = Agenda()
    var opcion: Int

    do {
        println("\nAGENDA")
        print("Elige una opción: ")
        println("1. Añadir nuevo contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir")

        opcion = try {
            readLine()?.toInt() ?: 0
        } catch (e: NumberFormatException) {
            0
        }

        when (opcion) {
            1 -> {
                print("Ingresa el nombre del contacto: ")
                val nombre = readLine() ?: ""
                print("Ingresa el número de teléfono: ")
                val telefono = readLine() ?: ""
                miAgenda.agregarContacto(nombre, telefono)
            }
            2 -> {
                miAgenda.mostrarTodosLosContactos()
            }
            3 -> {
                print("Ingresa el nombre del contacto a buscar: ")
                val nombreBusqueda = readLine() ?: ""
                val contactoEncontrado = miAgenda.buscarContacto(nombreBusqueda)

                if (contactoEncontrado != null) {
                    println("Contacto encontrado:")
                    println("Nombre: ${contactoEncontrado.nombre}")
                    println("Teléfono: ${contactoEncontrado.telefono}")
                } else {
                    println("No se encontró el contacto '$nombreBusqueda'.")
                }
            }
            4 -> {
                println("Saliendo del programa. ¡Hasta luego!")
            }
            else -> {
                println("Opción no válida. Por favor, elige un número del 1 al 4.")
            }
        }
    } while (opcion != 4)
}