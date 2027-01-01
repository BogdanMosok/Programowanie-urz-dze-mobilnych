package pl.merito.zadania.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import pl.merito.zadania.R
import pl.merito.zadania.dane.Zadanie

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkranListy(
    zadania: List<Zadanie>,
    onDodaj: () -> Unit,
    onOtworz: (Int) -> Unit,
    onZaznacz: (Int) -> Unit,
    onKalorie: () -> Unit,
    onOAplikacji: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.tytul_listy)) },
                actions = {
                    IconButton(onClick = onOAplikacji) { Icon(Icons.Filled.Info, "O aplikacji") }
                },
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onDodaj) { Icon(Icons.Filled.Add, "Dodaj zadanie") }
        },
    ) { odstepy ->
        Column(Modifier.fillMaxSize().padding(odstepy)) {
            OutlinedButton(onClick = onKalorie, modifier = Modifier.padding(horizontal = 16.dp)) {
                Text("Licznik kalorii")
            }
            if (zadania.isEmpty()) {
                Box(Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                    Text(stringResource(R.string.brak_zadan))
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(zadania, key = { it.id }) { zadanie ->
                        WierszZadania(zadanie, { onZaznacz(zadanie.id) }, { onOtworz(zadanie.id) })
                    }
                }
            }
        }
    }
}

@Composable
fun WierszZadania(zadanie: Zadanie, onZaznacz: () -> Unit, onKlik: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onKlik)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = zadanie.zrobione, onCheckedChange = { onZaznacz() })
            Text(
                zadanie.tytul,
                modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
                style = MaterialTheme.typography.titleMedium,
                textDecoration = if (zadanie.zrobione) TextDecoration.LineThrough else null,
            )
            ZnacznikPriorytetu(zadanie.priorytet)
        }
    }
}
