package tp10

class AlphabetPrinter : Runnable {
    override fun run() {
        for (c in 'A'..'Z') {
            println(c)
            Thread.sleep(500)
        }
    }
}

fun main() {
    val thread = Thread(AlphabetPrinter())
    thread.start()
}
