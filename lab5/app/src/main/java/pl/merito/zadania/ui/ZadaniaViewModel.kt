package pl.merito.zadania.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import pl.merito.zadania.dane.BazaDanych
import pl.merito.zadania.dane.Priorytet
import pl.merito.zadania.dane.Zadanie

class ZadaniaViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = BazaDanych.pobierz(app).zadanieDao()

    val zadania: StateFlow<List<Zadanie>?> = dao.wszystkie()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun dodaj(tytul: String, opis: String, priorytet: Priorytet, onGotowe: () -> Unit) =
        viewModelScope.launch {
            dao.dodaj(Zadanie(tytul = tytul.trim(), opis = opis.trim(), priorytet = priorytet))
            onGotowe()
        }

    fun zmien(zadanie: Zadanie, onGotowe: () -> Unit) = viewModelScope.launch {
        dao.zmien(zadanie)
        onGotowe()
    }

    fun przelacz(zadanie: Zadanie) = viewModelScope.launch {
        dao.zmien(zadanie.copy(zrobione = !zadanie.zrobione))
    }

    fun usun(zadanie: Zadanie, onGotowe: () -> Unit) = viewModelScope.launch {
        dao.usun(zadanie)
        onGotowe()
    }
}