import { registerRootComponent } from 'expo';

// CRITICAL FIX: Use universal import (* as AppExports) to prevent
// "Cannot read property 'default' of undefined" crashes.
import * as AppExports from './App'; 

// CRITICAL LOGIC: 
// 1. If App.tsx has 'export default', use AppExports.default.
// 2. If App.tsx has 'export const App', use AppExports.App.
// 3. Fallback to the module itself if neither exists (rare but safe).
const App = AppExports.default || AppExports.App || AppExports;

// registerRootComponent calls AppRegistry.registerComponent('main', () => App);
// It also ensures that whether you load the app in Expo Go or in a native build,
// the environment is set up appropriately
registerRootComponent(App);