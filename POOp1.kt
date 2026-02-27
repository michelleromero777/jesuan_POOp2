class LuzHabitacion {
    private var activa: Boolean = false

    fun activar() { activa = true }
    fun desactivar() { activa = false }

    fun obtenerEstado(): String = if (activa) "Encendida" else "Apagada"
}

class SemaforoVial {
    private var colorActual: String = "Color"

    fun ponerRojo()    { colorActual = "rojo" }
    fun ponerAmarillo(){ colorActual = "amarillo" }
    fun ponerVerde()   { colorActual = "verde" }

    fun obtenerColor(): String = colorActual
}

class ReproductorMusica {
    private var tema: String = "Cancion"
    private var enReproduccion: Boolean = false

    fun iniciarReproduccion(nombreTema: String) {
        enReproduccion = true
        tema = nombreTema
    }

    fun detener() { enReproduccion = false }

    fun obtenerEstado(): String = when {
        enReproduccion -> "Reproduciendo $tema"
        else -> "Pausado"
    }
}

class SensorTemperatura {
    private var lecturaActual: Double = 0.0

    fun incrementar(valor: Double) { lecturaActual += valor }
    fun decrementar(valor: Double) { lecturaActual -= valor }

    fun obtenerLectura(): String = lecturaActual.toString()
}

class AccesoPuerta {
    private var estaAbierta: Boolean = false

    fun abrir()  { estaAbierta = true }
    fun cerrar() { estaAbierta = false }

    fun obtenerEstado(): String = if (estaAbierta) "Abierta" else "Cerrada"
}

fun main() {
    val luz = LuzHabitacion()
    println(luz.obtenerEstado())
    luz.activar()
    println(luz.obtenerEstado())

    val semaforo = SemaforoVial()
    semaforo.ponerRojo()
    println(semaforo.obtenerColor())
    semaforo.ponerAmarillo()
    println(semaforo.obtenerColor())

    val musica = ReproductorMusica()
    musica.iniciarReproduccion("Imagine")
    println(musica.obtenerEstado())
    musica.detener()
    println(musica.obtenerEstado())

    val sensor = SensorTemperatura()
    sensor.incrementar(5.0)
    sensor.decrementar(2.0)
    println(sensor.obtenerLectura())

    val puerta = AccesoPuerta()
    puerta.abrir()
    println(puerta.obtenerEstado())
}