package id.ac.itera.laporkampus.nav

import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination

enum class ModeTab { POLOS, TANPA_RESTORE, PINDAH_TAB }

val MODE_TAB = ModeTab.PINDAH_TAB

fun pindahTab(nav: NavController, rute: Any) {
    nav.navigate(rute) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

fun pindahTabTanpaRestore(nav: NavController, rute: Any) {
    nav.navigate(rute) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
    }
}

fun klikTab(nav: NavController, rute: Any) = when (MODE_TAB) {
    ModeTab.POLOS -> nav.navigate(rute)
    ModeTab.TANPA_RESTORE -> pindahTabTanpaRestore(nav, rute)
    ModeTab.PINDAH_TAB -> pindahTab(nav, rute)
}
