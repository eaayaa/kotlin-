package tp10


fun additionner(a: Int, b: Int, callback: (Int) -> Unit) {
    val resultat = a + b
    callback(resultat)
}

fun main() {

    additionner(5, 7) { somme ->
        println("✅ Le résultat de l'addition est : $somme")
    }
}
