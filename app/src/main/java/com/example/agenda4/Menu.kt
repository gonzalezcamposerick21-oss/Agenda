package com.example.agenda4

class Agenda {
    private val contactos = mutableListOf<Contacto>()

    fun agregarContacto(nombre: String, telefono: String) {
        val nuevoContacto = Contacto(nombre, telefono)
        contactos.add(nuevoContacto)
        println("Contacto '$nombre' añadido con éxito.")
    }

    fun mostrarTodosLosContactos() {
        if (contactos.isEmpty()) {
            println("No hay contactos en la agenda.")
        } else {
            println("\n--- Lista de Contactos ---")
            contactos.forEach { contacto ->
                println("Nombre: ${contacto.nombre} - Teléfono: ${contacto.telefono}")
            }
        }
    }

    fun buscarContacto(nombre: String): Contacto? {
        return contactos.find { it.nombre.equals(nombre, ignoreCase = true) }
    }
}
