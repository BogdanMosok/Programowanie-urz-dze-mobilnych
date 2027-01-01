package pl.merito.zadania.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pl.merito.zadania.dane.Priorytet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkranDodawania(onWstecz: () -> Unit, onZapisz: (String, String, Priorytet) -> Unit) {
    var testRemember by rememberSaveable { mutableStateOf(false) }
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Nowe zadanie") },
            navigationIcon = {
                IconButton(onClick = onWstecz) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Wstecz") }
            },
        )
    }) { odstepy ->
        Column(
            Modifier.fillMaxSize().padding(odstepy).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Test obrotu z remember", Modifier.weight(1f))
                Switch(checked = testRemember, onCheckedChange = { testRemember = it })
            }
            if (testRemember) {
                PolaRemember(onZapisz)
            } else {
                PolaSaveable(onZapisz)
            }
        }
    }
}

@Composable
private fun PolaSaveable(onZapisz: (String, String, Priorytet) -> Unit) {
    var tytul by rememberSaveable { mutableStateOf("") }
    var opis by rememberSaveable { mutableStateOf("") }
    var priorytet by rememberSaveable { mutableStateOf(Priorytet.SREDNI) }
    FormularzZadania(tytul, { tytul = it }, opis, { opis = it }, priorytet, { priorytet = it }, onZapisz)
}

@Composable
private fun PolaRemember(onZapisz: (String, String, Priorytet) -> Unit) {
    var tytul by remember { mutableStateOf("") }
    var opis by remember { mutableStateOf("") }
    var priorytet by remember { mutableStateOf(Priorytet.SREDNI) }
    FormularzZadania(tytul, { tytul = it }, opis, { opis = it }, priorytet, { priorytet = it }, onZapisz)
}

@Composable
private fun FormularzZadania(
    tytul: String,
    onTytul: (String) -> Unit,
    opis: String,
    onOpis: (String) -> Unit,
    priorytet: Priorytet,
    onPriorytet: (Priorytet) -> Unit,
    onZapisz: (String, String, Priorytet) -> Unit,
) {
    val bladTytulu = tytul.isNotEmpty() && tytul.trim().length < 3
    val bladOpisu = opis.isNotEmpty() && opis.trim().length < 5
    OutlinedTextField(
        value = tytul, onValueChange = onTytul, label = { Text("Tytuł") },
        isError = bladTytulu,
        supportingText = { if (bladTytulu) Text("Co najmniej 3 znaki") },
        singleLine = true, modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
        value = opis, onValueChange = onOpis, label = { Text("Opis") },
        isError = bladOpisu,
        supportingText = { if (bladOpisu) Text("Co najmniej 5 znaków") },
        minLines = 3, modifier = Modifier.fillMaxWidth(),
    )
    Text("Priorytet")
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Priorytet.entries.forEach { p ->
            FilterChip(selected = p == priorytet, onClick = { onPriorytet(p) }, label = { Text(p.etykieta) })
        }
    }
    Button(
        onClick = { onZapisz(tytul.trim(), opis.trim(), priorytet) },
        enabled = tytul.trim().length >= 3 && opis.trim().length >= 5,
        modifier = Modifier.fillMaxWidth(),
    ) { Text("Zapisz") }
}
