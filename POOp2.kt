class CalculadoraPrecios {
    var precioBase: Double = 0.0

    private fun obtenerPorcentaje(): Double = when {
        precioBase >= 3000.0 -> 0.20
        precioBase >= 1000.0 -> 0.10
        else -> 0.0
    }

    fun montoDescontado(): Double = precioBase * obtenerPorcentaje()
    fun precioFinal(): Double = precioBase - montoDescontado()
}

class ClasificadorNotas {
    var nota: Int = 0

    fun clasificar(): String = when (nota) {
        10 -> "Excelente"
        9, 8 -> "Bueno"
        7, 6 -> "Suficiente"
        else -> "Reprobado"
    }
}

class CalculadoraPropina {
    var totalConsumo: Double = 0.0

    private fun porcentajePropina(): Double = when {
        totalConsumo >= 1000.0 -> 0.15
        totalConsumo >= 500.0  -> 0.10
        else -> 0.05
    }

    fun obtenerPropina(): Double = totalConsumo * porcentajePropina()
    fun totalFinal(): Double = totalConsumo + obtenerPropina()
}

class ClasificadorPersona {
    var anos: Int = 0

    fun grupo(): String = when {
        anos >= 65 -> "Adulto mayor"
        anos >= 18 -> "Adulto"
        else -> "Menor de edad"
    }
}

class AnalizadorNumeros {
    var valorA: Int = 0
    var valorB: Int = 0

    fun analizar(): String = when {
        valorA == valorB -> "Son iguales"
        valorA > valorB  -> "Numero 1 es mayor"
        else -> "Numero 2 es mayor"
    }
}

fun main() {
    val compra = CalculadoraPrecios()
    compra.precioBase = 3200.0
    println(compra.montoDescontado())
    println(compra.precioFinal())

    val eval = ClasificadorNotas()
    eval.nota = 11
    println(eval.clasificar())

    val cuenta = CalculadoraPropina()
    cuenta.totalConsumo = 800.0
    println(cuenta.obtenerPropina())
    println(cuenta.totalFinal())

    val persona = ClasificadorPersona()
    persona.anos = 70
    println(persona.grupo())

    val nums = AnalizadorNumeros()
    nums.valorA = 10
    nums.valorB = 10
    println(nums.analizar())
}