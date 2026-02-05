fun main(){
    println(mayorDeTres(7, 25, 2))
    println(mayorDeTres(12, 12, 41))
    println(mayorDeTres(-10, -10, -10))
    println(mayorDeTres(0, -12, 7))

}
fun mayorDeTres(a: Int, b: Int, c: Int): String {
    return if (a == b && b == c) {
        "Los tres números que son iguales son: $a"
    } else if (a >= b && a >= c) {
        if (a == b) {
            "Empate entre $a y $b"
        } else if (a == c) {
            "Empate entre $a y $c"
        } else {
            "El mayor es $a"
        }
    } else if (b >= a && b >= c) {
        if (b == c) {
            "Empate entre $b y $c"
        } else {
            "El mayor es $b"
        }
    } else {
        "El mayor es $c"
    }
}
