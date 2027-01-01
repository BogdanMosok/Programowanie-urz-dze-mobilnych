package pl.merito.zadania.ui

import androidx.compose.runtime.Composable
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

    NavHost(navController = nav, startDestination = "lista") {
        composable("lista") {
            EkranListy(
                vm = vm,
                onDodaj = { nav.navigate("dodaj") },
                onOtworz = { id -> nav.navigate("szczegoly/$id") },
                onOAplikacji = { nav.navigate("o-aplikacji") },
            )
        }
        composable("dodaj") {
            EkranDodawania(vm = vm, onGotowe = { nav.popBackStack() })
        }
        composable(
            route = "szczegoly/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType }),
        ) { wpis ->
            val id = wpis.arguments?.getInt("id") ?: return@composable
            EkranSzczegolow(vm = vm, id = id, onWstecz = { nav.popBackStack() })
        }
        composable("o-aplikacji") {
            EkranOAplikacji(onWstecz = { nav.popBackStack() })
        }
    }
}
