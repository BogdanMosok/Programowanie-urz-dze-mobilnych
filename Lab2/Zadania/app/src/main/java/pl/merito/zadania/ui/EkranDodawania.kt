package pl.merito.zadania.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import pl.merito.zadania.R
import androidx.compose.ui.unit.dp
import pl.merito.zadania.dane.Priorytet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkranDodawania(vm: ZadaniaViewModel, onGotowe: () -> Unit) {
    var tytul by rememberSaveable { mutableStateOf("") }
    var opis by rememberSaveable { mutableStateOf("") }
    var priorytet by rememberSaveable { mutableStateOf(Priorytet.SREDNI) }
    val bladTytulu = tytul.isNotEmpty() && tytul.trim().length < 3

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.nowe_zadanie)) },
                navigationIcon = {
                    IconButton(onClick = onGotowe) { Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.wstecz)) }
                },
            )
        },
    ) { odstepy ->
        Column(
            Modifier.padding(odstepy).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            OutlinedTextField(
                value = tytul, onValueChange = { tytul = it },
                label = { Text(stringResource(R.string.tytul)) },
                isError = bladTytulu,
                supportingText = { if (bladTytulu) Text(stringResource(R.string.minimum_znaki)) },
                singleLine = true, modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = opis, onValueChange = { opis = it },
                label = { Text(stringResource(R.string.opis)) }, minLines = 3, modifier = Modifier.fillMaxWidth(),
            )
            Text(stringResource(R.string.priorytet))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Priorytet.entries.forEach { p ->
                    FilterChip(selected = p == priorytet, onClick = { priorytet = p }, label = { Text(p.etykieta) })
                }
            }
            Button(
                onClick = { vm.dodaj(tytul, opis, priorytet); onGotowe() },
                enabled = tytul.trim().length >= 3,
                modifier = Modifier.fillMaxWidth(),
            ) { Text(stringResource(R.string.zapisz)) }
        }
    }
}
