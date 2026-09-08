class Ticket(
    val numeroTicket: Int,
    val tipoPaciente: String,
    val codigoPaciente: String,
    val tiempoUso: Int,
    val montoPagado: Double
) {

    fun mostrarTicket() {
        println("Número de ticket: $numeroTicket")
        println("Tipo de paciente: $tipoPaciente")
        println("Código de atención: $codigoPaciente")
        println("Tiempo de uso: $tiempoUso minutos")
        println("Monto pagado: \$${"%.0f".format(montoPagado)}")
    }
}