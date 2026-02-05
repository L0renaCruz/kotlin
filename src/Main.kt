//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //comentario de una linea
    /*
    *comentario de varias lineas

    println("Hello World!")**/
   /* saludar()
    concatenacion()
    interpolacion()
    condicionar()
    saludarAlumnos()
    val resultado sumar(valor1 = 2.5, valor2 = 3.5)
    println(resultado)**/

}
// validar que una persona tenga permiso de conducir y tambien mayoria de edad
fun validarDatos(edad: Int, permiso: Boolean): Boolean{
    if (edad >= 18 && permiso) {
        return true
    }else{
        return false
    }
}
fun sumar(valor1: Double, valor2: Double): Double{
    val suma = valor1 + valor2
    return suma
}
fun saludarAlumnos() : String {
    val saludo = "Hola a todos !!"
    return saludo
}
fun condicionar(){
    val edad = 35
    if (edad >=18){
        println("Eres mayor de edad $edad")
    }else{
        println("Eres menor de edad $edad")
    }
}
fun interpolacion(){
    val nombre = "roldan"
    println("El nombre es $nombre")
}
fun concatenacion(){
    val nombre = "roldan"
    val edad = 30
    val datos = "El nombre es" + nombre + "la edad" + edad
    println(datos)
}
fun saludar(){
    println("Hola")
}