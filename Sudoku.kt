data class Estado(
    val tablero: Array<CharArray>,
    val filaUsed: Array<BooleanArray>,
    val colUsed: Array<BooleanArray>,
    val boxUsed: Array<BooleanArray>
)   

val BOX = Array(9) { r ->
    IntArray(9) { c ->
        (r / 3) * 3 + c / 3
    }
}

fun lector(input: java.io.InputStream): Estado {
    val reader = input.bufferedReader()

    // validación 1: no se inserta una cadena de string
    val cadena = reader.readLine()?.trim() ?: throw IllegalArgumentException("NOSOLUTION, inserte una cadena de strings válida")
    val tamanio: Int = cadena.length

    // validación 2: la cadena de string no tiene 81 caracteres
    if (tamanio != 81) throw IllegalArgumentException("NOSOLUTION, la cadena de strings debe tener 81 caracteres numéricos")
        
    // validación 3: todos los caracteres numéricos son válidos (del 0 al 9)
    if (!cadena.all { it.isDigit() }) throw IllegalArgumentException("NOSOLUTION, la cadena de strings debe tener caracteres numéricos del 0 al 9")

    val tablero = Array(9) { r ->
        CharArray(9) { c ->
            cadena[r * 9 + c]
        }
    }

    val filaUsed  = Array(9) { BooleanArray(10) }
    val colUsed   = Array(9) { BooleanArray(10) }
    val boxUsed   = Array(9) { BooleanArray(10) }
    for ( fila in 0 until 9 ){
        for ( col in 0 until 9 ){
            if ( tablero[fila][col] != '0' ){
                val num = tablero[fila][col].digitToInt()
                if (esSeguro(fila, col, num, filaUsed, colUsed, boxUsed)){
                    filaUsed[fila][num] = true
                    colUsed[col][num] = true
                    val box = BOX[fila][col]
                    boxUsed[box][num] = true
                } else throw IllegalArgumentException("NOSOLUTION, inserte una cadena de strings válida")            
            }
        }
    }
return Estado( tablero, filaUsed, colUsed, boxUsed)

}

fun esSeguro(r: Int, c: Int, num: Int, filaUsed: Array<BooleanArray>, colUsed: Array<BooleanArray>, boxUsed: Array<BooleanArray>): Boolean {
    val box = BOX[r][c]
    return !filaUsed[r][num] &&
           !colUsed[c][num] &&
           !boxUsed[box][num]
}

fun candidatos(r: Int, c: Int, e: Estado): List<Int> {
    val box = BOX[r][c]
    val lista = ArrayList<Int>(9)

    for (num in 1..9) {
        if (!e.filaUsed[r][num] &&
            !e.colUsed[c][num] &&
            !e.boxUsed[box][num]) {
            lista.add(num)
        }
    }
    return lista
}

fun mejorCelda(e: Estado): Triple<Int,Int,List<Int>>? {
    var mejor: Triple<Int,Int,List<Int>>? = null
    var minOpciones = 10

    for (r in 0 until 9){
        for (c in 0 until 9){
            if (e.tablero[r][c] == '0') {
                val cand = candidatos(r, c, e)
                
                if (cand.isEmpty()) {
                    return Triple(-1, -1, emptyList())
                }

                if (cand.size < minOpciones){
                    minOpciones = cand.size
                    mejor = Triple(r, c, cand)
                }
            }
        }
    }
return mejor
}


fun resolver(e: Estado): Boolean{
    val celda = mejorCelda(e)
    if (celda == null) return true
    if (celda.first == -1) return false 
    val (r, c, cand) = celda
    val box = BOX[r][c]

    for (num in cand){
        e.tablero[r][c] = num.digitToChar()
        e.filaUsed[r][num] = true
        e.colUsed[c][num] = true
        e.boxUsed[box][num] = true
        if(resolver(e)) return true
        else{
        e.tablero[r][c] = '0'
        e.filaUsed[r][num] = false
        e.colUsed[c][num] = false
        e.boxUsed[box][num] = false
        }
    }
    return false
}


fun main() {
    val estado = lector(System.`in`)
    if (resolver(estado)) {
        println(estado.tablero.joinToString("") { it.concatToString() })
    } else {
        println("NOSOLUTION")
    }
}
