package ucne.edu.angelmorel_ap2_p1.presentacion.huacales

import java.util.Date

sealed interface EntradaHuacalUiEvent {
    data class entradaIdChanged(val entradaId: Int): EntradaHuacalUiEvent
    data class FechaChanged(val fecha: Date): EntradaHuacalUiEvent
    data class NombreClienteChanged(val nombreCliente: String): EntradaHuacalUiEvent
    data class CantidadChanged(val cantidad: Int): EntradaHuacalUiEvent
    data class PrecioChanged(val precio: Double): EntradaHuacalUiEvent
    data class EntradaSelected(val entradaId: Int): EntradaHuacalUiEvent
    data object Save: EntradaHuacalUiEvent
    data object Delete: EntradaHuacalUiEvent
}