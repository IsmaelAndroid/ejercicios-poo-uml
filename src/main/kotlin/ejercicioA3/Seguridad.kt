package ejercicioA3

// EJERCICIO A3 — De código Kotlin a diagrama de clases UML
// NO modifiques este fichero. Lee el código y dibuja su diagrama en respuestas/A3.md

interface Activable {
    fun activar()
    fun desactivar()
}

interface Notificable {
    fun enviar(mensaje: String): Boolean
}

class NotificadorEmail(private val direccion: String) : Notificable {
    override fun enviar(mensaje: String): Boolean {
        println("Email a $direccion: $mensaje")
        return direccion.contains("@")
    }
}

class NotificadorSms(private val telefono: String) : Notificable {
    override fun enviar(mensaje: String): Boolean {
        println("SMS a $telefono: $mensaje")
        return telefono.length == 9
    }
}

class Sensor(val tipo: String, private val umbral: Int) {
    fun detectar(valor: Int): Boolean = valor > umbral
}

class Alarma(val zona: String, private val notificador: Notificable) : Activable {

    // El sensor se crea DENTRO de la alarma: nace y muere con ella
    private val sensor = Sensor("movimiento", 5)

    var activa: Boolean = false
        private set

    override fun activar() {
        activa = true
    }

    override fun desactivar() {
        activa = false
    }

    fun comprobar(valor: Int): Boolean {
        if (activa && sensor.detectar(valor)) {
            return notificador.enviar("Intrusión detectada en $zona")
        }
        return false
    }
}

fun main() {
    val alarmaGaraje = Alarma("Garaje", NotificadorSms("600123456"))
    val alarmaOficina = Alarma("Oficina", NotificadorEmail("seguridad@ies.es"))

    alarmaGaraje.activar()
    alarmaOficina.activar()

    println(alarmaGaraje.comprobar(8))
    println(alarmaOficina.comprobar(2))
}
