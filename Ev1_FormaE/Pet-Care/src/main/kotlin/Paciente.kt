open class Paciente(
    val codigo: String,
    val nombre: String,
    val especie: String,
    val fechaHoraIngreso: String,
    val tipoDueno: String
) {

    open fun calcularCosto(tiempoMinutos: Int): Double {
        return 0.0
    }
}