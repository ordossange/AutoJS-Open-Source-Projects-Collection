# Trzymacz PCB do nakładania pasty – kontekst projektu

Parametryczny generator (aplikacja webowa) trzymaczy do druku 3D. Trzymacz to płyta z gniazdem na płytkę PCB i listwami do pozycjonowania szablonu (stencila) przy nakładaniu pasty lutowniczej SMD. Wynik: plik STL.

Użytkownik pisze po polsku i tak mu odpowiadaj. Pełna historia ustaleń jest w [docs/HISTORIA.md](docs/HISTORIA.md), a wygląd docelowy na obrazkach w [docs/referencja/](docs/referencja/).

## Uruchomienie

- `uruchom.bat` albo `python -m http.server 8765`, potem http://localhost:8765/
- Konfiguracja podglądu dla Claude Code jest w `.claude/launch.json` (nazwa `web-stencil`, port 8765, wymaga Pythona w PATH).
- Otwarcie `index.html` z dysku (`file://`) **nie działa**, bo przeglądarka nie ładuje wtedy modułów ES z plików lokalnych.
- Biblioteki idą z CDN przez import map w `index.html`, więc potrzebny jest internet:
  - `three@0.186.1`: podgląd i OrbitControls
  - `manifold-3d@3.5.4`: operacje boolowskie, szczelne bryły
- Brak builda, brak npm. Czysty HTML + moduły ES.

## Struktura

| Plik | Rola |
|---|---|
| `index.html` | szkielet, import map, statyczne teksty z `data-i18n` |
| `style.css` | ciemny motyw (paleta Nord jak na zrzutach referencyjnych), responsywny poniżej 820 px |
| `js/params.js` | **jedyne źródło parametrów**: sekcje, pola, wartości domyślne, min/max, `showIf`, `input`, teksty PL/EN przez `L('pl', 'en')`. Formularz generuje się z tej listy. |
| `js/auto.js` | tryb automatyczny `autoParams(p)`: dobiera wszystkie pola bez `input: true` |
| `js/geometry.js` | `derive()` (wymiary pochodne), `validate()` (komunikaty jako pary `[klucz, zmienne]`), `buildHolder()` (bryła z manifold-3d) |
| `js/viewer.js` | podgląd three.js: kamera ortogonalna, oś Z w górę, krawędzie, widoki iso/góra/dół, zielona „płytka” |
| `js/stl.js` | zapis binarnego STL |
| `js/i18n.js` | słowniki PL/EN, `t(klucz, zmienne)`, `tr({pl, en})`, `num()` (format liczb zależny od języka) |
| `js/main.js` | formularz, tryby, zapis do localStorage, przyciski, przebudowa modelu |

## Geometria (układ współrzędnych)

- Środek podstawy w (0, 0), Y w górę rysunku, Z to grubość (spód na Z = 0).
- **Podstawa wynika z szablonu, nie jest podawana:**
  - szerokość = stencilW + 2·stencilGap + 2·railW (gdy listwy wyłączone: = stencilW)
  - wysokość = stencilH
  - szablon z luzem mieści się dokładnie między listwami
- Bryła powstaje tak:
  1. obrys 2D minus wycięcia przelotowe (wycięcie na krawędzi, otwór pod płytką, wycięcia na palce), wyciągnięty na grubość podstawy
  2. minus gniazdo od góry, głębokość = grubość PCB + korekta
  3. plus listwy na Z = baseT, przycięte do obrysu i bez części nad gniazdem
- Wycięcia na palce to „stadion”: okręgi o środku na krawędzi gniazda plus prostokąt łączący je przez półkę z otworem (tylko gdy jest otwór).
- Okrągła płytka: w `derive()` pw = ph = średnica gniazda. Gniazdo jest wielokątem **opisanym** na okręgu, więc nigdzie nie jest węższe niż nominał.
- Obiekty WASM manifold trzeba zwalniać (`delete()`). `buildHolder` zbiera je w `tmp` i zwalnia w `finally`.
- Po zbudowaniu sprawdzane są `status()` i liczba części (`decompose()`). Więcej niż jedna część daje ostrzeżenie.

## Tryby

- **Automatyczny** (domyślny):
  - użytkownik podaje tylko pola z `input: true`: tryb, kształt, wymiary i grubość PCB, wymiary szablonu
  - pozostałe pola i całe sekcje są **ukryte** (klasy `.is-auto .field.auto` i `.auto-only`)
- **Ręczny**: przełączenie z auto kopiuje dobrane wartości do parametrów (`onFormChange` w `main.js`).
- `effective()` w `main.js` daje parametry faktycznie użyte do modelu. Zapis JSON zapisuje `effective()`.

### Reguły auto (`js/auto.js`)

- Krzywe to punkty kontrolne `[rozmiar, wartość]`. Interpolacja jest w skali **logarytmicznej** rozmiaru, więc wartości rosną wolniej niż liniowo.
- Potem wartości są przycinane do dostępnego miejsca:
  - `MIN_MATERIAL` = 3 mm
  - wycięcie na palce ≤ 30% boku płytki (czyli szerokość slotu ≤ 60%)
  - półka ≤ 30% krótszego boku
- Kotwica od użytkownika: **koło 20 mm → półka 2 mm, wycięcia na palce R3**.
- Luz płytki w gnieździe: **stałe 0,05 mm na stronę** (ustalenie użytkownika), bez krzywej.
- Wysokości referencyjne z obrazka: płytka 50 mm → półka 5, palce R9, podstawa 3 mm, wycięcie na krawędzi R11 przy szablonie 100 mm, listwy 5×27×2,5 mm.
- Zaokrąglanie do „ładnych” wartości: 0,1 / 0,25 / 0,5 mm zależnie od wielkości. Wartości ograniczone limitem są zaokrąglane w dół.
- Gdy brakuje miejsca:
  - wycięcie na krawędzi znika (R < 3)
  - wycięcia na palce maleją albo przechodzą z osi x na y; poniżej R1,5 znikają
  - otwór przelotowy znika, gdy krótszy bok < 8 mm
- `validate()` ostrzega, gdy szablon wystaje mniej niż 10 mm poza płytkę z każdej strony (`STENCIL_MARGIN`).

## Konwencje

- Komentarze w kodzie po polsku, zwięzłe. Nazwy w kodzie po angielsku.
- Nowe pole formularza: dodaj je w `params.js` z `L('…', '…')`. Jeśli jest wpisywane też w auto, daj `input: true`. Jeśli nie, `autoParams` musi je ustawiać.
- Nowy komunikat: klucz w obu słownikach w `i18n.js`. Z `validate()` zwracaj `['klucz', { zmienne }]`. Liczby w zmiennych formatuje `num()`.
- Statyczne teksty w HTML dostają `data-i18n="klucz"`. Elementu z dziećmi nie tłumacz przez `textContent`, tylko owiń tekst w `<span>`.
- localStorage:
  - `pcb-holder-params-v1`: parametry
  - `pcb-holder-lang`: język
  - `sanitize()` uzupełnia brakujące klucze domyślnymi i odrzuca nieznane wartości select

## Testowanie

- Po zmianach uruchom podgląd i sprawdź konsolę oraz zrzut.
- Macierz testowa trybu auto jest w [docs/test-matrix.js](docs/test-matrix.js). W konsoli przeglądarki na działającej aplikacji:

  ```js
  (await import('/docs/test-matrix.js')).run()
  ```

  Wypisuje tabelę dobranych wartości dla popularnych płytek i liczbę problemów, czyli błędów, ostrzeżeń albo modelu z więcej niż jedną częścią.
- Oczekiwane: 0 problemów dla szablonów z zapasem ≥ 10 mm na stronę.
