# Laboratorium 5 - nawigacja w aplikacjach mobilnych

Aplikacja „Zadania” w Kotlinie, Jetpack Compose i Material 3. Projekt rozwija aplikację z laboratorium 4. Zadania są zapisywane lokalnie w bazie Room. Jeden `ZadaniaViewModel` udostępnia dane ekranom.

## Uruchomienie

Otwórz katalog `lab5` w Android Studio. Użyj JDK 21 i Android SDK 36. Uruchom konfigurację `app` na emulatorze lub urządzeniu.

## Zadanie 1 - edycja

Na ekranie szczegółów wybierz ikonę ołówka. Formularz zawiera aktualny tytuł, opis i priorytet. Przycisk „Zapisz” wywołuje `vm.zmien(...)` i po zapisaniu wraca do szczegółów. Tytuł musi mieć co najmniej 3 znaki, a opis co najmniej 5.

## Zadanie 2 - dolne menu

Zakładki „Do zrobienia” i „Zrobione” filtrują zadania według pola `zrobione`. Zmiana zakładki używa `launchSingleTop`, `popUpTo("lista") { saveState = true }` i `restoreState = true`. Zaznaczenie pola przenosi zadanie do odpowiedniej zakładki.

## Zadanie 3 - graf nawigacji

```mermaid
flowchart TD
    L["lista - Do zrobienia"] <--> Z["zrobione - Zrobione"]
    L --> D["szczegoly/{id}"]
    Z --> D
    D --> E["edytuj/{id}"]
    E -->|"Zapisz / Wstecz"| D
    D -->|"Wstecz"| L
    L --> A["dodaj"]
    A -->|"Zapisz / Wstecz"| L
    Z -->|"Wstecz"| L
    L --> K["kalorie"]
    Z --> K
    L --> O["o-aplikacji"]
    Z --> O
```

Identyfikator zadania jest przekazywany w trasie. Ekran wyszukuje aktualne zadanie we wspólnych danych ViewModelu. Przycisk systemowy Wstecz oraz strzałka w pasku tytułu zdejmują bieżący ekran ze stosu. Z dowolnej zakładki powrót ze szczegółów prowadzi do zakładki, z której je otwarto.

## Sprawdzenie ręczne

1. Dodaj zadanie przyciskiem +.
2. Otwórz szczegóły, wybierz ołówek, zmień dane i zapisz.
3. Zaznacz zadanie jako wykonane i przełącz zakładkę „Zrobione”.
4. Kilka razy przełącz zakładki i sprawdź przycisk Wstecz oraz strzałkę w szczegółach.
5. Uruchom aplikację ponownie i sprawdź, czy zadania pozostały w bazie.
