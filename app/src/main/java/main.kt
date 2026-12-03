import java.text.NumberFormat

fun sum(x: Int, y: Int): Int {
    return x + y
}


fun soustraction(x: Int, y: Int): Int {
    return x - y
}


fun multiplication(x: Int, y: Int): Int {
    return x * y
}


fun division(x: Int, y: Int): Int {
    try {
        return x / y
    } catch (e: NumberFormatException) {
        println(" erreur division par 0 ")
        return  0
    }
}

fun calculatrice(x: Int, y: Int, operation: String): Int {
    if (operation == "+"){
        return sum(x,y)
    }else if (operation == "-"){
        return soustraction(x,y)
    }else if (operation == "*"){
        return multiplication(x,y)
    }else if (operation == "/"){
        return division(x,y)
    }else{
        println(" error")
        return 0
    }
}