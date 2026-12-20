3-Probe Debugger permet de déboguer depuis un ordinateur les scripts AutoJs6 de votre téléphone. Une fois VS Code, un IDE JetBrains, Neovim ou un autre éditeur compatible DAP (Debug Adapter Protocol) connecté au plugin, vous pouvez poser des points d'arrêt, avancer pas à pas et examiner les piles d'appels et les variables. Il prend en charge les scripts JavaScript, ainsi que les scripts TypeScript et Node.js avec les plugins correspondants.

### Prise en main

1. Activez 3-Probe Debugger dans le "Centre des plugins" d'AutoJs6.
2. Activez "Service de débogage" dans le tiroir de l'écran d'accueil d'AutoJs6. Par défaut, il s'active aussi lorsque AutoJs6 se connecte à un ordinateur par une connexion de développement.
3. Dans VS Code, connectez-vous au téléphone avec l'extension VSCode d'AutoJs6, puis appuyez sur F5 dans un script pour lancer le débogage.
4. Dans les autres éditeurs, ouvrez ce plugin et connectez-vous à l'adresse et au port indiqués dans la section "Connecter un ordinateur" de sa page d'accueil.

### Fonctionnalités principales

- **Points d'arrêt**: points d'arrêt de ligne, conditionnels, points de journalisation, points d'arrêt sur exception, etc., ainsi que l'instruction `debugger`; lorsqu'un script est en pause, des points d'arrêt sur données posés sur des variables ou des propriétés d'objet l'arrêtent quand une valeur est écrite.
- **Pas à pas et variables**: pas à pas principal, détaillé et sortant; examen de la pile d'appels et des variables de chaque thread, modification des valeurs, évaluation d'expressions dans la console de débogage.
- **Modes de démarrage**: lancer un script depuis l'ordinateur, s'attacher à un script en cours, ou choisir "Exécuter en débogage" dans l'éditeur ou le gestionnaire de fichiers d'AutoJs6 pour que le script attende d'abord un débogueur.
- **TypeScript et Node.js**: dans les scripts TypeScript, les points d'arrêt et le pas à pas suivent la source `.ts`; les scripts Node.js démarrent en mode débogage et, dans VS Code, son débogueur JavaScript intégré prend le relais.
- **Connexions**: par câble USB (`adb forward`), par une connexion de développement d'AutoJs6 ou sur le même réseau local; pour le réseau local, réglez d'abord "Écoute sur" sur "Réseau local (toutes les interfaces)" dans "Paramètres".
- **Appairage des ordinateurs**: la première fois qu'un ordinateur du réseau local se connecte, le téléphone demande s'il faut l'autoriser; les ordinateurs autorisés avec "Autoriser et mémoriser" se gèrent dans "Ordinateurs appairés" et peuvent être révoqués à tout moment.
- **Page d'accueil du plugin**: affiche l'état du service de débogage, l'adresse de connexion et le code QR, ainsi que les sessions de débogage en cours; lorsqu'un script est en pause, sa notification propose un bouton "Continuer".
- **Coopération avec les scripts**: un script peut utiliser le module `debugging` pour savoir s'il est en cours de débogage ou attendre qu'un débogueur s'attache; voir [debugging](https://supermonster003.github.io/AutoJs6-Documentation/#/debugging) dans la documentation d'AutoJs6.

### Prérequis

- Android 7.0 ou ultérieur et AutoJs6 6.8.1 ou ultérieur.
- Le débogage dans VS Code nécessite l'extension VSCode d'AutoJs6 1.3.0 ou ultérieure.
- Le débogage des scripts TypeScript nécessite le plugin TypeScript Engine (0.7.0 ou ultérieur recommandé: avec 0.6.x, la première compilation après le démarrage du plugin peut échouer avec `Compiler process supervisor registration is not ready`, et il suffit de relancer le script); celui des scripts Node.js nécessite le plugin Node.js Runtime 2.2.0 ou ultérieur.
- L'autorisation des notifications sert à afficher les demandes de connexion des ordinateurs et les notifications de pause des scripts.
- Suivez la section "Le garder actif" de la page d'accueil du plugin pour régler la batterie et le démarrage automatique, afin que le système n'arrête pas le service de débogage en arrière-plan.

### Questions fréquentes

**Utilisation d'éditeurs autres que VS Code**

Les IDE JetBrains (via le plugin LSP4IJ), Neovim (nvim-dap) et d'autres éditeurs se connectent en TCP à l'adresse et au port affichés sur la page d'accueil du plugin. L'extension VS Code ajoute le débogage en une étape et la redirection de port automatique.

**Raisons pour lesquelles le débogueur ne peut pas s'attacher à un script**

Seuls les scripts démarrés après l'activation de "Service de débogage" peuvent être attachés; relancez les scripts qui tournaient déjà. Les scripts Node.js ne peuvent être démarrés qu'en mode débogage, et les applications empaquetées par AutoJs6 ne peuvent pas être déboguées.

**Cas où aucune demande de connexion n'apparaît sur le téléphone**

La demande s'affiche sous forme de notification et nécessite l'autorisation des notifications. Si le système n'affiche pas la notification (par exemple, MIUI et HyperOS n'affichent pas par défaut les notifications flottantes des nouvelles applications), ouvrez la page d'accueil du plugin pour répondre. Sans réponse sous 90 secondes, la demande est refusée.

**Raisons pour lesquelles les scripts ralentissent quand le service de débogage est actif**

Tant que le service de débogage est actif, les scripts JavaScript nouvellement démarrés sont débogables et les calculs purs ralentissent; les scripts qui appellent les API d'automatisation sont peu affectés. Désactivez "Service de débogage" quand vous ne déboguez pas, et les scripts démarrés ensuite n'ont aucun surcoût.

Les configurations de débogage, les modes de connexion et les points d'arrêt sur données sont détaillés dans la documentation d'AutoJs6: [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger) et [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts).
