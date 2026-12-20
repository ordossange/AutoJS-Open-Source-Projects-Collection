# Сборка и проверка

Всё нужное для выкладки — здесь, в `_build`. Папка `node_modules` появляется после `npm i` (около 60 МБ) и в архивы не кладётся: она восстанавливается одной командой.

## Собрать выкладку
```
cd _build
npm i                         # один раз
node build.js ../../mafia-host   # куда положить готовую папку для Cloudflare Pages
```
Сборка: обфусцирует и сжимает скрипты, даёт файлам имена по содержимому, переименовывает картинки в `a/`, ставит версию (время по Тбилиси) и список файлов в `sw.js`, проверяет, что в выкладку не утекли ники и исходные имена.

## Проверить
```
node tests/logic.test.js                              # правила партии на исходнике
LOGIC=../../mafia-host/logic.*.js node tests/logic.test.js   # то же на собранном файле
python3 tests/ui.test.py <папка-приложения> [метка]    # интерфейс на одном телефоне
python3 tests/sync.test.py <папка-приложения> [папка-прежней-версии]   # облако на нескольких телефонах
python3 tests/auto.test.py <папка-приложения> [метка]   # игра без ведущего: по кругу и по ссылкам
```
Для python-тестов нужен Playwright с Chromium (`pip install playwright && playwright install chromium`). Облако в тестах — `tests/cloudsim.py`: хранилище, атомарная сверка версий и права как в `firestore.rules`.

На Windows: `python` вместо `python3`, перед тестами `$env:PYTHONUTF8=1` (PowerShell) — иначе Python читает файлы тестов в cp1251. Переменная `LOGIC` в PowerShell: `$env:LOGIC=(Get-Item ..\..\mafia-host\logic.*.js).FullName`.

## Правила Firestore
`firestore.rules` — целиком вставить в Firebase Console → Firestore → Rules → Publish. Комментарии в файле только на английском.
