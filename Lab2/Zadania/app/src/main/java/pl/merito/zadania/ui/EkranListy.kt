package pl.merito.zadania.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pl.merito.zadania.R
import pl.merito.zadania.dane.Zadanie

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkranListy(vm: ZadaniaViewModel, onDodaj: () -> Unit, onOtworz: (Int) -> Unit, onOAplikacji: () -> Unit) {
    val zadania by vm.zadania.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.tytul_listy)) },
                actions = {
                    IconButton(onClick = onOAplikacji) { Icon(Icons.Filled.Info, contentDescription = stringResource(R.string.o_aplikacji)) }
                },
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onDodaj) { Icon(Icons.Filled.Add, contentDescription = stringResource(R.string.dodaj_zadanie)) }
        },
    ) { odstepy ->
        if (zadania.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(odstepy), contentAlignment = Alignment.Center) {
                Text(stringResource(R.string.brak_zadan))
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(odstepy),
            ) {
                items(zadania, key = { it.id }) { zadanie ->
                    WierszZadania(zadanie, onZaznacz = { vm.przelacz(zadanie) }, onKlik = { onOtworz(zadanie.id) })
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
                text = zadanie.tytul,
                style = MaterialTheme.typography.titleMedium,
                textDecoration = if (zadanie.zrobione) TextDecoration.LineThrough else null,
                modifier = Modifier.weight(1f),
            )
            ZnacznikPriorytetu(zadanie.priorytet)
        }
    }
}
