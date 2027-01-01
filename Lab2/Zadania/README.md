# Zadania — laboratorium 2

Projekt wzorcowy z Moodle, uzupełniony o zasoby angielskie i wersję 1.1.

## Zadanie 1 — cykl życia Activity

W Logcat ustaw filtr `tag:Cykl`. Metody cyklu życia zapisują komunikaty przez `Log.d` w `MainActivity`.

Poniższe sekwencje są oczekiwane dla typowego działania Androida. Rzeczywisty zapis zależy od wersji systemu i stanu procesu.

1. **Home** — `onPause → onStop`.
2. **Powrót z ekranu głównego** — `onStart → onResume`, jeśli proces i aktywność nadal istnieją.
3. **Obrót ekranu** — zwykle `onPause → onStop → onDestroy → onCreate → onStart → onResume`.
4. **Wstecz** — przy zamknięciu aktywności `onPause → onStop → onDestroy`. Na nowszych wersjach Androida przycisk Wstecz na głównej aktywności może przenieść zadanie do tła i wywołać tylko `onPause → onStop`.

## Zadanie 2 — język i wersja

- Polskie zasoby znajdują się w `app/src/main/res/values/strings.xml`.
- Angielskie zasoby znajdują się w `app/src/main/res/values-en/strings.xml`.
- Tytuł listy po ustawieniu języka English to **My tasks**.
- W `app/build.gradle.kts` ustawiono `versionName = "1.1"`. Wersja jest widoczna w informacjach o aplikacji w ustawieniach Androida.

## Uruchomienie

Otwórz katalog w Android Studio, wybierz JDK 21, zsynchronizuj Gradle i uruchom moduł `app` na emulatorze.
