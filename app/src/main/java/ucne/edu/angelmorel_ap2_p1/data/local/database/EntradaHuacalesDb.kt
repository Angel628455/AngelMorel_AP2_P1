package ucne.edu.angelmorel_ap2_p1.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import ucne.edu.angelmorel_ap2_p1.data.local.dao.EntradasHuacalesdao
import ucne.edu.angelmorel_ap2_p1.data.local.entity.EntradaHuacalEntity

@Database(
    entities = [
        EntradaHuacalEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class EntradaHuacalesDb: RoomDatabase() {
    abstract fun entradasHuacalesDao(): EntradasHuacalesdao
}