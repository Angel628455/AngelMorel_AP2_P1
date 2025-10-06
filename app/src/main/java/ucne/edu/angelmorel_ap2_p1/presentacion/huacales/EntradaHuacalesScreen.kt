package ucne.edu.angelmorel_ap2_p1.presentacion.huacales

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.toSize
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ucne.edu.angelmorel_ap2_p1.ui.theme.AngelMorel_AP2_P1Theme
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun EntradaHuacalesScreen(
    viewModel: EntradaHuacalViewModel = hiltViewModel(),
    entradaId: Int,
    goEntradaList: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    EntradaHuacalesBodyScreen(
        entradaId = entradaId,
        uiState = uiState,
        onEvent = viewModel::onEvent,
        goEntradaList = goEntradaList
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntradaHuacalesBodyScreen(
    entradaId: Int,
    uiState: EntradaHuacalUiState,
    onEvent: (EntradaHuacalUiEvent) -> Unit,
    goEntradaList: () -> Unit
) {
    LaunchedEffect(key1 = true, key2 = uiState.success) {
        onEvent(EntradaHuacalUiEvent.EntradaSelected(entradaId))
        if (uiState.success) goEntradaList()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Entrada de Huacales",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = goEntradaList) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Ir hacia lista de entradas"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Cliente
                    OutlinedTextField(
                        label = { Text("Cliente") },
                        value = uiState.nombreCliente ?: "",
                        onValueChange = { onEvent(EntradaHuacalUiEvent.NombreClienteChanged(it)) },
                        modifier = Modifier
                            .padding(15.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp)),
                        shape = RoundedCornerShape(10.dp)
                    )

                    // Cantidad
                    OutlinedTextField(
                        label = { Text("Cantidad") },
                        value = uiState.cantidad?.toString() ?: "",
                        onValueChange = {
                            val value = it.toIntOrNull() ?: 0
                            onEvent(EntradaHuacalUiEvent.CantidadChanged(value))
                        },
                        modifier = Modifier
                            .padding(15.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp)),
                        shape = RoundedCornerShape(10.dp)
                    )

                    // Precio
                    OutlinedTextField(
                        label = { Text("Precio") },
                        value = uiState.precio?.toString() ?: "",
                        onValueChange = {
                            val value = it.toDoubleOrNull() ?: 0.0
                            onEvent(EntradaHuacalUiEvent.PrecioChanged(value))
                        },
                        modifier = Modifier
                            .padding(15.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp)),
                        shape = RoundedCornerShape(10.dp)
                    )

                    // Fecha
                    DatePickerFieldEntrada(
                        uiState = uiState,
                        onEvent = onEvent
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    uiState.errorMessage?.let {
                        Text(text = it, color = Color.Red)
                    }

                    OutlinedButton(onClick = { onEvent(EntradaHuacalUiEvent.Save) }) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Guardar entrada"
                        )
                        Text("Guardar")
                    }
                }
            }
        }
    }
}

@Composable
fun DatePickerFieldEntrada(
    uiState: EntradaHuacalUiState,
    onEvent: (EntradaHuacalUiEvent) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf(uiState.fecha) }
    var textFieldSize by remember { mutableStateOf(Size.Zero) }

    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val icon = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown
    val context = LocalContext.current

    LaunchedEffect(uiState.fecha) {
        selectedDate = uiState.fecha
    }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            label = { Text("Fecha") },
            value = selectedDate?.let { dateFormat.format(it) } ?: "Elija una fecha",
            onValueChange = { },
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .onGloballyPositioned { coordinates ->
                    textFieldSize = coordinates.size.toSize()
                }
                .clickable { expanded = true },
            shape = RoundedCornerShape(10.dp),
            trailingIcon = {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.clickable { expanded = !expanded }
                )
            },
            readOnly = true
        )

        if (expanded) {
            val calendar = Calendar.getInstance()
            android.app.DatePickerDialog(
                context,
                { _, year, month, dayOfMonth ->
                    calendar.set(year, month, dayOfMonth)
                    val newDate = calendar.time
                    selectedDate = newDate
                    onEvent(EntradaHuacalUiEvent.FechaChanged(newDate))
                    expanded = false
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun EntradaHuacalesScreenPreview() {
    AngelMorel_AP2_P1Theme {
        EntradaHuacalesScreen(
            entradaId = 0,
            goEntradaList = {}
        )
    }
}
