package ucne.edu.angelmorel_ap2_p1.presentacion.huacales


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ucne.edu.angelmorel_ap2_p1.data.local.entity.EntradaHuacalEntity
import ucne.edu.angelmorel_ap2_p1.ui.theme.AngelMorel_AP2_P1Theme
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun EntradaHuacalesListScreen(
    viewModel: EntradaHuacalViewModel = hiltViewModel(),
    onEntradaClick: (Int) -> Unit,
    onAddEntrada: () -> Unit
){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    EntradaHuacalesBodyScreen(
        uiState = uiState,
        onEntradaClick = onEntradaClick,
        onAddEntrada = onAddEntrada,
        onDeleteEntrada = { entradaId ->
            viewModel.onEvent(
                EntradaHuacalUiEvent.entradaIdChanged(entradaId)
            )
            viewModel.onEvent(EntradaHuacalUiEvent.Delete)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntradaHuacalesBodyScreen(
    uiState: EntradaHuacalUiState,
    onEntradaClick: (Int) -> Unit,
    onAddEntrada: () -> Unit,
    onDeleteEntrada: (Int) -> Unit
){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Entradas de Huacales",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddEntrada
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Agregar entrada"
                )
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(start = 15.dp, end = 15.dp)
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                if (uiState.huacales.isEmpty()) {
                    item {
                        Column(
                            modifier = Modifier.fillParentMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "No hay entradas registradas",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                } else {
                    items(uiState.huacales) { entrada ->
                        EntradaHuacalRow(
                            it = entrada,
                            onEntradaClick = onEntradaClick,
                            onDeleteEntrada = onDeleteEntrada
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EntradaHuacalRow(
    it: EntradaHuacalEntity,
    onEntradaClick: (Int) -> Unit,
    onDeleteEntrada: (Int) -> Unit
) {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    Card(
        onClick = { onEntradaClick(it.IdEntrada ?: 0) },
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFB2DFDB)
        ),
        modifier = Modifier
            .padding(top = 20.dp)
            .fillMaxWidth()
            .heightIn(min = 140.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Id: ${it.IdEntrada}",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Fecha: " + it.fecha?.let { dateFormat.format(it) }.toString(),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Cliente: ${it.nombreCliente}",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Cantidad: ${it.cantidad}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "Precio: $${it.precio}",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            IconButton(
                onClick = { onDeleteEntrada(it.IdEntrada ?: 0) },
                modifier = Modifier.align(Alignment.CenterVertically).padding(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar entrada"
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun EntradaHuacalesListPreview() {
    AngelMorel_AP2_P1Theme {
        EntradaHuacalesListScreen(
            onEntradaClick = {},
            onAddEntrada = {}
        )
    }
}
