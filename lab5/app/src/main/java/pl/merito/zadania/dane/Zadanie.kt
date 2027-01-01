package pl.merito.zadania.dane

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class Priorytet { NISKI, SREDNI, WYSOKI }

@Entity(tableName = "zadania")
data class Zadanie(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tytul: String,
    val opis: String = "",
    val priorytet: Priorytet = Priorytet.SREDNI,
    val zrobione: Boolean = false,
)
