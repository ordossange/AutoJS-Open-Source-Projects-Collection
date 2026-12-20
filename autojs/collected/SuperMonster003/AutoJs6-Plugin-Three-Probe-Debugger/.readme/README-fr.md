<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-probe-debugger-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Débogage de scripts depuis VS Code, les IDE JetBrains et d'autres clients DAP, avec points d'arrêt, exécution pas à pas, piles d'appels et variables</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Langues (Languages)

******

Le README.md actuel prend en charge les langues suivantes:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-en.md)
- Français [fr] # actuel
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ar.md)

******

### Introduction

******

3-Probe Debugger est le plugin de débogage à distance d'AutoJs6. Il exécute un serveur Debug Adapter Protocol (DAP) sur l'appareil, afin que VS Code, les IDE JetBrains, Neovim et les autres éditeurs compatibles DAP puissent déboguer directement les scripts AutoJs6 de l'appareil: poser des points d'arrêt, exécuter pas à pas, inspecter les piles d'appels et les variables, et évaluer des expressions dans la console de débogage. Les scripts Rhino JavaScript, TypeScript (points d'arrêt dans la source d'origine grâce aux Source Maps) et Node.js sont pris en charge.

Le serveur DAP s'exécute dans le processus propre du plugin et contrôle l'exécution des scripts via le noyau de débogage de l'hôte AutoJs6; n'importe quel client DAP peut donc s'y connecter, sans dépendre d'un éditeur particulier. À partir de l'extension VSCode d'AutoJs6 1.3.0, il suffit d'appuyer sur F5 sur l'ordinateur pour lancer le débogage; les autres clients atteignent le port DAP 8347 de l'appareil par la redirection de port ADB. Pour les scripts Node.js, le débogueur Node intégré à l'éditeur s'attache via le relais Inspector du plugin (port 8348).

> Nécessite AutoJs6 6.8.1 (6641) ou ultérieur. Déboguer des scripts Node.js nécessite aussi le plugin Node.js Runtime 2.2.0 ou ultérieur; déboguer dans VS Code nécessite l'extension AutoJs6 VSCode 1.3.0 ou ultérieure. Le guide complet est dans la documentation du projet: [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts) et [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger).

******

### Points Forts

******

- Points d'arrêt: points d'arrêt de ligne, instructions `debugger`, points d'arrêt conditionnels, points d'arrêt sur nombre d'atteintes, points de journalisation et points d'arrêt d'exception (toutes / non interceptées); les points d'arrêt posés avant le chargement d'un script sont déplacés vers une ligne valide une fois le script chargé.
- Points d'arrêt de données (depuis 1.1.0): pendant que le script est en pause, choisissez une propriété d'objet, un élément de tableau ou une variable (locale, de fermeture, globale) dans la vue des variables; quand elle est écrite, le script se met en pause à l'instruction qui suit l'écriture, avec la nouvelle valeur et la ligne de l'écriture. Les conditions lisent la valeur écrite sous `$newValue`, les nombres d'atteintes comptent les écritures, jusqu'à 32 par script. Écritures seulement, uniquement pour les scripts exécutés par Rhino, et non conservés après la fin du débogage.
- Contrôle de l'exécution: continuer, suspendre, pas à pas principal / détaillé / sortant et redémarrer la session; quand un thread s'arrête, les autres threads du même script se suspendent aussi par défaut, ou seul le thread concerné s'arrête.
- Piles d'appels et variables: piles d'appels de tous les threads (y compris ceux de `threads.start`, les minuteurs et les rappels d'interface), arbres de variables pour les portées locale / fermeture / globale, objets Java dépliables et valeurs de variables modifiables.
- Évaluation: expressions espionnes, évaluation au survol et console de débogage avec complétion; la sortie console du script est renvoyée dans l'éditeur.
- Trois façons de commencer: lancer un script depuis l'ordinateur et le déboguer, s'attacher à un script en cours d'exécution, ou faire attendre un débogueur à un script avant son exécution (l'entrée "Exécuter en débogage" de l'application et le module de script `debugging`).
- TypeScript et Node.js: les scripts TypeScript (avec le plugin TypeScript Engine) ont leurs points d'arrêt et le pas à pas sur la source d'origine grâce aux source maps; les scripts Node.js (avec le plugin Node.js Runtime 2.2.0 ou ultérieur) peuvent démarrer en mode débogage et attendre sur leur première ligne que le débogueur Node de l'éditeur s'attache.
- Scripts enfants: les scripts lancés avec `engines.execScript` rejoignent la même session par défaut; les clients qui prennent en charge les sessions enfants (comme VS Code) peuvent aussi ouvrir une session distincte par script enfant.
- Clients: débogage en une étape dans l'extension VSCode d'AutoJs6, qui recherche le port et configure elle-même la redirection ADB; les IDE JetBrains peuvent s'attacher avec la configuration DAP générique de LSP4IJ, et Neovim (nvim-dap) et les autres clients génériques s'attachent par adresse et port.
- Sur le téléphone: la page d'accueil du plugin indique si le service de débogage tourne, comment se connecter (adresses, code QR de l'adresse sur le réseau local, commande adb forward), les sessions ouvertes avec leurs threads en pause et les demandes d'appairage en attente; quand le système restreint l'activité en arrière-plan du plugin, elle le signale et explique comment le garder actif. Un script en pause affiche une notification avec un bouton "Continuer"; les paramètres couvrent les ports, la portée d'écoute, le mode jeton, les ordinateurs appairés et l'apparence.
- Connexions et appairage: déboguer par redirection ADB, par connexion directe sur le réseau local ou par la connexion de développement d'AutoJs6. À la première connexion d'un ordinateur du réseau local, le téléphone demande par une notification (en plein écran quand l'écran est éteint): "Autoriser et mémoriser / Cette fois seulement / Refuser"; un ordinateur mémorisé est reconnu par sa clé d'appairage, même depuis une autre adresse. Les téléphones de test sans surveillance peuvent utiliser le mode jeton.

******

### Utilisation

******

1. Téléchargez l'APK depuis [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases) et installez-le. Un seul paquet sert toutes les ABI.
2. Mettez AutoJs6 à jour vers la version interne 6641 (6.8.1) ou ultérieure, activez le plugin dans le centre des plugins (il est désactivé par défaut), puis activez le service de débogage dans le tiroir d'AutoJs6.
3. Sur l'ordinateur, connectez-vous à l'appareil avec l'extension VSCode d'AutoJs6 et appuyez sur F5 pour déboguer le script courant; avec un autre client DAP, exécutez d'abord `adb forward tcp:8347 tcp:8347`, puis attachez le client à `127.0.0.1:8347`.

> Le plugin prend en charge les appareils sous Android 7.0 (API 24) ou ultérieur. Sa seule bibliothèque native provient de Jetpack Compose et est alignée sur des pages mémoire de 16 KB, si bien qu'un seul paquet sert toutes les ABI. Les applications empaquetées par AutoJs6 ne peuvent pas être déboguées.

******

### Connexion D'un Client De Débogage

******

Dans VS Code (avec l'extension AutoJs6 VSCode 1.3.0 ou ultérieure), le type de débogueur est `autojs6`; sans launch.json, F5 débogue directement le fichier courant:

```jsonc
// .vscode/launch.json (AutoJs6 VSCode extension 1.3.0 or later)
{
    "version": "0.2.0",
    "configurations": [
        { "type": "autojs6", "request": "launch", "name": "Debug current script", "program": "${file}", "stopOnEntry": false },
        { "type": "autojs6", "request": "attach", "name": "Attach to a running script", "waitForTarget": true }
    ]
}
```

Les clients DAP génériques redirigent d'abord le port avec ADB, puis s'attachent à l'adresse locale, par exemple Neovim (nvim-dap):

```lua
-- adb forward tcp:8347 tcp:8347
local dap = require("dap")
dap.adapters.autojs6 = { type = "server", host = "127.0.0.1", port = 8347 }
dap.configurations.javascript = {
    { type = "autojs6", request = "attach", name = "AutoJs6: attach", waitForTarget = true },
}
```

- `launch` exécute un script sur l'appareil en mode débogage, avec les attributs courants `program`, `stopOnEntry` et `localRoot` / `remoteRoot`; `attach` s'attache à un script en cours d'exécution, choisit la cible avec `targetId` / `targetName`, et `waitForTarget` attend le prochain script qui démarre.
- `justMyCode` (par défaut `true`) évite d'entrer dans les modules intégrés d'AutoJs6 pendant le pas à pas; `stopAllThreads` (par défaut `true`) détermine si tous les threads se suspendent quand un point d'arrêt est atteint; `uiThreadPauseTimeoutMs` (par défaut `60000`, `0` pour ne jamais reprendre automatiquement) limite la durée de suspension du thread d'interface.
- Les clients DAP génériques indiquent l'adresse avec `host` et `port`, ce qui contourne la configuration automatique de l'extension VSCode; le port DAP 8347 n'écoute par défaut que sur l'adresse de bouclage de l'appareil, il faut donc d'abord le rediriger avec ADB.
- Les scripts Node.js sont débogués par le débogueur Node de l'éditeur (js-debug dans VS Code, WebStorm) via le port de relais Inspector 8348; les clients DAP génériques doivent le configurer eux-mêmes.

******

### FAQ

******

#### Faut-il utiliser VS Code?

Non. Le plugin implémente le Debug Adapter Protocol standard, donc VS Code, les IDE JetBrains (via LSP4IJ), Neovim (nvim-dap) et les autres clients DAP peuvent tous s'y connecter; l'extension VSCode ajoute le débogage en une étape et la redirection de port automatique.

#### Peut-on déboguer les applications empaquetées par AutoJs6?

Non. Les applications empaquetées n'embarquent pas l'entrée externe du noyau de débogage, donc rien ne peut s'y attacher.

#### Le service de débogage ralentit-il les scripts?

Tant que le service de débogage est activé, les scripts Rhino nouvellement lancés portent des hooks de débogage: le calcul JavaScript pur est environ 25% - 57% plus lent, alors que les scripts qui appellent les API d'automatisation sont à peine touchés (mesures dans la documentation du projet: [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)). Une fois le service de débogage désactivé, les scripts nouvellement lancés n'ont aucun coût supplémentaire.

#### Une suspension sur le thread d'interface rend-elle l'application inactive?

La suspension dans les rappels d'interface est autorisée; l'ordinateur et une notification du téléphone indiquent tous deux que le thread principal est suspendu, et l'exécution reprend automatiquement après 60 secondes par défaut, ce que l'attribut de lancement `uiThreadPauseTimeoutMs` permet de modifier ou de désactiver.

#### Quelles variables ne peuvent pas recevoir de point d'arrêt de données, et quand cesse-t-il de fonctionner?

Les propriétés getter / setter (posez plutôt un point d'arrêt dans le setter), les propriétés intégrées implémentées en Java (comme `length` d'un tableau), les constantes et propriétés en lecture seule, ainsi que les objets Java, les tableaux typés, les entrées de Map / Set et les proxys ne peuvent pas être surveillés; VS Code ne propose pas "Break on Value Change" pour eux. Un point d'arrêt de données cesse de fonctionner quand la fonction de sa variable locale se termine (sauf si cette fonction définit des fonctions imbriquées), que sa propriété est supprimée ou transformée en getter / setter, que son tableau raccourcit ou que son objet est collecté; VS Code ne le grise pas, l'explication s'affiche au survol de sa ligne dans la vue des points d'arrêt. Détails dans la documentation du projet: [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点).

#### Aucune demande d'appairage n'apparaît sur le téléphone?

La demande apparaît en notification et, écran éteint, allume l'écran et s'affiche en plein écran. Sans l'autorisation de notification (à partir d'Android 13 le plugin doit être autorisé à envoyer des notifications), ou si le système ne fait pas apparaître la notification (MIUI / HyperOS désactivent les notifications flottantes des nouvelles applis), ouvrez la page d'accueil du plugin pour répondre. Sans réponse en 90 s, c'est un refus, et une adresse qui échoue 3 fois de suite est refusée un moment.

#### Le service de débogage ne revient pas après que le système a arrêté AutoJs6?

Si le téléphone n'est pas verrouillé, AutoJs6 rétablit le service de débogage quelques secondes après son redémarrage. Si AutoJs6 démarre derrière l'écran de verrouillage ou en arrière-plan (par une tâche planifiée par exemple), le service revient à la prochaine ouverture de l'écran principal d'AutoJs6. Pour que le système l'arrête moins souvent, réglez la batterie et le lancement automatique comme l'explique la section "Le garder actif" de la page d'accueil du plugin.

#### Le débogueur Node.js n'atteint pas le relais?

Le débogueur Node.js parle HTTP au port relais 8348. Quand l'ordinateur passe par un proxy HTTP (par exemple la variable d'environnement `HTTP_PROXY`), le proxy peut intercepter la requête vers le réseau local et répondre 503; ajoutez alors l'adresse du téléphone à la liste qui contourne le proxy (par exemple `NO_PROXY`). L'extension AutoJs6 VSCode 1.3.0 rejoint le relais par un tube local et n'est pas concernée.

******

### Permissions Et Sécurité

******

Le plugin réduit autant que possible ses autorisations:

- Points d'entrée protégés: le service de débogage et l'entrée d'activation sont protégés par la permission de plugin d'AutoJs6 (`org.autojs.permission.PLUGIN`), si bien que les autres applications ne peuvent pas les appeler directement; le plugin est désactivé par défaut dans le centre des plugins.
- Portée d'écoute: par défaut le port DAP n'écoute que l'adresse de bouclage de l'appareil et s'atteint par redirection ADB; une fois l'écoute sur le réseau local activée dans le plugin, un nouvel ordinateur doit être confirmé sur le téléphone la première fois, un ordinateur autorisé par "Autoriser et mémoriser" est reconnu par sa clé d'appairage (le téléphone ne garde qu'une empreinte de la clé), et les ordinateurs appairés peuvent être révoqués à tout moment; le relais Node.js n'accepte que le téléphone lui-même et les ordinateurs autorisés.
- Mode jeton: le mode "jeton seul", désactivé par défaut, est destiné aux appareils de test sans surveillance; le jeton est une valeur aléatoire de 256 bits comparée en temps constant, et les échecs répétés sont limités en débit.
- Journaux: les expressions évaluées, les valeurs des variables, le code source des scripts, les jetons et les clés d'appairage ne vont jamais dans le journal ordinaire.

******

### Architecture

******

Le débogage est partagé entre l'hôte AutoJs6 et ce plugin:

- Noyau de débogage de l'hôte: le noyau de débogage intégré à AutoJs6 à partir de la 6.8.1 gère les points d'arrêt, les suspensions de threads, les piles d'appels et les variables, et transmet un proxy de débogage au plugin via le contrat Binder `debug-adapter-api`, protégé par une permission de signature; le débogueur de l'éditeur de l'hôte et le débogage à distance partagent ce noyau.
- Plugin: écoute le port DAP dans un service de premier plan du processus distinct `:debug_adapter`, convertit les requêtes DAP en appels au proxy de débogage, et gère l'appairage, la vérification des jetons et le relais Node.js Inspector.
- Canaux de connexion: outre le port DAP standard, les messages DAP peuvent aussi transiter à l'intérieur de la connexion de développement d'AutoJs6 (ports 6347 / 7347), ce qui permet à l'extension VSCode de déboguer sans redirection de port.
- Bibliothèques natives et dépendances: le plugin ne contient que `libandroidx.graphics.path.so`, fourni par Jetpack Compose; le choix de la bibliothèque de codec DAP est consigné dans l'annexe F de la feuille de route.

******

### Interface Du Plugin

******

Les informations suivantes s'adressent aux développeurs de l'hôte AutoJs6 et de plugins; l'hôte utilise ces identifiants pour découvrir le plugin et négocier les capacités:

```text
application id: io.github.supermonster003.autojs6.plugin.three.probe.debugger
plugin id: three-probe-debugger
engine: debug-adapter
variant: default
info service: org.autojs.plugin.INFO (category three-probe-debugger)
capability service: org.autojs.plugin.DEBUG_ADAPTER (category debug-adapter), process :debug_adapter
capability contract: debug-adapter-api, contract version 1 (host docs/dev/debug-adapter-protocol-v1.md)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6641
default ports: DAP 8347, Node.js Inspector relay 8348 (loopback only by default)
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### Feuille De Route

******

Les plans, décisions de conception et l'avancement sont consignés sous forme de liste à cocher dans ROADMAP.md. Les éléments non cochés n'ont pas été implémentés.

- [Voir ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/ROADMAP.md)

******

### Historique Des Versions

******

#### v1.1.0

_2026/12/05_

- `Fonctionnalité` Points d'arrêt de données (pause quand une valeur change), pour mettre le script en pause après l'écriture d'une propriété d'objet, d'un élément de tableau ou d'une variable, avec conditions et nombres de passages, pas pour les scripts Node.js (entrée: menu contextuel de la vue des variables de l'éditeur, comme "Break on Value Change" dans VS Code) (voir Documentation du projet > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
- `Correctif` Problème où, l'apparence suivant AutoJs6 avec une langue ou un mode nuit du système différents de ceux d'AutoJs6, les écrans s'affichaient parfois un instant dans la langue et le mode nuit du système (par exemple un flash noir) à l'ouverture d'un écran du plugin ou au retour sur celui-ci, ou après un changement d'apparence dans les paramètres; après la confirmation d'un changement d'apparence dans les paramètres, la boîte de dialogue de choix se ferme désormais avant l'actualisation de l'écran au lieu de rester environ deux secondes par-dessus l'écran actualisé
- `Correctif` Problème où, dans les éditeurs basés sur LSP4J qui ouvrent une session par script enfant (comme un IDE JetBrains avec le plugin LSP4IJ), la session d'un script enfant pouvait ne pas démarrer avec des erreurs comme "uiThreadPauseTimeoutMs must be an integer" (ces éditeurs renvoient les arguments entiers sous forme de décimaux comme 60000.0, désormais acceptés comme entiers)
- `Correctif` Problème où, après un pas ou une reprise dans l'éditeur, le script s'était de nouveau arrêté mais l'éditeur (comme un IDE JetBrains) l'affichait parfois encore en cours d'exécution, si bien qu'on ne pouvait ni afficher les variables ni continuer pas à pas
- `Correctif` Problème où, lorsqu'un débogueur commençait à déboguer un script Node.js par le port relais sur la connexion même où il avait lu la liste des scripts (comme un débogueur écrit avec une bibliothèque réseau qui réutilise les connexions, telle que Java HttpClient ou OkHttp), l'éditeur n'indiquait pas que le débogueur s'était attaché et, une fois le script terminé, la session durait encore jusqu'à ce que le débogueur se déconnecte de lui-même
- `Correctif` Lorsque l'apparence du plugin diffère de celle du système (par exemple un système clair et le plugin qui suit un AutoJs6 sombre), l'écran de démarrage d'un démarrage à froid s'affichait d'abord dans le mode du système, puis basculait vers l'apparence du plugin. Le plugin indique désormais son apparence au système, si bien que sur Android 12 et versions ultérieures, à partir du deuxième lancement après l'installation, l'écran de démarrage l'utilise d'emblée (sur Android 11 et versions antérieures, l'écran de démarrage suit toujours le système). Lorsque le mode nuit d'AutoJs6 est réglé pour suivre le système, l'écran de démarrage change aussi avec le système quand celui-ci passe du clair au sombre ou inversement, au lieu de garder le mode d'avant le changement
- `Amélioration` La page Historique des versions se développe et se réduit désormais par version: une version réduite affiche sa date et le nombre d'entrées par catégorie, une version développée ne nomme chaque catégorie qu'une fois; toutes les versions peuvent être développées ou réduites d'un coup, et la plus récente s'ouvre développée; la page a pour sous-titre le nom du plugin
- `Amélioration` Les liens de la page Historique des versions s'affichent désormais comme du texte de lien qui s'ouvre dans le navigateur au toucher, au lieu de leur balisage brut
- `Amélioration` L'éditeur peut fixer la durée pendant laquelle un script Node.js attend le débogueur (argument de lancement waitForFrontendTimeoutMs, 10 minutes au maximum, toujours 30 secondes s'il n'est pas indiqué); par exemple, un IDE JetBrains sans débogueur JavaScript laisse désormais deux minutes pour s'attacher dans Chrome (nécessite AutoJs6 6.8.1 ou ultérieur prenant en charge cet argument, sinon toujours 30 secondes)

#### v1.0.0

_2026/12/05_

- `Note` Nécessite AutoJs6 6.8.1 (6641) ou ultérieur
- `Note` Le plugin est désactivé par défaut dans le centre des plugins: après l'avoir activé, ouvrez "Service de débogage" dans le tiroir de l'accueil d'AutoJs6 pour que les éditeurs d'un ordinateur puissent se connecter; déboguer dans VS Code nécessite l'extension AutoJs6 VSCode 1.3.0 ou ultérieure
- `Fonctionnalité` Service d'adaptateur de débogage (DAP), pour déboguer les scripts AutoJs6 de l'appareil depuis VS Code, les IDE JetBrains, Neovim et d'autres éditeurs (voir Documentation du projet > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
- `Fonctionnalité` Points d'arrêt (conditionnels, par nombre de passages, points de journalisation et points d'arrêt sur exception), pas à pas, pause, pile d'appels, affichage et modification des variables, espions, évaluation au survol et console de débogage avec complétion
- `Fonctionnalité` Trois façons de commencer: lancer un script depuis l'ordinateur et le déboguer, s'attacher à un script en cours, ou s'attacher à un script qui attend un débogueur via "Exécuter en débogage" ou debugging.waitForAttach
- `Fonctionnalité` Les scripts TypeScript ont leurs points d'arrêt et le pas à pas sur la source .ts grâce aux source maps (nécessite le plugin TypeScript Engine; utiliser le module debugging dans un script nécessite sa version 0.7.1 ou ultérieure)
- `Fonctionnalité` Débogage des scripts Node.js: par un port relais (8348 par défaut), le plugin relie le débogueur Node.js de l'éditeur à un script lancé en mode débogage, et le script attend le débogueur sur sa première ligne (nécessite le plugin Node.js Runtime 2.2.0 ou ultérieur)
- `Fonctionnalité` Débogage des scripts enfants: les scripts enfants lancés par engines.execScript et méthodes similaires rejoignent la même session par défaut; les éditeurs qui gèrent les sessions enfants (comme VS Code) peuvent aussi ouvrir une session par script enfant
- `Fonctionnalité` Les fichiers de l'ordinateur correspondent aux scripts du téléphone par localRoot/remoteRoot de la configuration de débogage, si bien que les points d'arrêt, la pile d'appels et les emplacements de sortie désignent les fichiers de l'ordinateur; les modules intégrés sans fichier local s'affichent en lecture seule dans l'éditeur
- `Fonctionnalité` Trois façons de se connecter: le port de bouclage du téléphone via adb forward (8347 par défaut), une connexion directe sur le réseau local, ou la connexion de développement d'AutoJs6 (une fois l'extension VS Code connectée au téléphone, ni redirection de port ni confirmation supplémentaire)
- `Fonctionnalité` Appairage des connexions sur le réseau local: à la première connexion d'un ordinateur, le téléphone demande "Autoriser et mémoriser", "Cette fois seulement" ou "Refuser" (sans réponse en 90 s, c'est un refus); après "Autoriser et mémoriser", l'ordinateur se connecte avec une clé d'appairage et n'est plus interrogé, même depuis une autre adresse
- `Fonctionnalité` La demande d'appairage apparaît en notification et, écran éteint, allume l'écran et s'affiche en plein écran (un téléphone verrouillé doit être déverrouillé avant d'autoriser); si aucune notification n'apparaît, on peut aussi répondre sur la page d'accueil du plugin
- `Fonctionnalité` Passer la portée d'écoute au réseau local vérifie que les notifications sont activées et, sinon, propose de les autoriser ou d'ouvrir les paramètres de notification
- `Fonctionnalité` Mode jeton pour les téléphones de test sans surveillance: le téléphone ne demande plus rien et seules les configurations de débogage portant le bon jeton peuvent déboguer; une adresse qui échoue 3 fois de suite est refusée un moment (de 30 s jusqu'à 15 min)
- `Fonctionnalité` Par défaut l'écoute reste sur l'adresse de bouclage du téléphone (127.0.0.1); le relais Node.js n'accepte que le téléphone lui-même et les ordinateurs autorisés; les journaux du plugin ne contiennent jamais de jeton, de clé d'appairage ni d'expression évaluée
- `Fonctionnalité` La page d'accueil du plugin indique si le service de débogage tourne (et quoi faire sinon), comment se connecter (adresse de bouclage, adresse sur le réseau local et son code QR, commande adb forward, notes pour chaque éditeur) ainsi que les sessions ouvertes et leurs threads en pause
- `Fonctionnalité` Page "Ordinateurs appairés" (révocables) et page de paramètres (ports, portée d'écoute, mode jeton, apparence), avec l'historique des versions et la vérification des mises à jour; le bouton "Paramètres" du service de débogage dans le tiroir d'AutoJs6 ouvre directement ces paramètres
- `Fonctionnalité` Quand un script est en pause, une notification "Script en pause à fichier:ligne" s'affiche avec un bouton "Continuer"; quand le thread UI est en pause, elle décompte jusqu'à la reprise automatique
- `Fonctionnalité` Quand le système restreint l'activité en arrière-plan du plugin (comme HyperOS le fait par défaut pour les applis nouvellement installées), la page d'accueil affiche un avertissement avec un raccourci "Infos sur l'appli", et sa section "Le garder actif" explique les réglages de batterie et de lancement automatique de HyperOS, ColorOS et d'autres systèmes
- `Fonctionnalité` Styles d'icône du lanceur: icône adaptative (automatique/claire/sombre) et icône à fond transparent (entrée: Paramètres > Icône du lanceur)
- `Fonctionnalité` Interface, instructions du centre des plugins et journal des modifications en 10 langues
- `Fonctionnalité` Un seul APK pour toutes les ABI, compatible avec les appareils à pages mémoire de 16 Ko
- `Dépendance` Ajout de Jetpack Compose BOM 2026.09.00 (écrans du plugin)
- `Dépendance` Ajout d'Activity Compose 1.13.0
- `Dépendance` Ajout d'AndroidX Core KTX 1.18.0
- `Dépendance` Ajout de Kotlin Serialization JSON 1.11.0 (codec des messages DAP)
- `Dépendance` Ajout de Navigation Compose 2.10.2 (navigation entre les écrans du plugin)
- `Dépendance` Ajout de MaterialKolor Material Color Utilities 4.1.1 (couleur du thème)
- `Dépendance` Ajout de ZXing Core 3.5.4 (code QR de l'adresse du réseau local)

##### Pour plus d'historique des versions

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/assets/doc/CHANGELOG-fr.md)

******

### Compilation

******

Cette section s'adresse aux développeurs souhaitant compiler le plugin depuis les sources.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### Licence

******

Le code du projet est distribué sous [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE). Les composants et données tiers sont répertoriés dans les mentions tierces.

- [Mentions tierces (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/THIRD_PARTY_NOTICES.md)

******

### Liens

******

- Projet AutoJs6: https://github.com/SuperMonster003/AutoJs6
- Extension VSCode d'AutoJs6: https://github.com/SuperMonster003/AutoJs6-VSCode-Extension
