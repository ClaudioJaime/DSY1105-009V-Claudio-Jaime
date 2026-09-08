class Felino(
    codigo: String,
    nombre: String,
    especie: String,
    fechaHoraIngreso: String,
    tipoDueno: String) : Paciente(codigo, nombre, especie, fechaHoraIngreso, tipoDueno) {
    override fun calcularCosto(tiempoMinutos: Int): Double {

        val tarifaPorHora = 9000.0
        if (tiempoMinutos < 20) {
            return 0.0
        }
        val costo = tarifaPorHora * (tiempoMinutos / 60.0)
        return costo
    }
}