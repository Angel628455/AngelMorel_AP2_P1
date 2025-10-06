package ucne.edu.angelmorel_ap2_p1.presentacion.navigation

import kotlinx.serialization.Serializable

sealed class Screen {
    @Serializable
    data object EntradaHuacalesListScreen : Screen()

    @Serializable
    data class EntradaHuacalesScreen(val idEntrada: Int) : Screen()
}