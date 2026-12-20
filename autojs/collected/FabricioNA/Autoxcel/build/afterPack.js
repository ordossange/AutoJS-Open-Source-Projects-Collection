// Aplica ícone e metadados no .exe sem depender do winCodeSign (que exige privilégio de symlink no Windows).
const path = require('path');
const rcedit = require('rcedit');

module.exports = async function afterPack(context) {
  if (context.electronPlatformName !== 'win32') return;
  const info = context.packager.appInfo;
  const exe = path.join(context.appOutDir, `${info.productFilename}.exe`);
  await rcedit(exe, {
    icon: path.join(context.packager.projectDir, 'build', 'icon.ico'),
    'version-string': {
      ProductName: info.productName,
      FileDescription: info.productName,
      CompanyName: info.companyName || 'VisuEditPlanilhas',
    },
    'file-version': info.version,
    'product-version': info.version,
  });
};
