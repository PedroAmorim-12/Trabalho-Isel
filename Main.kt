const val SYMBOLS = "#%XO"
const val SIZE = SYMBOLS.length * 2
const val MAX_TRYS = SIZE + 1

fun main() {
    val secretPairs = generateSecretPairs()
    var showedPairs = generateAllHidden()
    var trys = 1
    startMessage()
    do {
        println(textOfTry(trys, showedPairs))
        val p1: Int = readPosition(1)
        val p2: Int = readPosition(2)
        if ( isValidPositions(p1, p2, showedPairs) ) {
            val view = showPositions(showedPairs, p1, p2, secretPairs)
            if (view[p1] == view[p2]) {
                showedPairs = view
                if (allReveal(showedPairs)) break
            }
            else printTemporarily(textOfTry(trys, view), 4)
            trys++
        } else println("Posições inválidas")
    } while( trys <= MAX_TRYS )
    endMessage(trys, secretPairs)
}


fun printTemporarily(text: String, seconds: Int) {
    print(text)
    Thread.sleep(seconds * 1000L)
    print("\r" + " ".repeat(text.length) + "\r")
}



fun generateSecretPairs(): List<Char> {
    val letrasduplicadas = toList(SYMBOLS)+toList(SYMBOLS)
    val listaRandomica = shuffle(letrasduplicadas)
    return listaRandomica
}
fun toList (str:String):List<Char> {
    var list = emptyList<Char>()
    for (letra in str) {
        list += letra
    }
    return list
}

fun shuffle (listaDuplicada:List<Char>):List<Char>{
    var elem = listaDuplicada
    var resultado = emptyList<Char>()
    while (elem.isNotEmpty()){
        val elemento = elem.random()
        resultado += elemento
        elem -= elemento
    }
    return resultado
}

fun generateAllHidden(): List<Char> {
    val hiddenString = "_".repeat(SIZE)
    return toList(hiddenString)
}

fun startMessage() {
    println("Foram gerados ${SYMBOLS.length} pares aleatórios de símbolos.")
    println("Vamos descobrir os pares em ${MAX_TRYS} tentativas!")
}

fun contains(list: List<Char> , ch : Char): Boolean {
    for (c in list){
        if (c == ch) return true
    }
    return false
}

fun textOfTry(tries : Int, showedPairs: List<Char> ) : String {
    return "Tentativa ${tries}: ${showedPairs}"
}
fun readPosition(position : Int): Int {
    print("${position} posiçao a mostrar: ")
    return readln().toInt()
}
fun showPositions(showedPairs : List<Char> , p1: Int, p2: Int, secretPairs : List<Char>): List<Char> {
    var view = emptyList<Char>()
    for (i in 0..SIZE-1){
        if (i==p1 || i == p2 )
            view += secretPairs[i]
        else view += showedPairs[i]
    }
    return view
}
fun isValidPositions(position1: Int, position2: Int, showedPairs: List<Char>): Boolean {
    if (position1 == position2) return false
    if (position1 !in 0 until SIZE || position2 !in 0 until SIZE) return false
    if (showedPairs[position1] != '_' || showedPairs[position2] != '_') return false
    return true
}
fun allReveal(showedPairs: List<Char>): Boolean {
    for (c in showedPairs) if (c == '_') return false
    return true
}
fun endMessage(trys: Int, secretPairs: List<Char>) {
    if (trys <= MAX_TRYS) {
        println("Parabens,voce conseguiu descobrir em ${trys} tentativas.")
    } else {
        println("Esgotou a quantidade de tentativas.")
    }
    println("Tentativa ${trys}: $secretPairs")
}