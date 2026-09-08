class PetCare {

    val boxes = ArrayList<Box>()
    val historial = ArrayList<Paciente>()
    val tickets = ArrayList<Ticket>()

    var totalRecaudado = 0.0
    var numeroTicket = 1

    init {
        for (i in 1..10) {
            boxes.add(Box(i))
        }
    }

    fun boxesDisponibles(): Int {
        var cantidad = 0

        for (box in boxes) {
            if (box.estado == EstadoBox.Libre) {
                cantidad++
            }
        }

        return cantidad
    }

    fun validarCodigo(codigo: String): Boolean {

        return codigo.length == 6 &&
                codigo[0].isLetter() &&
                codigo[1].isLetter() &&
                codigo[2].isDigit() &&
                codigo[3].isDigit() &&
                codigo[4].isLetter() &&
                codigo[5].isLetter()
    }

    fun registrarPaciente(paciente: Paciente): Boolean {

        if (!validarCodigo(paciente.codigo)) {
            println("Error: código inválido.")
            return false
        }

        if (boxesDisponibles() == 0) {
            println("No hay boxes disponibles.")
            return false
        }

        for (box in boxes) {
            if (box.estado == EstadoBox.Libre) {
                box.estado = EstadoBox.EnAtencion
                box.paciente = paciente

                println("Paciente registrado en box ${box.numero}.")
                return true
            }
        }

        return false
    }

    fun buscarBox(codigo: String): Box? {

        for (box in boxes) {
            if (box.paciente?.codigo == codigo) {
                return box
            }
        }

        return null
    }

    fun registrarSalida(codigo: String, tiempo: Int): Boolean {

        val box = buscarBox(codigo)

        if (box == null) {
            println("Paciente no encontrado.")
            return false
        }

        val paciente = box.paciente!!

        var monto = paciente.calcularCosto(tiempo)

        monto *= 1.19

        if (paciente.tipoDueno.lowercase() == "municipal") {
            monto *= 0.50
        }

        val tipo = paciente.javaClass.simpleName

        val ticket = Ticket(
            numeroTicket,
            tipo,
            paciente.codigo,
            tiempo,
            monto
        )

        tickets.add(ticket)
        historial.add(paciente)

        totalRecaudado += monto

        numeroTicket++

        box.estado = EstadoBox.Libre
        box.paciente = null

        ticket.mostrarTicket()

        return true
    }

    fun ingresoPromedio(): Double {

        if (historial.isEmpty()) {
            return 0.0
        }

        return totalRecaudado / historial.size
    }

    fun mostrarHistorial() {

        for (paciente in historial) {
            println("${paciente.codigo} - ${paciente.nombre}")
        }
    }
}