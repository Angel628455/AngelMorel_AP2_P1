package ucne.edu.angelmorel_ap2_p1.presentacion.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import ucne.edu.angelmorel_ap2_p1.presentacion.huacales.EntradaHuacalesListScreen
import ucne.edu.angelmorel_ap2_p1.presentacion.huacales.EntradaHuacalesScreen

@Composable
fun AngelMorel_Ap2_P1NavHost(
    navController: NavHostController
){
    NavHost(
        navController = navController,
        startDestination = Screen.EntradaHuacalesListScreen
    ) {
        composable<Screen.EntradaHuacalesListScreen>{
            EntradaHuacalesListScreen(
                onEntradaClick = { entradaId ->
                    navController.navigate(Screen.EntradaHuacalesScreen(entradaId))
                },
                onAddEntrada = {
                    navController.navigate(Screen.EntradaHuacalesScreen(0))
                }
            )
        }
        composable<Screen.EntradaHuacalesScreen>{ entrada ->
            val entradaId = entrada.toRoute<Screen.EntradaHuacalesScreen>().idEntrada
            EntradaHuacalesScreen(
                entradaId = entradaId,
                goEntradaList = {
                    navController.navigateUp()
                }
            )
        }
    }
}