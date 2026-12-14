package ejercicioA1

// EJERCICIO A1 — De código Kotlin a diagrama de clases UML
// NO modifiques este fichero. Lee el código y dibuja su diagrama en respuestas/A1.md

class Producto(val codigo: String, var nombre: String, private var precio: Double) {

    var stock: Int = 0
        private set

    fun reponer(unidades: Int) {
        require(unidades > 0) { "Las unidades deben ser positivas" }
        stock += unidades
    }

    fun vender(unidades: Int): Boolean {
        if (unidades <= 0 || unidades > stock) return false
        stock -= unidades
        return true
    }

    fun aplicarDescuento(porcentaje: Double) {
        require(porcentaje in 0.0..50.0) { "Descuento no permitido" }
        precio -= precio * porcentaje / 100
    }

    fun precioActual(): Double = precio
}

class Etiquetadora(private val tienda: String) {

    fun imprimir(producto: Producto): String =
        "[$tienda] ${producto.nombre} (${producto.codigo}) - ${redondear(producto.precioActual())} €"

    private fun redondear(valor: Double): String = "%.2f".format(valor)
}

fun main() {
    val leche = Producto("P-001", "Leche entera", 1.20)
    leche.reponer(10)
    leche.vender(3)
    leche.aplicarDescuento(10.0)

    val etiquetadora = Etiquetadora("Súper IES")
    println(etiquetadora.imprimir(leche))
    println("Stock restante: ${leche.stock}")
}
