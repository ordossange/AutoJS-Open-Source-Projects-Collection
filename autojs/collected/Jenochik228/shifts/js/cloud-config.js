/* Мои смены: подключение облака (Firebase). Пока поля пустые, раздел «Аккаунт» выключен и приложение работает как раньше.
   Где взять значения — в README, раздел «Аккаунт и облако». Ключ apiKey не секретный: доступ к данным закрывают правила Firestore. */
const CLOUD={
  apiKey:'AIza_REDACTED',      // Firebase → Project settings → General → Web API Key
  projectId:'shifts-dda19',    // Firebase → Project settings → General → Project ID
  aiUrl:'https://shifts-ai.jenochik-shifts.workers.dev'      // адрес сервера разбора листов (папка server/), например https://shifts-ai.ИМЯ.workers.dev; пусто — разбор нейросетью выключен
};
