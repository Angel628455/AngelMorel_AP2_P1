package ucne.edu.angelmorel_ap2_p1.data.repository

import ucne.edu.angelmorel_ap2_p1.data.local.dao.EntradasHuacalesdao
import ucne.edu.angelmorel_ap2_p1.data.local.entity.EntradaHuacalEntity
import javax.inject.Inject

class EntradaHuacalRepository @Inject constructor(
    private val entradasHuacalesdao: EntradasHuacalesdao
){
    suspend fun addEntradaHuacal(entradaHuacal: EntradaHuacalEntity) = entradasHuacalesdao.addEntradaHuacal(entradaHuacal)
    suspend fun getEntradaHuacal(entradaId: Int) = entradasHuacalesdao.getEntradaHuacal(entradaId)
    suspend fun deleteEntradaHuacal(entradaHuacal: EntradaHuacalEntity) = entradasHuacalesdao.deleteEntradaHuacal(entradaHuacal)
    fun getEntradasHuacales() = entradasHuacalesdao.getEntradasHuacales()
}