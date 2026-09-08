class Box(
    val numero: Int
) {
    var estado: EstadoBox = EstadoBox.Libre
    var paciente: Paciente? = null
    var motivoProceso: String = ""
    var motivoFueraServicio: String = ""

    fun mostrarEstado() {
        println("Box $numero - Estado: $estado")

        if (estado == EstadoBox.EnAtencion && paciente != null) {
            println("Paciente: ${paciente!!.codigo}")
        }

        if (estado == EstadoBox.EnProceso) {
            println("Motivo: $motivoProceso")
        }

        if (estado == EstadoBox.FueraDeServicio) {
            println("Motivo: $motivoFueraServicio")
        }
    }
}
enum class EstadoBox {
    Libre,
    EnAtencion,
    EnProceso,
    FueraDeServicio
}