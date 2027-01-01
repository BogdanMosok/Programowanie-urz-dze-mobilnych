package pl.merito.zadania.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun Nawigacja() {
    val nav = rememberNavController()
    val vm: ZadaniaViewModel = viewModel()
    val dane by vm.zadania.collectAsStateWithLifecycle()
    val zadania = dane ?: run {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    NavHost(navController = nav, startDestination = "lista") {
        composable("lista") {
            EkranListy(
                zadania = zadania.filterNot { it.zrobione },
                zrobione = false,
                onZakladka = { trasa ->
                    nav.navigate(trasa) {
                        launchSingleTop = true
                        popUpTo("lista") { saveState = true }
                        restoreState = true
                    }
                },
                onDodaj = { nav.navigate("dodaj") },
                onOtworz = { nav.navigate("szczegoly/$it") },
                onZaznacz = { vm.przelacz(it) },
                onKalorie = { nav.navigate("kalorie") },
                onOAplikacji = { nav.navigate("o-aplikacji") },
            )
        }
        composable("zrobione") {
            EkranListy(
                zadania = zadania.filter { it.zrobione },
                zrobione = true,
                onZakladka = { trasa ->
                    nav.navigate(trasa) {
                        launchSingleTop = true
                        popUpTo("lista") { saveState = true }
                        restoreState = true
                    }
                },
                onDodaj = { nav.navigate("dodaj") },
                onOtworz = { nav.navigate("szczegoly/$it") },
                onZaznacz = { vm.przelacz(it) },
                onKalorie = { nav.navigate("kalorie") },
                onOAplikacji = { nav.navigate("o-aplikacji") },
            )
        }
        composable("dodaj") {
            EkranDodawania(
                onWstecz = { nav.popBackStack() },
                onZapisz = { tytul, opis, priorytet ->
                    vm.dodaj(tytul, opis, priorytet) {
                        if (nav.currentDestination?.route == "dodaj") nav.popBackStack()
                    }
                },
            )
        }
        composable(
            "szczegoly/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType }),
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: return@composable
            val zadanie = zadania.find { it.id == id }
            EkranSzczegolow(
                zadanie = zadanie,
                onWstecz = { nav.popBackStack() },
                onEdytuj = { nav.navigate("edytuj/$id") },
                onUsun = {
                    if (zadanie != null) vm.usun(zadanie) {
                        if (nav.currentDestination?.route == "szczegoly/{id}") nav.popBackStack()
                    }
                },
            )
        }
        composable(
            "edytuj/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType }),
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: return@composable
            val zadanie = zadania.find { it.id == id }
            EkranEdycji(
                zadanie = zadanie,
                onWstecz = { nav.popBackStack() },
                onZapisz = { tytul, opis, priorytet ->
                    if (zadanie != null) vm.zmien(
                        zadanie.copy(tytul = tytul, opis = opis, priorytet = priorytet),
                    ) {
                        if (nav.currentDestination?.route == "edytuj/{id}") nav.popBackStack()
                    }
                },
            )
        }
        composable("kalorie") { EkranKalorii(onWstecz = { nav.popBackStack() }) }
        composable("o-aplikacji") { EkranOAplikacji(onWstecz = { nav.popBackStack() }) }
    }
}