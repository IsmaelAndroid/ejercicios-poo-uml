package ejercicioA2

// EJERCICIO A2 — De código Kotlin a diagrama de clases UML
// NO modifiques este fichero. Lee el código y dibuja su diagrama en respuestas/A2.md

abstract class Empleado(val nombre: String, protected val salarioBase: Double) {

    abstract fun calcularNomina(): Double

    open fun presentarse(): String = "Soy $nombre y cobro ${calcularNomina()} €"
}

class Programador(
    nombre: String,
    salarioBase: Double,
    private val horasExtra: Int
) : Empleado(nombre, salarioBase) {

    private val precioHoraExtra = 20.0

    override fun calcularNomina(): Double = salarioBase + horasExtra * precioHoraExtra
}

class Comercial(
    nombre: String,
    salarioBase: Double,
    private val ventas: Double
) : Empleado(nombre, salarioBase) {

    override fun calcularNomina(): Double = salarioBase + ventas * 0.05
}

class Becario(nombre: String) : Empleado(nombre, 600.0) {

    override fun calcularNomina(): Double = salarioBase

    override fun presentarse(): String = super.presentarse() + " (estoy de prácticas)"
}

class GestorNominas {

    fun total(empleados: List<Empleado>): Double = empleados.sumOf { it.calcularNomina() }

    fun informe(empleados: List<Empleado>) {
        for (empleado in empleados) {
            println(empleado.presentarse())
        }
    }
}

fun main() {
    val plantilla: List<Empleado> = listOf(
        Programador("Ana", 1800.0, 10),
        Comercial("Luis", 1500.0, 20000.0),
        Becario("Marta")
    )
    val gestor = GestorNominas()
    gestor.informe(plantilla)
    println("Total nóminas: ${gestor.total(plantilla)} €")
}
