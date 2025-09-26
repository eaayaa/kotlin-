package tp10

class Personne {
    lateinit var name: String
    val description: String by lazy { "Nom: $name" }
}

fun main() {
    val p = Personne()

    try {
        println("Avant initialisation : ${p.description}")
    } catch (e: Exception) {
        println("Erreur : name n'est pas encore initialisé")
    }

    p.name = "Aya"
    println("Après initialisation : ${p.description}")
}
