package ucne.edu.angelmorel_ap2_p1.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow
import ucne.edu.angelmorel_ap2_p1.data.local.entity.EntradaHuacalEntity

@Dao
interface EntradasHuacalesdao {
    @Upsert
    suspend fun addEntradaHuacal(entradaHuacal: EntradaHuacalEntity)

    @Query("""
        SELECT * FROM EntradasHuacales
        WHERE IdEntrada = :idEntrada
        LIMIT 1
    """)
    suspend fun getEntradaHuacal(idEntrada: Int): EntradaHuacalEntity?

    @Delete
    suspend fun deleteEntradaHuacal(entradaHuacal: EntradaHuacalEntity)

    @Query("SELECT * FROM EntradasHuacales")
    fun getEntradasHuacales(): Flow<List<EntradaHuacalEntity>>
}