package pl.merito.zadania.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pl.merito.zadania.dane.Priorytet
import pl.merito.zadania.dane.Zadanie

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkranEdycji(
    zadanie: Zadanie?,
    onWstecz: () -> Unit,
    onZapisz: (String, String, Priorytet) -> Unit,
) {
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Edytuj zadanie") },
            navigationIcon = {
                IconButton(onClick = onWstecz) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Wstecz") }
            },
        )
    }) { odstepy ->
        if (zadanie == null) {
            Text("Nie znaleziono zadania", Modifier.padding(odstepy).padding(16.dp))
        } else {
            var tytul by rememberSaveable(zadanie.id) { mutableStateOf(zadanie.tytul) }
            var opis by rememberSaveable(zadanie.id) { mutableStateOf(zadanie.opis) }
            var priorytet by rememberSaveable(zadanie.id) { mutableStateOf(zadanie.priorytet) }
            Column(
                Modifier.fillMaxSize().padding(odstepy)
                    .verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                FormularzZadania(tytul, { tytul = it }, opis, { opis = it },
                    priorytet, { priorytet = it }, onZapisz)
            }
        }
    }
}