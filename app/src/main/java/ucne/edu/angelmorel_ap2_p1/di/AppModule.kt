package ucne.edu.angelmorel_ap2_p1.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ucne.edu.angelmorel_ap2_p1.data.local.database.EntradaHuacalesDb
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object AppModule {
    @Provides
    @Singleton
    fun providesEntradaHuacalDb(@ApplicationContext appContext: Context) =
        Room.databaseBuilder(
            appContext,
            EntradaHuacalesDb::class.java,
            "EntradaHuacales.db"
        ).fallbackToDestructiveMigration()
            .build()

    @Provides
    @Singleton
    fun providesEntradaHuacalDao(entradaHuacalesDb: EntradaHuacalesDb) = entradaHuacalesDb.entradasHuacalesDao()
}