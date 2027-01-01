package pl.merito.zadania.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

data class Wpis(val id: Int, val produkt: String, val kcal: Int)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkranKalorii(onWstecz: () -> Unit) {
    val wpisy = remember { mutableStateListOf<Wpis>() }
    var nastepneId by remember { mutableIntStateOf(1) }
    var produkt by remember { mutableStateOf("") }
    var kcal by remember { mutableStateOf("") }
    val liczba = kcal.toIntOrNull()
    val poprawneKcal = liczba != null && liczba in 1..5000

    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Licznik kalorii") },
            navigationIcon = {
                IconButton(onClick = onWstecz) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Wstecz") }
            },
        )
    }) { odstepy ->
        Column(Modifier.fillMaxSize().padding(odstepy).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = produkt, onValueChange = { produkt = it },
                label = { Text("Produkt") }, singleLine = true, modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = kcal, onValueChange = { nowaWartosc ->
                    if (nowaWartosc.all { znak -> znak in '0'..'9' }) kcal = nowaWartosc
                },
                label = { Text("kcal") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = kcal.isNotEmpty() && !poprawneKcal,
                supportingText = { if (kcal.isNotEmpty() && !poprawneKcal) Text("Podaj liczbę od 1 do 5000") },
                modifier = Modifier.fillMaxWidth(),
            )
            Button(
                onClick = {
                    if (produkt.isNotBlank() && liczba != null && liczba in 1..5000) {
                        wpisy.add(Wpis(nastepneId++, produkt.trim(), liczba))
                        produkt = ""
                        kcal = ""
                    }
                },
                enabled = produkt.isNotBlank() && poprawneKcal,
            ) { Text("Dodaj") }
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (wpisy.isEmpty()) {
                    item { Text("Brak wpisów") }
                }
                items(wpisy, key = { it.id }) { wpis ->
                    WierszWpisu(wpis, onUsun = { wpisy.remove(wpis) })
                }
            }
            Text("Suma: ${wpisy.sumOf { it.kcal.toLong() }} kcal", style = MaterialTheme.typography.titleLarge)
        }
    }
}

@Composable
fun WierszWpisu(wpis: Wpis, onUsun: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("${wpis.produkt} · ${wpis.kcal} kcal", Modifier.weight(1f))
            IconButton(onClick = onUsun) { Icon(Icons.Filled.Delete, "Usuń wpis") }
        }
    }
}
