fun main() {
    val dades = mutableListOf<DadesPersona>()
    var opcio: Int = 0
    do{
        print("\nBenvingut a Greenpeace")
        print("\nAfegeix les dades del nou integrant de Greenpeace")
        print("• 1. Afegir persona\n" +
                "• 2. Mostrar totes les persones\n" +
                "• 3. Buscar persona per correu electrònic\n" +
                "• 4. Calcular edat mitjana\n" +
                "• 5. Comprovar si hi ha algun menor\n" +
                "• 0. Sortir")
        opcio = readln().toInt()
        when(opcio){
            1 -> {
                println("Introdueix el nom:")
                val nom = readln()
                println("Introdueix el cognom")
                val cognom = readln()
                println("Introdueix el correu electronic")
                val correuElectronic = readln()
                println("Introdueix l'edat")
                val edat= readln().toInt()
                println("Introdueix el gènere: 1. Masculí, 2. Femení, 3. No binari, 4. Altres, 0. No especificar")
                val genere = readln().toInt()
                when(Genere? (val genereTriat: Genere? = when (genere) { 1 -> Genere.MASCULÍ ... else -> null }))
            }
        }
        }while(opcio != 0)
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