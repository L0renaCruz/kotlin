fun main(){
        println(calDescuento(600.0, true))
        println(calDescuento(300.0, false))
        println(calDescuento(45.0, true))
        println(calDescuento(150.0, false))
}
fun calDescuento(montoTotal: Double, ClienteFrecu: Boolean): String {
    var descuento = 0

    if (ClienteFrecu) {
        if (montoTotal >= 500) {
            descuento = 25
        } else if (montoTotal >= 200) {
            descuento = 15
        } else if (montoTotal >= 50) {
            descuento = 10
        } else {
            descuento = 5
        }
    } else {
        if (montoTotal >= 500) {
            descuento = 15
        } else if (montoTotal >= 200) {
            descuento = 10
        } else {
            descuento = 0
        }
    }
    val montoDescuento = montoTotal * descuento / 100
    val totalPagar = montoTotal - montoDescuento

    return "Monto original: $${"%.2f".format(montoTotal)} | " +
            "Descuento: $descuento% | " +
            "Total a pagar: $${"%.2f".format(totalPagar)}"
}
