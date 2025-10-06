package ucne.edu.angelmorel_ap2_p1.presentacion.huacales

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ucne.edu.angelmorel_ap2_p1.data.repository.EntradaHuacalRepository
import javax.inject.Inject

@HiltViewModel
class EntradaHuacalViewModel @Inject constructor(
    private val repository: EntradaHuacalRepository
) : ViewModel(){
    private val _uiState = MutableStateFlow(EntradaHuacalUiState())
    val uiState = _uiState.asStateFlow()

    init {
        getHuacales()
    }

    private fun getHuacales(){
        viewModelScope.launch {
            repository.getEntradasHuacales().collect{ huacales ->
                _uiState.update {
                    it.copy(huacales = huacales)
                }
            }
        }
    }

    fun onEvent(event: EntradaHuacalUiEvent){
        when(event){
            is EntradaHuacalUiEvent.FechaChanged -> {
                _uiState.update {
                    it.copy(fecha = event.fecha)
                }
            }
            is EntradaHuacalUiEvent.NombreClienteChanged -> {
                _uiState.update {
                    it.copy(nombreCliente = event.nombreCliente)
                }
            }
            is EntradaHuacalUiEvent.CantidadChanged -> {
                _uiState.update {
                    it.copy(cantidad = event.cantidad)
                }
            }
            is EntradaHuacalUiEvent.PrecioChanged -> {
                _uiState.update {
                    it.copy(precio = event.precio)
                }
            }
            EntradaHuacalUiEvent.Delete -> {

            }
            EntradaHuacalUiEvent.Save -> {

            }

            is EntradaHuacalUiEvent.entradaIdChanged -> {
                _uiState.update {
                    it.copy(idEntrada = event.entradaId)
                }
            }
            is EntradaHuacalUiEvent.EntradaSelected -> {
                _uiState.update {
                    it.copy(idEntrada = event.entradaId)
                }
            }
        }
    }
}