package pl.merito.zadania.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import pl.merito.zadania.dane.Zadanie

@Composable
fun Nawigacja() {
    val nav = rememberNavController()
    // Dane są wspólne dla ekranów i istnieją tylko w pamięci.
    val zadania = remember { mutableStateListOf<Zadanie>() }
    val wstecz: () -> Unit = { nav.popBackStack(); Unit }

    NavHost(navController = nav, startDestination = "lista") {
        composable("lista") {
            EkranListy(
                zadania = zadania,
                onDodaj = { nav.navigate("dodaj") },
                onOtworz = { nav.navigate("szczegoly/$it") },
                onZaznacz = { id ->
                    val index = zadania.indexOfFirst { it.id == id }
                    if (index >= 0) zadania[index] = zadania[index].copy(zrobione = !zadania[index].zrobione)
                },
                onKalorie = { nav.navigate("kalorie") },
                onOAplikacji = { nav.navigate("o-aplikacji") },
            )
        }
        composable("dodaj") {
            EkranDodawania(
                onWstecz = wstecz,
                onZapisz = { tytul, opis, priorytet ->
                    val id = (zadania.maxOfOrNull { it.id } ?: 0) + 1
                    zadania.add(Zadanie(id, tytul.trim(), opis.trim(), priorytet))
                    nav.popBackStack()
                },
            )
        }
        composable(
            route = "szczegoly/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType }),
        ) { entry ->
            val id = entry.arguments?.getInt("id")
            val zadanie = zadania.find { it.id == id }
            EkranSzczegolow(zadanie, onWstecz = wstecz, onUsun = {
                if (zadanie != null) zadania.remove(zadanie)
                nav.popBackStack()
            })
        }
        composable("kalorie") { EkranKalorii(onWstecz = wstecz) }
        composable("o-aplikacji") { EkranOAplikacji(onWstecz = wstecz) }
    }
}
