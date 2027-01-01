# Laboratorium 4 — listy, formularze i stan

Projekt Android Studio w Kotlinie i Jetpack Compose, przygotowany na podstawie aplikacji wzorcowej „Zadania”.

## Uruchomienie

Otwórz folder projektu w Android Studio, wybierz JDK 21 dla Gradle i uruchom konfigurację `app` na emulatorze. Wymagany jest Android SDK 36.

## Zadanie 1 — obrót ekranu

Na ekranie „Nowe zadanie” wpisz tytuł i opis. Obróć emulator przyciskiem obrotu. Przy wyłączonym przełączniku „Test obrotu z remember” pola korzystają z `rememberSaveable`.

Włącz przełącznik, wpisz tekst ponownie i obróć emulator. W tym trybie pola korzystają z `remember`. Przełączenie trybu również czyści pola.

Obserwacja z emulatora: po obrocie z `rememberSaveable` wpisany tytuł „Test obrotu” pozostał w polu. Po przełączeniu na `remember`, wpisaniu „Test remember” i ponownym obrocie tytuł zniknął. Aktywność została odtworzona, a `remember` utworzył nowy stan.

## Zadanie 2 — licznik kalorii

Na liście zadań wybierz „Licznik kalorii”. Wpisz produkt i liczbę kcal od 1 do 5000. Przycisk „Dodaj” jest aktywny po poprawnym wypełnieniu pól. Wpisy można usuwać przyciskiem kosza, a suma aktualizuje się automatycznie.

Lista jest przechowywana w `remember { mutableStateListOf<Wpis>() }`. Bezstanowy komponent `WierszWpisu` otrzymuje wpis i funkcję usuwania. Dane licznika są tymczasowe i mogą zniknąć po opuszczeniu ekranu lub odtworzeniu aktywności.

## Zadanie 3 — lista i formularz

Przycisk + otwiera formularz. Tytuł musi mieć co najmniej 3 znaki, a opis co najmniej 5. Można wybrać priorytet, otworzyć szczegóły, oznaczyć zadanie jako wykonane lub je usunąć. Lista używa `LazyColumn` ze stabilnymi kluczami i pokazuje komunikat, gdy jest pusta.

Dane zadań są przechowywane w pamięci za pomocą `mutableStateListOf`. Po odtworzeniu aktywności lub zamknięciu aplikacji mogą zostać utracone. Baza Room jest przewidziana na kolejne laboratorium.
