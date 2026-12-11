fun main() {
    val dades = mutableListOf<DadesPersona>(DadesPersona(
        "Antoni", "Fernandez", "antoni.fernandez@gmail.com", 23, Genere.MASCULÍ
    )
    )
}

fun afegirPersona(persona: DadesPersona, dades: MutableList<DadesPersona>): Boolean {
    return dades.add(persona)
}

fun mostrarPersones(dades: MutableList<DadesPersona>){
    for (persona in dades){
        println(persona)
    }
}

fun buscarPersonaCorreuElectronic(correu: String, dades: MutableList<DadesPersona>): Boolean{
    for(persona in dades) {
        if (persona.correuElectronic.equals(correu, ignoreCase = true)) {
            return true
        }
    }
        return false
}

fun calcularEdatMitjana(dades: MutableList<DadesPersona>): Double {
    if (dades.isEmpty()) {
        return 0.0
        }
    var sumaEdats = 0
    for (persona in dades) {
        sumaEdats += persona.edat
    }
    return sumaEdats.toDouble() / dades.size
}

fun hiHaMenor(dades: MutableList<DadesPersona>): Boolean{
    for(persona in dades){
        if(persona.edat < 18){
            return true
        }
    }
    return false
}