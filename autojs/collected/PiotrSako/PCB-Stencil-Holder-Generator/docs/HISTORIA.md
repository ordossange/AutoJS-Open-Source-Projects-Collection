# Historia projektu i ustalenia

Zapis rozmowy z Claude Code (4 listopada 2026), z której powstała aplikacja. Kolejność jak w rozmowie.

## 1. Start: generator trzymaczy

**Prośba:** prosta aplikacja webowa do tworzenia trzymaczy do płytek i stencili do nakładania pasty SMD. Trzymacze mają wyglądać mniej więcej jak na zrzutach w [referencja/](referencja/): [izometria.png](referencja/izometria.png) i [widok-z-gory.png](referencja/widok-z-gory.png). Użytkownik zaproponował też przesłanie przykładowego pliku 3D trzymacza. **Nie został jeszcze przesłany.**

**Odczytane z rysunku** (proporcje, przy założeniu podstawy 100 × 100 mm):

- kwadratowa podstawa, w środku gniazdo na płytkę około 50 × 50 mm
- w gnieździe półka około 5,6 mm i otwór przelotowy
- wycięcia na palce po lewej i prawej: okręgi R około 9 mm ze środkiem dokładnie na krawędzi gniazda, połączone prostokątem z otworem (kształt „stadionu”)
- półokrągłe wycięcie R około 11 mm na środku dolnej krawędzi
- dwie wystające listwy przy górnych narożnikach, wzdłuż lewej i prawej krawędzi: około 5,3 × 27,5 mm, wysokość mniej więcej równa grubości płyty
- grubość płyty około 2,5–3 mm

**Zrobione:**

- formularz parametrów generowany z listy
- podgląd 3D w stylu CAD, jak na zrzutach (tło #2e3440, szary model, czarne krawędzie)
- eksport STL
- zapis i wczytanie parametrów jako JSON, automatyczny zapis w przeglądarce
- walidacja: za cienkie dno, gniazdo poza podstawą, kolizje wycięć i listew, model rozpadający się na części
- podcięcia w narożnikach gniazda (ostre rogi PCB a zaokrąglone rogi wydruku)
- opcja „Pokaż płytkę”
- `uruchom.bat`

## 2. Okrągłe płytki

**Prośba:** możliwość okrągłych płytek.

**Zrobione:**

- pole „Kształt” (prostokątna / okrągła) i „Średnica”
- gniazdo i otwór są okrągłe; gniazdo jest wielokątem opisanym na okręgu, więc nigdy nie jest za ciasne
- podcięcia narożników tylko dla prostokątnych
- walidacja kolizji liczona dokładnie dla koła
- nazwa pliku `…_fi50x1.6mm.stl`

## 3. Tłumaczenie na angielski

**Prośba:** wersja angielska.

**Zrobione:**

- przełącznik PL / EN w nagłówku; domyślny język według przeglądarki, potem zapamiętany
- przetłumaczone wszystko: etykiety, podpowiedzi, opcje, komunikaty, panel informacji, tytuł strony, nazwa pliku (`trzymacz_…` / `pcb_holder_…`)
- liczby formatowane zgodnie z językiem (0,2 / 0.2)

## 4. Wymiary od szablonu, nie od podstawy

**Prośba (sens):** wymiary nie powinny być liczone od podstawy, tylko od rozmiaru szablonu (stencila). Użytkownik podaje rozmiar szablonu i to on ma się mieścić między listwami pozycjonującymi.

**Zrobione:**

- usunięte pola szerokości i wysokości podstawy
- nowa sekcja „Szablon (stencil)”: szerokość, wysokość, luz przy listwach (domyślnie 0,2 mm)
- szerokość podstawy = szablon + 2 × luz + 2 × szerokość listwy
- wysokość podstawy = wysokość szablonu
- w panelu informacji wiersz „Między listwami”
- sprawdzone pomiarem siatki: odstęp między listwami = szablon + 2 × luz

**Do ewentualnej zmiany:** założono, że wysokość podstawy jest równa wysokości szablonu. Proponowany, niezrobiony jeszcze parametr: dłuższa lub krótsza podstawa niż szablon.

## 5. Tryb automatyczny

**Prośba (sens):** tryb auto, w którym użytkownik podaje tylko kształt i rozmiar płytki oraz szablonu, a reszta dobiera się pod skalę i z sensem. Przykład: koło 20 mm → półka 2 mm i wycięcia na palce 3 mm; przy większych płytkach większe. Skala nie musi być liniowa, ma logicznie dobrze działać. Sprawdzić na popularnych i nieregularnych rozmiarach, np. 45,76 mm.

**Zrobione:** `js/auto.js` (szczegóły reguł w [CLAUDE.md](../CLAUDE.md)). Tryb ręczny startuje od wartości dobranych automatycznie.

**Wyniki testu** (szablon ≈ płytka + 40 mm, zaokrąglony w górę do 10):

| Płytka | Szablon | Podstawa [mm] | Luz | Półka | Palce R | Wycięcie R | Listwy sz/dł/wys |
|---|---|---|---|---|---|---|---|
| okrągła 20 | 60×60 | 2,8 | 0,15 | 2 | 3 | 6 | 4/19/2 |
| okrągła 25,4 | 70×70 | 2,9 | 0,15 | 2,75 | 4,25 | 7 | 4/21/2 |
| okrągła 32 | 80×80 | 2,9 | 0,15 | 3,5 | 5,5 | 8,5 | 4,5/23/2,5 |
| okrągła 45,76 | 90×90 | 3 | 0,2 | 4,75 | 8,5 | 10 | 5/25/2,5 |
| okrągła 60 | 100×100 | 3,1 | 0,2 | 5,5 | 9,5 | 11 | 5/27/2,5 |
| okrągła 100 | 140×140 | 3,4 | 0,2 | 6,5 | 10,5 | 11,5 | 5,5/33/2,5 |
| 10×10 | 50×50 | 2,8 | 0,15 | 1,2 | 1,5 | 5 | 3,5/16/1,5 |
| 20×20 | 60×60 | 2,8 | 0,15 | 2 | 3 | 6 | 4/19/2 |
| Arduino Nano 43,18×17,78 | 90×60 | 3 | 0,2 | 1,9 | 4,5 | 6 | 4/19/2 |
| Pi Pico 51×21 | 100×70 | 3 | 0,2 | 2,25 | 5,5 | 7 | 4/21/2 |
| ESP32 48,26×27,94 | 90×70 | 3 | 0,2 | 3 | 6,5 | 7 | 4/21/2 |
| 45,76×33,1 | 90×80 | 3 | 0,2 | 3,75 | 7 | 8,5 | 4,5/23/2,5 |
| 50×50 | 90×90 | 3 | 0,2 | 5 | 9 | 10 | 5/25/2,5 |
| Pi Zero 65×30 | 110×70 | 3,2 | 0,2 | 3,25 | 8 | 7 | 4/21/2 |
| Arduino Uno 68,58×53,34 | 110×100 | 3,2 | 0,2 | 5 | 9,5 | 11 | 5/27/2,5 |
| Raspberry Pi 85×56 | 130×100 | 3,3 | 0,2 | 5 | 9,5 | 11 | 5/27/2,5 |
| 100×100 | 140×140 | 3,4 | 0,2 | 6,5 | 10,5 | 11,5 | 5,5/33/2,5 |
| Eurocard 160×100 | 200×140 | 3,8 | 0,3 | 6,5 | 10,5 | 11,5 | 5,5/33/2,5 |
| wąska 100×15 | 140×60 | 3,4 | 0,2 | 1,7 | 4,5 | 6 | 4/19/2 |

**Ciasne szablony** (płytka + 10 / + 4 / + 0 mm łącznie):

- wycięcie na krawędzi znika
- wycięcia na palce maleją
- przy szablonie równym płytce pojawia się błąd „gniazdo nie mieści się”

**Wynik:** wszystkie przypadki z zapasem ≥ 10 mm na stronę dają jedną szczelną bryłę bez ostrzeżeń.

## 6. Ukrywanie pól w trybie auto

**Prośba:** w trybie automatycznym mają się całkiem chować wszystkie ustawienia, których nie można zmienić.

**Zrobione:** w auto widać tylko sekcje Tryb, Płytka PCB (kształt, wymiary, grubość) i Szablon (szerokość, wysokość). Tryb ręczny pokazuje wszystkie 9 sekcji.

## 7. GitHub i luz płytki (5 listopada 2026)

- Projekt jest na GitHubie: https://github.com/PiotrSako/PCB-Stencil-Holder-Generator, wersja online przez GitHub Pages: https://piotrsako.github.io/PCB-Stencil-Holder-Generator/. README po angielsku.
- **Prośba:** domyślny luz PCB ma wynosić 0,05 mm.
- **Zrobione:** luz płytki w gnieździe to teraz stałe 0,05 mm na stronę, w trybie auto i jako domyślna wartość w trybie ręcznym. Wcześniej rósł z rozmiarem płytki (0,15–0,3 mm), więc kolumna „Luz” w tabeli z punktu 5 jest nieaktualna. Luz szablonu przy listwach (0,2 mm) bez zmian.

## Czego nie sprawdzono

- Żaden STL nie był jeszcze drukowany ani otwierany w slicerze. Poprawność siatki jest sprawdzona tylko programowo: status manifold i jedna część.
- Przycisk „Pobierz STL” generuje plik poprawnej długości (84 + 50 × liczba trójkątów bajtów), ale samo pobieranie nie było klikane w teście.

## Pomysły na dalszy ciąg (niezrobione)

- Dopasowanie proporcji domyślnych do przykładowego pliku 3D użytkownika, gdy go prześle (STEP/STL).
- Parametr długości podstawy innej niż wysokość szablonu.
- Generowanie samego szablonu z warstwy pasty Gerbera (np. eksport STL/SVG szablonu).
- Wydruk testowy i ewentualna korekta luzu płytki (`q.clearance` w `js/auto.js` i `def` pola `clearance` w `js/params.js`) pod konkretną drukarkę.
