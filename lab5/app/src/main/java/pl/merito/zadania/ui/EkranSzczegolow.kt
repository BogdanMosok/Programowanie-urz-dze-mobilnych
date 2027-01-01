package pl.merito.zadania.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pl.merito.zadania.dane.Zadanie

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EkranSzczegolow(
    zadanie: Zadanie?,
    onWstecz: () -> Unit,
    onEdytuj: () -> Unit,
    onUsun: () -> Unit,
) {
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Szczegóły") },
            navigationIcon = {
                IconButton(onClick = onWstecz) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Wstecz") }
            },
            actions = {
                if (zadanie != null) {
                    IconButton(onClick = onEdytuj) { Icon(Icons.Filled.Edit, "Edytuj zadanie") }
                    IconButton(onClick = onUsun) { Icon(Icons.Filled.Delete, "Usuń zadanie") }
                }
            },
        )
    }) { odstepy ->
        if (zadanie == null) {
            Text("Nie znaleziono zadania", Modifier.padding(odstepy).padding(16.dp))
        } else {
            Column(
                Modifier.padding(odstepy).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(zadanie.tytul, style = MaterialTheme.typography.headlineSmall)
                ZnacznikPriorytetu(zadanie.priorytet)
                Text(zadanie.opis)
                Text(if (zadanie.zrobione) "Zrobione" else "Do zrobienia")
            }
        }
    }
}