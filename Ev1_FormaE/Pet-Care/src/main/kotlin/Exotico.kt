class Exotico(
    codigo: String,
    nombre: String,
    especie: String,
    fechaHoraIngreso: String,
    tipoDueno: String,
    val silvestre: Boolean
) : Paciente(codigo, nombre, especie, fechaHoraIngreso, tipoDueno) {

    override fun calcularCosto(tiempoMinutos: Int): Double {

        val tarifaPorHora = 20000.0

        var costo = tarifaPorHora * (tiempoMinutos / 60.0)

        if (silvestre) {
            costo = costo * 1.30
        }

        return costo
    }
}