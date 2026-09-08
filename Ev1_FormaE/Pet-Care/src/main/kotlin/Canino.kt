class Canino(
    codigo: String,
    nombre: String,
    especie: String,
    fechaHoraIngreso: String,
    tipoDueno: String) : Paciente(codigo, nombre, especie, fechaHoraIngreso, tipoDueno) {

    override fun calcularCosto(tiempoMinutos: Int): Double {
        val tarifaPorHora = 12000.0

        var costo = tarifaPorHora * (tiempoMinutos / 60.0)

        if (tipoDueno.lowercase() == "convenio") {
            costo = costo * 0.80
        }
        return costo
    }
}