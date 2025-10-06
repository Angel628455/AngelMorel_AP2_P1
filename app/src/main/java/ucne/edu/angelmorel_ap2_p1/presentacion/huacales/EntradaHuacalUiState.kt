package ucne.edu.angelmorel_ap2_p1.presentacion.huacales

import ucne.edu.angelmorel_ap2_p1.data.local.entity.EntradaHuacalEntity
import java.util.Date

data class EntradaHuacalUiState(
    val idEntrada: Int? = null,
    val fecha: Date? = null,
    val nombreCliente: String = "",
    val cantidad: Int = 0,
    val precio: Double = 0.0,
    val huacales: List<EntradaHuacalEntity> = emptyList(),
    val errorMessage: String? = null,
    val success: Boolean = false
)
