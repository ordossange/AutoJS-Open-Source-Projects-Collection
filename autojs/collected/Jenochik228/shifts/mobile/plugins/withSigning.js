// Подпись Android-сборки ключом загрузки Google Play (тот же ключ, что был у прежней оболочки — приложение обновляется, а не ставится заново).
// Ключ лежит вне git: ../android/signing/keystore.properties и upload.jks. Без них release-сборка подписывается отладочным ключом.
const { withAppBuildGradle } = require('expo/config-plugins');

module.exports = function withSigning(config) {
  return withAppBuildGradle(config, cfg => {
    let g = cfg.modResults.contents;
    if (g.includes('shiftsKeyProps')) return cfg;
    g = g.replace(/android\s*\{/, `def shiftsKeyProps = new Properties()
def shiftsKeyFile = rootProject.file('../../android/signing/keystore.properties')
if (shiftsKeyFile.exists()) shiftsKeyFile.withInputStream { shiftsKeyProps.load(it) }

android {`);
    g = g.replace(/signingConfigs\s*\{/, `signingConfigs {
        if (shiftsKeyProps['storeFile']) {
            upload {
                storeFile rootProject.file('../../android/' + shiftsKeyProps['storeFile'])
                storePassword shiftsKeyProps['storePassword']
                keyAlias shiftsKeyProps['keyAlias']
                keyPassword shiftsKeyProps['keyPassword']
            }
        }`);
    // release подписываем ключом загрузки, если он есть
    g = g.replace(/(release\s*\{[\s\S]*?)signingConfig signingConfigs\.debug/, `$1signingConfig shiftsKeyProps['storeFile'] ? signingConfigs.upload : signingConfigs.debug`);
    cfg.modResults.contents = g;
    return cfg;
  });
};
