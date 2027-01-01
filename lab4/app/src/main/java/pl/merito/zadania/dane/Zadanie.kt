package pl.merito.zadania.dane

enum class Priorytet { NISKI, SREDNI, WYSOKI }

data class Zadanie(
    val id: Int,
    val tytul: String,
    val opis: String,
    val priorytet: Priorytet,
    val zrobione: Boolean = false,
)
