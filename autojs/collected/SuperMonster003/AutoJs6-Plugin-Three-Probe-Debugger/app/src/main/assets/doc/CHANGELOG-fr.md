******

### Historique Des Versions

******

# v1.1.0

###### 2026/12/05

* `Fonctionnalité` Points d'arrêt de données (pause quand une valeur change), pour mettre le script en pause après l'écriture d'une propriété d'objet, d'un élément de tableau ou d'une variable, avec conditions et nombres de passages, pas pour les scripts Node.js (entrée: menu contextuel de la vue des variables de l'éditeur, comme "Break on Value Change" dans VS Code) (voir Documentation du projet > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
* `Correctif` Problème où, l'apparence suivant AutoJs6 avec une langue ou un mode nuit du système différents de ceux d'AutoJs6, les écrans s'affichaient parfois un instant dans la langue et le mode nuit du système (par exemple un flash noir) à l'ouverture d'un écran du plugin ou au retour sur celui-ci, ou après un changement d'apparence dans les paramètres; après la confirmation d'un changement d'apparence dans les paramètres, la boîte de dialogue de choix se ferme désormais avant l'actualisation de l'écran au lieu de rester environ deux secondes par-dessus l'écran actualisé
* `Correctif` Problème où, dans les éditeurs basés sur LSP4J qui ouvrent une session par script enfant (comme un IDE JetBrains avec le plugin LSP4IJ), la session d'un script enfant pouvait ne pas démarrer avec des erreurs comme "uiThreadPauseTimeoutMs must be an integer" (ces éditeurs renvoient les arguments entiers sous forme de décimaux comme 60000.0, désormais acceptés comme entiers)
* `Correctif` Problème où, après un pas ou une reprise dans l'éditeur, le script s'était de nouveau arrêté mais l'éditeur (comme un IDE JetBrains) l'affichait parfois encore en cours d'exécution, si bien qu'on ne pouvait ni afficher les variables ni continuer pas à pas
* `Correctif` Problème où, lorsqu'un débogueur commençait à déboguer un script Node.js par le port relais sur la connexion même où il avait lu la liste des scripts (comme un débogueur écrit avec une bibliothèque réseau qui réutilise les connexions, telle que Java HttpClient ou OkHttp), l'éditeur n'indiquait pas que le débogueur s'était attaché et, une fois le script terminé, la session durait encore jusqu'à ce que le débogueur se déconnecte de lui-même
* `Correctif` Lorsque l'apparence du plugin diffère de celle du système (par exemple un système clair et le plugin qui suit un AutoJs6 sombre), l'écran de démarrage d'un démarrage à froid s'affichait d'abord dans le mode du système, puis basculait vers l'apparence du plugin. Le plugin indique désormais son apparence au système, si bien que sur Android 12 et versions ultérieures, à partir du deuxième lancement après l'installation, l'écran de démarrage l'utilise d'emblée (sur Android 11 et versions antérieures, l'écran de démarrage suit toujours le système). Lorsque le mode nuit d'AutoJs6 est réglé pour suivre le système, l'écran de démarrage change aussi avec le système quand celui-ci passe du clair au sombre ou inversement, au lieu de garder le mode d'avant le changement
* `Amélioration` La page Historique des versions se développe et se réduit désormais par version: une version réduite affiche sa date et le nombre d'entrées par catégorie, une version développée ne nomme chaque catégorie qu'une fois; toutes les versions peuvent être développées ou réduites d'un coup, et la plus récente s'ouvre développée; la page a pour sous-titre le nom du plugin
* `Amélioration` Les liens de la page Historique des versions s'affichent désormais comme du texte de lien qui s'ouvre dans le navigateur au toucher, au lieu de leur balisage brut
* `Amélioration` L'éditeur peut fixer la durée pendant laquelle un script Node.js attend le débogueur (argument de lancement waitForFrontendTimeoutMs, 10 minutes au maximum, toujours 30 secondes s'il n'est pas indiqué); par exemple, un IDE JetBrains sans débogueur JavaScript laisse désormais deux minutes pour s'attacher dans Chrome (nécessite AutoJs6 6.8.1 ou ultérieur prenant en charge cet argument, sinon toujours 30 secondes)

# v1.0.0

###### 2026/12/05

* `Note` Nécessite AutoJs6 6.8.1 (6641) ou ultérieur
* `Note` Le plugin est désactivé par défaut dans le centre des plugins: après l'avoir activé, ouvrez "Service de débogage" dans le tiroir de l'accueil d'AutoJs6 pour que les éditeurs d'un ordinateur puissent se connecter; déboguer dans VS Code nécessite l'extension AutoJs6 VSCode 1.3.0 ou ultérieure
* `Fonctionnalité` Service d'adaptateur de débogage (DAP), pour déboguer les scripts AutoJs6 de l'appareil depuis VS Code, les IDE JetBrains, Neovim et d'autres éditeurs (voir Documentation du projet > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
* `Fonctionnalité` Points d'arrêt (conditionnels, par nombre de passages, points de journalisation et points d'arrêt sur exception), pas à pas, pause, pile d'appels, affichage et modification des variables, espions, évaluation au survol et console de débogage avec complétion
* `Fonctionnalité` Trois façons de commencer: lancer un script depuis l'ordinateur et le déboguer, s'attacher à un script en cours, ou s'attacher à un script qui attend un débogueur via "Exécuter en débogage" ou debugging.waitForAttach
* `Fonctionnalité` Les scripts TypeScript ont leurs points d'arrêt et le pas à pas sur la source .ts grâce aux source maps (nécessite le plugin TypeScript Engine; utiliser le module debugging dans un script nécessite sa version 0.7.1 ou ultérieure)
* `Fonctionnalité` Débogage des scripts Node.js: par un port relais (8348 par défaut), le plugin relie le débogueur Node.js de l'éditeur à un script lancé en mode débogage, et le script attend le débogueur sur sa première ligne (nécessite le plugin Node.js Runtime 2.2.0 ou ultérieur)
* `Fonctionnalité` Débogage des scripts enfants: les scripts enfants lancés par engines.execScript et méthodes similaires rejoignent la même session par défaut; les éditeurs qui gèrent les sessions enfants (comme VS Code) peuvent aussi ouvrir une session par script enfant
* `Fonctionnalité` Les fichiers de l'ordinateur correspondent aux scripts du téléphone par localRoot/remoteRoot de la configuration de débogage, si bien que les points d'arrêt, la pile d'appels et les emplacements de sortie désignent les fichiers de l'ordinateur; les modules intégrés sans fichier local s'affichent en lecture seule dans l'éditeur
* `Fonctionnalité` Trois façons de se connecter: le port de bouclage du téléphone via adb forward (8347 par défaut), une connexion directe sur le réseau local, ou la connexion de développement d'AutoJs6 (une fois l'extension VS Code connectée au téléphone, ni redirection de port ni confirmation supplémentaire)
* `Fonctionnalité` Appairage des connexions sur le réseau local: à la première connexion d'un ordinateur, le téléphone demande "Autoriser et mémoriser", "Cette fois seulement" ou "Refuser" (sans réponse en 90 s, c'est un refus); après "Autoriser et mémoriser", l'ordinateur se connecte avec une clé d'appairage et n'est plus interrogé, même depuis une autre adresse
* `Fonctionnalité` La demande d'appairage apparaît en notification et, écran éteint, allume l'écran et s'affiche en plein écran (un téléphone verrouillé doit être déverrouillé avant d'autoriser); si aucune notification n'apparaît, on peut aussi répondre sur la page d'accueil du plugin
* `Fonctionnalité` Passer la portée d'écoute au réseau local vérifie que les notifications sont activées et, sinon, propose de les autoriser ou d'ouvrir les paramètres de notification
* `Fonctionnalité` Mode jeton pour les téléphones de test sans surveillance: le téléphone ne demande plus rien et seules les configurations de débogage portant le bon jeton peuvent déboguer; une adresse qui échoue 3 fois de suite est refusée un moment (de 30 s jusqu'à 15 min)
* `Fonctionnalité` Par défaut l'écoute reste sur l'adresse de bouclage du téléphone (127.0.0.1); le relais Node.js n'accepte que le téléphone lui-même et les ordinateurs autorisés; les journaux du plugin ne contiennent jamais de jeton, de clé d'appairage ni d'expression évaluée
* `Fonctionnalité` La page d'accueil du plugin indique si le service de débogage tourne (et quoi faire sinon), comment se connecter (adresse de bouclage, adresse sur le réseau local et son code QR, commande adb forward, notes pour chaque éditeur) ainsi que les sessions ouvertes et leurs threads en pause
* `Fonctionnalité` Page "Ordinateurs appairés" (révocables) et page de paramètres (ports, portée d'écoute, mode jeton, apparence), avec l'historique des versions et la vérification des mises à jour; le bouton "Paramètres" du service de débogage dans le tiroir d'AutoJs6 ouvre directement ces paramètres
* `Fonctionnalité` Quand un script est en pause, une notification "Script en pause à fichier:ligne" s'affiche avec un bouton "Continuer"; quand le thread UI est en pause, elle décompte jusqu'à la reprise automatique
* `Fonctionnalité` Quand le système restreint l'activité en arrière-plan du plugin (comme HyperOS le fait par défaut pour les applis nouvellement installées), la page d'accueil affiche un avertissement avec un raccourci "Infos sur l'appli", et sa section "Le garder actif" explique les réglages de batterie et de lancement automatique de HyperOS, ColorOS et d'autres systèmes
* `Fonctionnalité` Styles d'icône du lanceur: icône adaptative (automatique/claire/sombre) et icône à fond transparent (entrée: Paramètres > Icône du lanceur)
* `Fonctionnalité` Interface, instructions du centre des plugins et journal des modifications en 10 langues
* `Fonctionnalité` Un seul APK pour toutes les ABI, compatible avec les appareils à pages mémoire de 16 Ko
* `Dépendance` Ajout de Jetpack Compose BOM 2026.09.00 (écrans du plugin)
* `Dépendance` Ajout d'Activity Compose 1.13.0
* `Dépendance` Ajout d'AndroidX Core KTX 1.18.0
* `Dépendance` Ajout de Kotlin Serialization JSON 1.11.0 (codec des messages DAP)
* `Dépendance` Ajout de Navigation Compose 2.10.2 (navigation entre les écrans du plugin)
* `Dépendance` Ajout de MaterialKolor Material Color Utilities 4.1.1 (couleur du thème)
* `Dépendance` Ajout de ZXing Core 3.5.4 (code QR de l'adresse du réseau local)
