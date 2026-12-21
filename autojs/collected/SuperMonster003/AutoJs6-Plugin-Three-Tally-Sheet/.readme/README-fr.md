<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-tally-sheet-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Lecture, écriture, conversion et modification de feuilles de calcul XLSX / XLS / CSV / ODS, avec graphiques, remplissage de modèles et rendu de feuilles en images, une visionneuse intégrée et des entrées dans le gestionnaire de fichiers</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Langues (Languages)

******

Le README.md actuel prend en charge les langues suivantes:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-en.md)
- Français [fr] # actuel
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ar.md)

******

### Introduction

******

3-Tally Sheet est le plugin de feuilles de calcul d'AutoJs6 et aussi un outil de feuilles de calcul utilisable sans AutoJs6. Il lit et écrit les fichiers XLSX / XLSM, XLS, CSV / TSV et ODS, avec les styles, les formules, les cellules fusionnées, la mise en forme conditionnelle, la validation des données, les images, les graphiques et les classeurs chiffrés, et il convertit, fusionne, scinde et dédoublonne entre ces formats, remplit des modèles avec des données pour générer des rapports, ou dessine les feuilles de calcul en images; la visionneuse et l'éditeur intégrés ouvrent directement les feuilles de calcul de l'appareil.

Les feuilles de calcul sont traitées dans le plugin avec Apache POI 5.5.1, et les fichiers ODS sont lus et écrits par SODS 1.10.1, ce qui garde l'hôte AutoJs6 léger. Les scripts AutoJs6 lisent et écrivent les feuilles de calcul via le module global `xlsx`; les données circulent par blocs de lignes et les gros fichiers peuvent être lus et écrits en flux. La visionneuse s'ouvre depuis le gestionnaire de fichiers d'AutoJs6, depuis "Ouvrir avec" dans d'autres applications ou depuis l'écran d'accueil du plugin.

> Le module `xlsx` des scripts AutoJs6 et les entrées du gestionnaire de fichiers nécessitent AutoJs6 6.8.1 (version interne 6642) ou ultérieur; les versions plus anciennes d'AutoJs6 affichent le plugin comme incompatible dans le centre des plugins. La visionneuse, l'éditeur et la boîte à outils ne dépendent pas d'AutoJs6 et fonctionnent seuls.

******

### Points Forts

******

- Lecture: XLSX / XLSM, XLS, CSV / TSV et ODS; renvoie des tableaux de lignes ou des lignes objets indexées par la première ligne, conserve le type des nombres, textes, booléens, dates et cellules vides, et peut aussi renvoyer les formules, les styles et le texte affiché selon le format numérique.
- Écriture et styles: polices, remplissages, bordures, alignement et retour à la ligne, formats de nombre et de date, largeurs de colonne et hauteurs de ligne, cellules fusionnées, volets figés, filtres automatiques, liens hypertexte, commentaires et images.
- Formules: les résultats des formules écrites sont calculés à l'enregistrement, et le classeur entier peut être recalculé; la lecture renvoie par défaut les résultats calculés des formules.
- Mise en forme conditionnelle et validation des données: valeur de cellule, expression, N premiers, doublons, échelles de couleurs, barres de données et jeux d'icônes (ces trois derniers ne sont pas pris en charge dans les fichiers XLS); listes déroulantes, règles de nombre, de date, de longueur de texte et de formule personnalisée.
- Grandes feuilles: au-delà de 1 million de cellules, la lecture en flux (rappels par lots) et l'écriture en flux (sans limite de lignes) prennent le relais.
- CSV: détecte automatiquement l'encodage (y compris GBK / GB18030 et UTF-16) et le séparateur, et utilise l'encodage de lecture par défaut de l'écran des paramètres (GB18030 au départ) quand l'encodage ne peut pas être déterminé, par exemple pour un fichier très court; écrit par défaut de l'UTF-8 avec BOM, pour qu'Excel ouvre le fichier sans caractères illisibles.
- Chiffrement: ouvre et écrit des classeurs XLSX (Agile AES-256) et XLS (RC4) protégés par mot de passe, et peut ajouter ou retirer le mot de passe d'un fichier existant.
- ODS (depuis la 1.1.0): lit et écrit les fichiers ODS utilisés par LibreOffice et d'autres suites bureautiques, y compris les fichiers chiffrés et leurs graphiques, et passe automatiquement à la lecture en flux pour les fichiers volumineux; les fonctionnalités d'ODS et de XLSX ne se correspondent pas entièrement, et le contenu perdu à l'écriture est signalé par des avertissements `ODS_LOSSY` (voir "Formats Pris En Charge" ci-dessous).
- Graphiques (depuis la 1.1.0): histogrammes, graphiques en barres, en courbes, en secteurs, en anneau, en aires, en nuage de points, en radar et en bulles, les histogrammes et les graphiques en barres pouvant être empilés ou empilés à 100%; les scripts peuvent ajouter, lire, modifier et supprimer les graphiques des fichiers XLSX / XLSM et ODS, et le rédacteur en flux peut aussi ajouter des graphiques.
- Remplissage de modèles (depuis la 1.1.0): dans un modèle XLSX / XLSM, XLS ou ODS, des espaces réservés entourés de `{{` et `}}` marquent les emplacements à remplir, et il suffit de passer les données pour générer un rapport; prend en charge la copie de lignes pour chaque élément d'un tableau (les formules du bloc s'étendent en conséquence), les boucles imbriquées, la copie horizontale de groupes de colonnes pour former des tableaux croisés, la conservation de contenu selon une condition, une feuille par élément et les espaces réservés d'image.
- Rendu de feuilles en images (depuis la 1.1.0): dessine en images PNG, JPG ou WebP les feuilles ou les plages d'un fichier, les tableaux de lignes d'un script ou un classeur ouvert mais pas encore enregistré, avec les styles, les cellules fusionnées, les images et les graphiques dessinés comme dans la visionneuse; une feuille trop grande est automatiquement découpée en pages et produit plusieurs images.
- Visionneuse et éditeur: affichage des styles, de la mise en forme conditionnelle, des liens hypertexte, des commentaires, des images et des graphiques, ligne d'en-tête et première colonne figées, défilement dans les deux sens, changement de feuille, tri et recherche, export de la plage utilisée ou de la sélection en image (depuis la 1.1.0); modification des valeurs, des formules, des lignes et colonnes, des feuilles, des styles, de la largeur des colonnes et de la hauteur des lignes, copier-coller de cellules avec leurs styles (les formules suivent la nouvelle position), insertion de graphiques sur une sélection et modification ou suppression de graphiques (depuis la 1.1.0), avec annulation et rétablissement; les fichiers s'ouvrent directement modifiables, "Mode lecture seule" dans le menu en haut à droite passe en consultation seule, et le menu latéral en haut à gauche permet d'enregistrer sous, d'ouvrir une autre feuille de calcul ou un fichier récent (depuis la 1.1.0).
- Boîte à outils et entrées du gestionnaire de fichiers: sept outils pour la conversion de format, la fusion de fichiers ou de feuilles, la scission de feuilles, le réencodage CSV, le dédoublonnage, le remplissage de modèles et le rendu en images (les deux derniers depuis la 1.1.0), les tâches longues s'exécutant en arrière-plan avec la progression affichée dans une notification, et les assistants pouvant fournir le code de script équivalent (depuis la 1.1.0); le gestionnaire de fichiers d'AutoJs6 ouvre directement les feuilles de calcul avec le plugin et propose les outils de conversion (y compris en ODS et en image depuis la 1.1.0), de fusion, de scission et de réencodage CSV. Sans l'accès à tous les fichiers, leurs résultats s'ouvrent en copie.
- Paramètres: dossier de sortie de la boîte à outils, encodages par défaut pour lire et écrire les CSV et BOM, icône du lanceur, langue et thème de l'interface, vérification des mises à jour.

#### Formats Pris En Charge

La prise en charge de chaque format est la suivante. Le remplissage de modèles accepte les modèles XLSX / XLSM, XLS et ODS, et le format de sortie suit l'extension du fichier de sortie; le rendu en images accepte tous les formats du tableau ci-dessous:

| Format | Lecture / écriture par script | Affichage et modification | Graphiques | Remarques |
| --- | --- | --- | --- | --- |
| XLSX / XLSM | Oui | Oui | Oui | Les macros des XLSM sont conservées telles quelles et jamais exécutées |
| XLS | Oui | Oui | Non | Pas d'échelles de couleurs, de barres de données ni de jeux d'icônes; chiffrement RC4 |
| CSV / TSV | Oui | Oui | Non | Valeurs seulement, sans styles ni formules; encodage et séparateur détectés automatiquement |
| ODS | Oui (depuis la 1.1.0) | Oui (depuis la 1.1.0) | Oui (depuis la 1.1.0) | Lecture et écriture parfois avec pertes, voir la remarque ci-dessous; le rédacteur en flux ne prend pas en charge ODS |

Les fichiers ODS sont convertis pour être traités dans le plugin, et leurs fonctionnalités ne correspondent pas une à une à celles de XLSX. Les valeurs, les formules, les styles courants (police, couleur, bordures, alignement et retour à la ligne), les cellules fusionnées, la largeur des colonnes et la hauteur des lignes, les volets figés, les commentaires, les images et les graphiques peuvent être conservés; les formats de nombre personnalisés, les liens hypertexte, la validation des données, les filtres automatiques, les plages nommées, la protection des feuilles, la mise en forme d'une partie du texte d'une cellule, une partie de la mise en forme conditionnelle et des détails des graphiques peuvent être perdus à la lecture ou à l'écriture d'un ODS. Quand un script écrit ou enregistre un ODS, le contenu perdu est listé par catégorie dans `warnings` du résultat sous `ODS_LOSSY`; avant que l'éditeur écrase un fichier ODS pour la première fois, il liste le contenu qui sera perdu, et le bouton par défaut est "Enregistrer sous". Les ODS chiffrés peuvent être lus (les trois méthodes de chiffrement des différentes versions de LibreOffice) et écrits (LibreOffice les ouvre; Excel ne peut ouvrir aucun ODS protégé par mot de passe); les ODS qui dépassent la limite de chargement complet (la moitié de la limite XLSX sur le même appareil) passent automatiquement à la lecture en flux.

******

### Utilisation

******

1. Téléchargez l'APK depuis [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases) et installez-le. Il n'existe qu'un seul paquet pour toutes les ABI.
2. Lorsque vous ouvrez le plugin depuis le lanceur, accordez l'accès à tous les fichiers quand il est demandé, afin que la visionneuse et la boîte à outils puissent lire et écrire les fichiers que vous choisissez; les scripts n'ont pas besoin de cette autorisation pour traiter des fichiers.
3. Pour l'utiliser dans les scripts AutoJs6 ou le gestionnaire de fichiers, mettez à jour AutoJs6 vers 6.8.1 (version interne 6642) ou ultérieur et vérifiez que le plugin est activé dans le centre des plugins.

> Le plugin prend en charge les appareils sous Android 7.0 (API 24) ou ultérieur. Sa seule bibliothèque native provient de Jetpack Compose et est alignée sur des pages mémoire de 16 KB, si bien qu'un seul paquet sert toutes les ABI.

******

### Compatibilité

******

- Android 7.0 (API 24) ou ultérieur, un seul paquet pour toutes les ABI (environ 6.9 Mio; environ 6.2 Mio pour la 1.0.0, l'augmentation venant surtout du moteur ODS et des fonctions de graphiques, de remplissage de modèles et de rendu en images); la visionneuse, l'éditeur et la boîte à outils ne dépendent pas d'AutoJs6.
- Scripts AutoJs6 et gestionnaire de fichiers: nécessitent AutoJs6 6.8.1 (version interne 6642) ou ultérieur.
- Les méthodes de script ajoutées dans la 1.1.0 (fichiers ODS, `xlsx.fill`, `renderImage` et méthodes de graphiques) nécessitent la même version d'AutoJs6 que ci-dessus; avec une version récente d'AutoJs6 et la version 1.0.0 de ce plugin, ces méthodes signalent `UNSUPPORTED` et invitent à mettre à jour le plugin.
- Applications empaquetées par AutoJs6: doivent être empaquetées par AutoJs6 6.8.1 (version interne 6642) ou ultérieur, et ce plugin doit être installé sur l'appareil qui les exécute. L'empaquetage ajoute automatiquement l'autorisation `org.autojs.plugin.xlsx.permission.RUNTIME`: toujours aux projets Rhino, ainsi qu'aux projets Node.js (qui déclarent `files` ou ne restreignent pas les capacités) et aux projets Bun (qui déclarent `xlsx.control`); inutile de l'ajouter à la main dans `project.json`.
- Node.js: nécessite le plugin Node.js Runtime 2.2.0 ou ultérieur, chargé avec `require('autojs6:xlsx')`; le projet déclare `files` dans `node.permissions` de `project.json`, ainsi que `files.write` pour écrire des fichiers et `ui` pour ouvrir la visionneuse.
- Bun: nécessite le plugin Bun Runtime 0.23.0 ou ultérieur (Android 13 ou ultérieur), utilisé via `host.xlsx`; activez `xlsx.control` dans l'écran des paramètres de Bun Runtime.
- Appareils testés: émulateur Android 7.0 (API 24), Sony G8441 (Android 9), Sony XQ-AT72 (Android 12), Sony XQ-DQ72 et émulateur Android 13, Xiaomi Pad 23046RP50C (HyperOS, Android 15), OnePlus OPD2413 (ColorOS 15, Android 15).

******

### API De Script

******

Les scripts utilisent ces fonctions via le module global `xlsx` (également disponible sous le nom `$xlsx`) (référence complète: [module xlsx](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx) dans la documentation d'AutoJs6):

```javascript
let rows = xlsx.read("./orders.xlsx", { sheet: "Sheet1" });
let items = xlsx.read("./orders.xlsx", { header: true, range: "A1:F200" });
console.log(rows.length, items[0].name, items[0].date instanceof Date);

xlsx.write("./report.xlsx", [
    ["Item", "Qty", "Price", "Total"],
    ["Pen", 3, 1.5, { f: "B2*C2" }],
    ["Book", 2, 12, { f: "B3*C3" }],
], { header: true, styles: { header: { font: { bold: true }, fill: "#DDEBF7" } }, columnWidths: "auto", freeze: { rows: 1 } });

let wb = xlsx.open("./report.xlsx");
wb.sheet(1).addConditionalFormat("D2:D3", { type: "cellIs", operator: "gt", value: 10, style: { font: { color: "#C00000" } } });
wb.save();
wb.close();

let big = xlsx.open("./big.xlsx", { mode: "stream" });
big.sheet(1).eachRow((batch, startRow) => console.log(startRow, batch.length), { batch: 1000 });
big.close();

xlsx.convert("./orders.xlsx", "./orders.csv", { encoding: "GBK" });
xlsx.view("./report.xlsx", { title: "Report" }).on("select", (e) => console.log(e.row, e.values));

let charts = xlsx.open("./report.xlsx");
charts.sheet(1).addChart({ type: "column", title: "Total", categories: "A2:A3", series: [{ name: "D1", values: "D2:D3" }], anchor: "F2:M18" });
charts.save();
charts.close();
xlsx.convert("./report.xlsx", "./report.ods");
xlsx.renderImage("./report.xlsx", "./report.png", { range: "A1:D3", scale: 2 });
xlsx.fill("./invoice-template.xlsx", "./invoice.xlsx", { no: "A-1", items: [{ name: "Pen", qty: 3 }, { name: "Book", qty: 2 }] });
```

- La couche pratique (`read`, `write`, `append`, `convert`, `merge`, `split`, `dedupe`, `recalc`, `encrypt`, `decrypt`, etc.) ouvre et ferme le fichier à chaque appel; la couche objet `xlsx.open`, `xlsx.create` et `xlsx.createWriter` renvoie des classeurs ou des rédacteurs en flux réutilisables, avec au plus 16 ouverts en même temps par script.
- Chaque méthode existe sous une forme bloquante et sous une forme `xxxAsync` qui renvoie une Promise; la forme Async accepte `onProgress` et peut être annulée avec `cancel()`, et l'hôte ferme tous les classeurs ouverts par un script quand celui-ci s'arrête.
- Les chemins sont résolus par rapport au répertoire de travail du script et ouverts par AutoJs6 avant d'atteindre le plugin, si bien que les scripts n'ont pas besoin de l'autorisation de stockage du plugin; les opérations d'outil sans chemin de sortie écrivent dans `/sdcard/Documents/3-Tally Sheet/`.
- `xlsx.view(pathOrRows, options)` ouvre la visionneuse et renvoie un objet de session qui signale la sélection de lignes et la fermeture, et dont `update(rows)` actualise le contenu.
- Nouveautés de la 1.1.0: `xlsx.fill(template, output, data, options)` génère un fichier à partir d'un modèle; `xlsx.renderImage(source, output, options)` et `sheet.renderImage(output, options)` dessinent des feuilles de calcul en images et renvoient un objet `Image` quand aucun chemin de sortie n'est donné; `sheet.addChart`, `sheet.charts`, `sheet.updateChart`, `sheet.removeChart` et `writer.addChart` gèrent les graphiques. À l'écriture d'un ODS, le contenu perdu est listé dans `warnings` du résultat sous `ODS_LOSSY`.
- Les échecs lèvent `XlsxError`, dont le `code` est un code d'erreur stable, par exemple `PASSWORD_REQUIRED`, `WRONG_PASSWORD` ou `LIMIT_EXCEEDED`.

******

### FAQ

******

#### Puis-je l'utiliser sans AutoJs6?

Oui. La visionneuse, l'éditeur et la boîte à outils fonctionnent seuls. AutoJs6 n'est nécessaire que lorsque des scripts lisent ou écrivent des feuilles de calcul.

#### Quelle taille de feuille de calcul peut-on ouvrir?

Le chargement complet (visionneuse, éditeur et couche pratique) est limité à 1 million de cellules et signale `LIMIT_EXCEEDED` au-delà; la lecture et l'écriture en flux ne sont pas soumises à cette limite, utilisez donc `xlsx.open(path, { mode: "stream" })` et `xlsx.createWriter` pour les fichiers plus volumineux.

#### Les macros (VBA) sont-elles exécutées?

Non. Les fichiers XLSM peuvent être lus, et l'enregistrement conserve leurs macros telles quelles, mais le plugin n'exécute ni ne modifie les macros.

#### Les fichiers ODS perdent-ils du contenu?

C'est possible. Les fonctionnalités d'ODS et de XLSX ne se correspondent pas entièrement: les formats de nombre personnalisés, les liens hypertexte, la validation des données et d'autres contenus sont perdus à l'enregistrement en ODS, et la liste complète figure dans "Formats Pris En Charge". Avant d'écraser un fichier ODS pour la première fois, l'éditeur liste ces contenus; pour les conserver, enregistrez plutôt en XLSX.

#### Que faire si le rendu en image signale `LIMIT_EXCEEDED`?

Une image compte au plus 16 millions de pixels et au plus 16384 pixels de côté. Vous pouvez réduire `scale`, ne dessiner que la zone utile avec `range`, ou indiquer `pages` pour découper automatiquement en pages (200 pages au plus); le message d'erreur indique le plus grand `scale` qui tient.

#### Pourquoi un résultat d'un outil du gestionnaire de fichiers s'ouvre-t-il en "Copie"?

Sans l'accès à tous les fichiers, le plugin ne peut pas ouvrir directement le fichier de résultat dans le gestionnaire de fichiers; il en fait donc une copie et ouvre celle-ci. La copie s'ouvre prête à être modifiée comme tout autre fichier, mais ses modifications ne peuvent être enregistrées que dans un nouveau fichier avec "Enregistrer sous" dans le menu latéral, et le résultat d'origine n'est jamais réécrit. Une fois l'accès à tous les fichiers accordé dans le plugin, les résultats s'ouvrent directement et "Enregistrer" écrit dans le fichier de résultat lui-même.

******

### Permissions Et Sécurité

******

Le plugin réduit autant que possible ses autorisations:

- Entrées protégées: le service de capacité, le service d'entrée du gestionnaire de fichiers et l'entrée d'activation exigent l'autorisation de plugin d'AutoJs6 (`org.autojs.permission.PLUGIN`), les autres applications ne peuvent donc pas les appeler directement.
- Stockage: les fichiers traités par les scripts sont ouverts par AutoJs6 et transmis au plugin sous forme de descripteurs de fichier; l'accès à tous les fichiers ne sert qu'aux fichiers que vous ouvrez ou enregistrez dans les écrans du plugin.
- Macros et contenu externe: les macros VBA ne sont jamais exécutées, et les liens externes et données externes ne sont jamais actualisés; l'ouverture d'un fichier vérifie les taux de compression et la taille des entrées pour que les bombes de décompression ne puissent pas épuiser la mémoire.
- Réseau: utilisé uniquement pour vérifier les mises à jour; les fonctions ajoutées dans la 1.1.0 s'exécutent toutes sur l'appareil.

******

### Moteur Et Dépendances

******

Le moteur de feuilles de calcul est Apache POI 5.5.1 (avec XMLBeans, Apache Commons et aalto-xml), et les fichiers ODS sont lus et écrits par SODS 1.10.1, le tout intégré à l'APK du plugin:

- Relocalisation: Android ne fournit pas `javax.xml.stream` (StAX), la compilation relocalise donc avec Shadow l'API StAX dont dépend POI vers `io.github.supermonster003.shaded.javax.xml.stream`, implémentée par aalto-xml; l'artefact `libs/poi-shaded-5.5.1.jar` peut être recompilé depuis le module `poi-shaded` et comparé octet par octet. Les références StAX de SODS sont réécrites vers le même nom de paquet, et l'artefact `libs/sods-shaded-1.10.1.jar` est recompilé depuis le module `sods-shaded` et comparé.
- Bibliothèques natives: POI, SODS et leurs dépendances sont en Java pur, sans bibliothèque native; la seule bibliothèque native de l'APK provient de Jetpack Compose.
- Chiffrement ODS: lit les trois chiffrements écrits par LibreOffice (AES-256-CBC ou Blowfish avec PBKDF2, et AES-256-GCM du paquet entier avec Argon2id) et écrit en AES-256-CBC avec PBKDF2; quand l'appareil ne dispose pas d'un algorithme, il signale `UNSUPPORTED` en indiquant le nom de l'algorithme.
- Taille du paquet: R8 ne conserve que les classes POI et les schémas OOXML utilisés par les feuilles de calcul, et POI ajoute environ 2.7 MB à l'APK release (les mesures figurent à l'annexe F de la feuille de route).
- Journaux et fichiers temporaires: seuls les messages de POI de niveau warn et supérieur vont dans le journal Android; les fichiers temporaires des écritures en flux restent dans le répertoire de cache du plugin et sont supprimés à la fin de l'écriture.

******

### Interface Du Plugin

******

Les informations suivantes s'adressent aux développeurs de l'hôte AutoJs6 et de plugins; l'hôte utilise ces identifiants pour découvrir le plugin et négocier les capacités:

```text
application id: io.github.supermonster003.autojs6.plugin.three.tally.sheet
plugin id: three-tally-sheet
engine: xlsx
variant: default
info service: org.autojs.plugin.INFO (category three-tally-sheet)
capability service: org.autojs.plugin.XLSX (category xlsx)
viewer activity: org.autojs.plugin.XLSX_VIEWER_OPEN, android.intent.action.VIEW (csv, tsv, xls, xlsx, xlsm, ods)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6642
spreadsheet engine: Apache POI 5.5.1, javax.xml.stream relocated to io.github.supermonster003.shaded.javax.xml.stream
ods engine: SODS 1.10.1, its StAX references relocated to the same package
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### Feuille De Route

******

Les plans, décisions de conception et l'avancement sont consignés sous forme de liste à cocher dans ROADMAP.md. Les éléments non cochés n'ont pas été implémentés.

- [Voir ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/ROADMAP.md)

******

### Historique Des Versions

******

#### v1.1.2

_2026/12/05_

- `Correctif` Lorsque le plugin suit AutoJs6 et que le mode nuit d'AutoJs6 est réglé pour suivre le système, le premier démarrage à froid après un passage du système entre clair et sombre affichait encore l'écran de démarrage dans l'ancien mode, puis basculait vers la bonne apparence. L'écran de démarrage change désormais avec le système (Android 12 et versions ultérieures)
- `Amélioration` Remplacement des liens vers autojs6.com par leurs adresses GitHub (ce domaine expire en mars 2027)

#### v1.1.1

_2026/12/01_

- `Correctif` Lorsque l'apparence du plugin diffère de celle du système (par exemple un système clair et le plugin qui suit un AutoJs6 sombre), l'écran de démarrage d'un démarrage à froid s'affichait d'abord dans le mode du système, puis basculait vers l'apparence du plugin. Le plugin indique désormais son apparence au système, si bien que sur Android 12 et versions ultérieures, à partir du deuxième lancement après l'installation, l'écran de démarrage l'utilise d'emblée (sur Android 11 et versions antérieures, l'écran de démarrage suit toujours le système)

#### v1.1.0

_2026/11/22_

- `Note` Les fonctions de script ajoutées dans la 1.1.0 (fichiers ods, remplissage de modèles, rendu de feuilles en images et graphiques) nécessitent AutoJs6 6.8.1 (version interne 6642) ou ultérieur; avec une version récente d'AutoJs6 et la version 1.0.0 de ce plugin, ces méthodes signalent UNSUPPORTED et invitent à mettre à jour le plugin
- `Note` Les fonctionnalités d'ods et de xlsx ne se correspondent pas entièrement: les formats de nombre personnalisés, les liens hypertexte, la validation des données et d'autres contenus sont perdus à l'enregistrement en ods (liste complète dans la section "Formats Pris En Charge" du README); avant d'écraser un fichier ods pour la première fois, l'éditeur liste ces contenus; pour les conserver, enregistrez plutôt en xlsx
- `Note` Utilisation des nouvelles fonctions dans les scripts: [module xlsx de la documentation d'AutoJs6](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)
- `Fonctionnalité` Fichiers ods (le format utilisé par LibreOffice et d'autres suites bureautiques): les scripts, la visionneuse et l'éditeur peuvent tous les ouvrir et les enregistrer, y compris les fichiers chiffrés (les méthodes de chiffrement de toutes les versions de LibreOffice) et leurs graphiques; les ods volumineux sont lus automatiquement en continu et affichés page par page dans la visionneuse; les formats xlsx, xls, csv, etc. se convertissent en ods et inversement
- `Fonctionnalité` Graphiques: les scripts peuvent ajouter, lire, modifier et supprimer les graphiques des fichiers xlsx, xlsm et ods, de 8 types (histogrammes et barres, courbes, secteurs, anneaux, aires, nuages de points, radars, bulles; les histogrammes et les barres peuvent être empilés ou empilés à 100%), et les séries peuvent référencer d'autres feuilles; l'écriture en continu permet aussi d'ajouter des graphiques; lors d'une conversion entre xlsx et ods, les graphiques sont convertis avec le reste
- `Fonctionnalité` La visionneuse affiche les images et les graphiques des feuilles (les graphiques sont dessinés d'après les données du fichier, les graphiques 3D en 2D, et les types non pris en charge sous forme de cadre de substitution); un appui long sur une image propose "Enregistrer l'image"
- `Fonctionnalité` Éditeur: sélectionnez une plage puis "Insérer un graphique" (8 types, avec aperçu dans la boîte de dialogue), sélectionnez un graphique pour le modifier ou le supprimer, le tout avec annulation et rétablissement; les fichiers xls et csv ne prennent pas en charge les graphiques
- `Fonctionnalité` Remplissage de modèles (xlsx.fill): dans un modèle xlsx, xlsm, xls ou ods, des espaces réservés entourés de `{{` et `}}` marquent les emplacements à remplir, et il suffit de passer les données pour générer un rapport; prend en charge la copie de lignes pour chaque élément d'un tableau (les formules du bloc s'étendent en conséquence), les boucles imbriquées, la copie horizontale de groupes de colonnes pour former des tableaux croisés, la conservation ou la suppression de contenu selon une condition, une feuille générée par élément, et les espaces réservés d'image; une valeur manquante peut être laissée vide, garder son espace réservé ou provoquer une erreur
- `Fonctionnalité` Rendu de feuilles en images (xlsx.renderImage et sheet.renderImage): dessine en images png, jpg ou webp les feuilles d'un fichier (avec une plage au choix), les tableaux de lignes d'un script ou un classeur ouvert mais pas encore enregistré, avec les styles, les cellules fusionnées, les images et les graphiques dessinés comme dans la visionneuse; une feuille trop grande peut être découpée automatiquement en pages selon le nombre de lignes ou la hauteur et produire plusieurs images; sans chemin de sortie, un objet Image est renvoyé et peut être confié au module images
- `Fonctionnalité` Les scripts Node.js (Node.js Runtime 2.2.0 ou ultérieur) et Bun (Bun Runtime 0.23.0 ou ultérieur) peuvent aussi utiliser ces nouvelles méthodes, qui renvoient toutes une Promise
- `Fonctionnalité` Nouvelle entrée "Exporter en image" dans le menu latéral de la visionneuse: dessine en image la plage utilisée ou la sélection de la feuille courante, avec le choix de l'échelle, des en-têtes de lignes et de colonnes et du format, puis l'enregistre dans Documents/3-Tally Sheet/ ou la partage; au-delà de la taille maximale d'image, elle peut passer à un découpage en pages
- `Fonctionnalité` Deux nouveaux assistants dans la boîte à outils, "Remplir un modèle" et "Convertir en image": le premier choisit un modèle et un fichier de données JSON pour générer un rapport, avec le choix du traitement des valeurs manquantes; le second dessine une feuille, ou une plage de celle-ci, en images png, jpg ou webp, avec découpage en pages possible et aperçu sur la page de résultat
- `Fonctionnalité` Les outils de feuilles de calcul du gestionnaire de fichiers d'AutoJs6 gagnent "Convertir en ods" et "Convertir en image" (dessine la plage utilisée à l'échelle 2, découpée par lignes si elle ne tient pas sur une seule image); les outils existants de conversion, de fusion et de division acceptent aussi les fichiers ods, et les assistants de la boîte à outils peuvent aussi produire des ods
- `Fonctionnalité` Les sept assistants de la boîte à outils, "Exporter en image" de la visionneuse et la boîte de dialogue "Insérer un graphique" de l'éditeur proposent "Code de script": l'appel xlsx équivalent, que l'on peut copier ou ouvrir avec "Nouveau script dans AutoJs6"
- `Fonctionnalité` La visionneuse ouvre une feuille de calcul directement modifiable, sans toucher d'abord "Modifier"; le menu en haut à droite ajoute "Mode lecture seule", qui verrouille le contenu tout en permettant la sélection de plages, la copie, la recherche, le figement des volets et l'export en image, et conserve les modifications non enregistrées; les fichiers non modifiables (plus de 20 Mio ou d'un million de cellules, tableaux affichés par des scripts, etc.) s'ouvrent en lecture seule avec la raison, et un fichier csv est lui aussi chargé en entier et directement modifiable dans la limite de la mémoire, avec la progression affichée pendant le chargement d'un gros fichier, que la touche Retour annule, et s'ouvre en lecture seule avec la raison au-delà; avec l'accès à tous les fichiers, une feuille de calcul ouverte depuis l'application système "Fichiers" peut aussi être enregistrée directement, et plus seulement avec Enregistrer sous
- `Fonctionnalité` Un menu latéral en haut à gauche de la visionneuse: Enregistrer sous, Exporter en image, Ouvrir une feuille de calcul, fichiers récents (les 5 derniers affichés directement, plus la liste complète où chacun peut être retiré ou tout effacé), Accueil, Paramètres et Quitter; les fichiers ouverts dans la visionneuse sont aussi ajoutés aux fichiers récents, et changer de fichier demande d'abord quoi faire des modifications non enregistrées
- `Correctif` Les formules de mise en forme conditionnelle et de validation des données des fichiers xls étaient décalées: les règles écrites par ce plugin s'appliquaient à d'autres cellules dans Excel (par exemple MOD(B2,2)=0 défini sur B2:B11 devenait MOD(C3,2)=0 dans Excel), et la lecture d'un xls enregistré par Excel transformait les formules à références relatives en texte illisible; les formules sont désormais écrites et lues comme dans Excel. Un xls écrit par la version 1.0.0 se relit avec les formules réellement appliquées par Excel; redéfinissez ces règles si nécessaire
- `Correctif` Après l'insertion ou la suppression de colonnes dans un fichier xls, l'écriture de cellules pouvait faire perdre des cellules déplacées à l'enregistrement (par exemple, remplir une colonne nouvellement insérée pouvait écraser les cellules décalées vers la droite), et une cellule déplacée dont le type changeait (par exemple d'un nombre à du texte) se relisait avec son ancienne valeur; l'insertion / suppression de colonnes des scripts et l'éditeur de la visionneuse étaient tous deux concernés
- `Correctif` Les fonctions ajoutées depuis Excel 2007, comme IFERROR, SUMIFS, COUNTIFS, IFS et CONCAT, affichaient #NAME? dans Excel et #ADDIN? dans LibreOffice lorsqu'elles étaient utilisées dans des fichiers xls; elles sont désormais écrites comme le fait Excel, et les xls existants (y compris ceux écrits par la version 1.0.0) sont corrigés lorsqu'ils sont enregistrés à nouveau. Dans les fichiers xlsx, des fonctions plus récentes comme STDEV.S, IFS et CONCAT n'avaient pas le préfixe exigé par Excel, qui demandait alors de réparer le fichier; c'est également corrigé. Dans les formules relues, ces noms de fonction portent le préfixe _xlfn., comme dans les fichiers enregistrés par Excel
- `Correctif` Lorsque clearRules effaçait la partie supérieure gauche de la zone d'une mise en forme conditionnelle ou d'une validation des données dans un fichier xlsx, la règle de la zone restante vérifiait d'autres cellules (par exemple, après avoir effacé A1:A3 de A1>0 défini sur A1:A10, A4 vérifiait A1); la visionneuse évaluait aussi certaines zones d'une mise en forme conditionnelle xlsx appliquée à plusieurs zones par rapport aux mauvaises cellules
- `Correctif` D'autres endroits décalaient encore les formules de mise en forme conditionnelle et de validation des données des fichiers xls: la validation des données copiée lors de l'enregistrement dans un autre format, de la conversion, de la fusion ou de la division de fichiers; la validation des données d'après laquelle l'éditeur de la visionneuse vérifie la saisie (de même pour une validation xlsx appliquée à plusieurs zones); et, après l'insertion ou la suppression de lignes ou de colonnes, les références de plage et les références à d'autres feuilles dans la mise en forme conditionnelle (qui se décalaient ou devenaient #REF!). Tout cela est désormais corrigé
- `Correctif` Dans les fichiers xls enregistrés par Excel, la couleur de remplissage de la mise en forme conditionnelle ne pouvait pas être lue et n'était pas affichée dans la visionneuse (Excel enregistre la couleur de remplissage autrement que ce plugin)
- `Correctif` Après l'insertion ou la suppression de lignes ou de colonnes, la validation des données des fichiers xls restait sur ses anciennes cellules au lieu de suivre le déplacement; dans les fichiers xlsx, les formules de validation des données ne se déplaçaient pas, et la mise en forme conditionnelle d'autres feuilles qui pointait vers la feuille n'était pas mise à jour. Dans les deux formats, la mise en forme conditionnelle et la validation des données déplacent désormais leurs plages et leurs formules comme le fait Excel
- `Correctif` Lors de l'insertion de colonnes dans la feuille d'une règle de mise en forme conditionnelle ou de validation des données, les références relatives à d'autres feuilles dans la règle se décalent désormais vers la droite avec la règle, comme dans Excel (par exemple, D6>Other!B6 sur D6:D8 devient E6>Other!C6 sur E6:E8); lors de l'insertion ou de la suppression de lignes, ou de la suppression de colonnes, ces références continuent de pointer vers les mêmes cellules
- `Correctif` Les fonctions ajoutées depuis Excel 2007, comme IFERROR, SUMIFS et STDEV.S, ne pouvaient pas être calculées par Excel lorsqu'elles étaient utilisées dans la mise en forme conditionnelle, la validation des données ou les noms définis des fichiers xls, si bien que ces règles restaient sans effet; elles sont désormais écrites comme le fait Excel, et les xls existants sont corrigés lorsqu'ils sont enregistrés à nouveau. Dans la mise en forme conditionnelle et la validation des données des fichiers xlsx, des fonctions plus récentes comme STDEV.S n'avaient pas le préfixe exigé par Excel, qui demandait alors de réparer le fichier; le préfixe est désormais ajouté
- `Correctif` Le texte des fichiers xlsx écrits par createWriter (et des fichiers produits par certains autres programmes) ne pouvait pas être modifié: après xlsx.open, set puis l'enregistrement, l'ancien texte se relisait, le remplissage de modèles ne remplaçait pas les espaces réservés qu'il contenait, et l'enregistrement des modifications faites dans l'éditeur de la visionneuse gardait aussi l'ancien texte; il se modifie désormais normalement
- `Correctif` Excel enregistre à part, dans une partie d'extension des fichiers xlsx, la mise en forme conditionnelle et la validation des données dont les formules pointent vers d'autres feuilles, et le plugin ne voyait pas ces règles: getRules ne les renvoyait pas, la visionneuse n'affichait pas leurs formats, l'éditeur ne vérifiait pas la saisie d'après elles et ne proposait pas leurs listes déroulantes, elles ne se déplaçaient pas lors de l'insertion ou de la suppression de lignes ou de colonnes, clearRules ne pouvait pas les effacer, la conversion, la fusion et la division de fichiers ne les copiaient pas, et l'enregistrement en ods ne les comptait pas dans le contenu perdu. Elles sont désormais traitées comme les autres règles et toujours enregistrées comme le fait Excel
- `Correctif` Les fichiers ods sans partie de styles (comme les ods minimaux écrits à la main ou par certains outils) se lisaient avec 0 feuille et étaient traités comme vides; ils se lisent désormais normalement. Les ods enregistrés par LibreOffice et Excel n'étaient pas concernés
- `Correctif` Après le renommage ou la suppression d'une feuille, la mise en forme conditionnelle et la validation des données d'autres feuilles qui pointaient vers elle n'étaient pas mises à jour: après un renommage elles portaient encore l'ancien nom, après une suppression elles pointaient vers une feuille qui n'existe plus; lors d'un renommage, les graphiques d'autres feuilles et les noms valables uniquement dans une autre feuille n'étaient pas mis à jour non plus, et lorsque le nouveau nom contient des caractères comme des espaces, les références des graphiques de la feuille elle-même étaient mal écrites. Comme dans Excel, un renommage écrit désormais le nouveau nom (entre apostrophes si nécessaire) et une suppression remplace les références par #REF! (graphiques compris); les scripts, l'éditeur et le remplissage de modèles fonctionnent tous ainsi
- `Correctif` Lorsque la langue, le mode nuit ou la couleur du thème d'AutoJs6 différaient des réglages du système, les écrans du plugin se rechargeaient une fois juste après leur ouverture (bref clignotement; une visionneuse ouverte par xlsx.view dans un script se déclarait alors non visible, si bien que la remplacer aussitôt par un autre appel à xlsx.view échouait); ils s'ouvrent désormais directement avec l'apparence d'AutoJs6 lue en dernier
- `Amélioration` La page Historique des versions se développe et se réduit désormais par version: une version réduite affiche sa date et le nombre d'entrées par catégorie, une version développée ne nomme chaque catégorie qu'une fois; toutes les versions peuvent être développées ou réduites d'un coup, et la plus récente s'ouvre développée; la page a pour sous-titre le nom du plugin
- `Amélioration` Les liens de la page Historique des versions s'affichent désormais comme du texte de lien qui s'ouvre dans le navigateur au toucher, au lieu de leur balisage brut
- `Amélioration` Lorsque l'encodage GB18030 est choisi dans la conversion de format ou le réencodage csv de la boîte à outils, ou dans le gestionnaire de fichiers, un avis affiché une seule fois explique que les versions récentes d'Excel affichent des caractères illisibles en ouvrant un csv sans BOM, et comment l'ouvrir correctement dans Excel
- `Amélioration` Le message "Enregistré avec remarques" de l'éditeur et les remarques de la page de résultat de la boîte à outils, de "Exporter en image" dans la visionneuse et de la page d'outil du gestionnaire de fichiers s'affichent désormais dans la langue de l'interface au lieu de l'anglais d'origine; les scripts reçoivent toujours les warnings en anglais
- `Dépendance` Ajout de SODS 1.10.1 (moteur ods; l'API StAX dont il a besoin est relocalisée et partagée avec Apache POI)

##### Pour plus d'historique des versions

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/assets/doc/CHANGELOG-fr.md)

******

### Compilation

******

Cette section s'adresse aux développeurs souhaitant compiler le plugin depuis les sources.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\verify_poi_shaded.py
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_fixtures.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### Licence

******

Le code du projet est distribué sous [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE). Les composants et données tiers sont répertoriés dans les mentions tierces.

- [Mentions tierces (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/THIRD_PARTY_NOTICES.md)

******

### Liens

******

- Projet AutoJs6: https://github.com/SuperMonster003/AutoJs6
