fun main() {
    val petCare = PetCare()

    val paciente1 = Canino(
        "CA12CD",
        "Max",
        "Golden Retriever",
        "08/09/2026 10:00",
        "convenio"
    )

    val paciente2 = Canino(
        "CA99ZA",
        "Luna",
        "Labrador",
        "08/09/2026 10:10",
        "particular"
    )

    val paciente3 = Felino(
        "FE22TO",
        "Misi",
        "Siamés",
        "08/09/2026 10:20",
        "particular"
    )
    val paciente4 = Exotico(
        "EX44RG",
        "Loro",
        "Amazónico",
        "08/09/2026 10:30",
        "municipal",
        true
    )
    petCare.registrarPaciente(paciente1)
    petCare.registrarPaciente(paciente2)
    petCare.registrarPaciente(paciente3)
    petCare.registrarPaciente(paciente4)

    val pacienteError = Canino(
        "123ABC",
        "Firulais",
        "Labrador",
        "08/09/2026 11:00",
        "particular"
    )
    petCare.registrarPaciente(pacienteError)

    petCare.registrarSalida("CA12CD", 75)
    petCare.registrarSalida("CA99ZA", 180)
    petCare.registrarSalida("FE22TO", 18)
    petCare.registrarSalida("EX44RG", 120)

    println()
    println("Boxes disponibles: ${petCare.boxesDisponibles()}")

    println()
    println("Historial:")
    petCare.mostrarHistorial()

    println()
    println("Ingreso total: $${petCare.totalRecaudado}")
    println("Ingreso promedio: $${petCare.ingresoPromedio()}")
}