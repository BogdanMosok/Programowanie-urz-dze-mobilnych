package pl.merito.zadania.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import pl.merito.zadania.dane.Priorytet

val Priorytet.etykieta: String
    get() = when (this) {
        Priorytet.NISKI -> "Niski"
        Priorytet.SREDNI -> "Średni"
        Priorytet.WYSOKI -> "Wysoki"
    }

val Priorytet.kolor: Color
    get() = when (this) {
        Priorytet.NISKI -> Color(0xFF2E7D32)
        Priorytet.SREDNI -> Color(0xFFF9A825)
        Priorytet.WYSOKI -> Color(0xFFC62828)
    }

@Composable
fun ZnacznikPriorytetu(priorytet: Priorytet) {
    Text(
        text = priorytet.etykieta,
        color = Color.White,
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier
            .background(priorytet.kolor, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp),
    )
}
