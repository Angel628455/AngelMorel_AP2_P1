package ucne.edu.angelmorel_ap2_p1.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "EntradasHuacales")
data class EntradaHuacalEntity(
    @PrimaryKey
    val IdEntrada: Int? = null,
    val fecha: Date? = null,
    val nombreCliente: String,
    val cantidad: Int,
    val precio: Double
)