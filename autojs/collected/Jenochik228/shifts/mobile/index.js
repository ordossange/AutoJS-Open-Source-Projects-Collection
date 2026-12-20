// localStorage на телефоне (тот же синхронный API, что у сайта) — до всех остальных модулей: они читают сохранённое сразу при загрузке
import 'expo-sqlite/localStorage/install';
import 'react-native-gesture-handler';
import { registerRootComponent } from 'expo';
import App from './App';

registerRootComponent(App);
