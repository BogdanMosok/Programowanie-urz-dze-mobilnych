package pl.merito.zadania.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import pl.merito.zadania.R
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkranSzczegolow(vm: ZadaniaViewModel, id: Int, onWstecz: () -> Unit) {
    val zadanie by remember(id) { vm.zadanie(id) }.collectAsState(initial = null)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.szczegoly)) },
                navigationIcon = { IconButton(onClick = onWstecz) { Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.wstecz)) } },
                actions = {
                    zadanie?.let { z ->
                        IconButton(onClick = { vm.usun(z); onWstecz() }) { Icon(Icons.Filled.Delete, stringResource(R.string.usun)) }
                    }
                },
            )
        },
    ) { odstepy ->
        val z = zadanie ?: return@Scaffold
        Column(Modifier.padding(odstepy).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(z.tytul, style = MaterialTheme.typography.headlineSmall)
            ZnacznikPriorytetu(z.priorytet)
            Text(z.opis.ifBlank { stringResource(R.string.brak_opisu) }, style = MaterialTheme.typography.bodyLarge)
            OutlinedButton(onClick = { vm.przelacz(z) }, modifier = Modifier.fillMaxWidth()) {
                Text(if (z.zrobione) stringResource(R.string.oznacz_niezrobione) else stringResource(R.string.oznacz_zrobione))
            }
        }
    }
}
