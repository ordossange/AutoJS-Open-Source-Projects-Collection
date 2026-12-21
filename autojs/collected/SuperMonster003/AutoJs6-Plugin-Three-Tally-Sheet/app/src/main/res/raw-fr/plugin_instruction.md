3-Tally Sheet est le plugin de feuilles de calcul d'AutoJs6 : les scripts peuvent lire et écrire des fichiers XLSX / XLSM, XLS, CSV / TSV et ODS, styles, formules, graphiques et classeurs chiffrés compris, et aussi générer des rapports à partir de modèles ou dessiner des feuilles de calcul en images. C'est aussi un outil de feuilles de calcul utilisable sans AutoJs6, avec une visionneuse, un éditeur et des outils comme la conversion de format.

### Prise en main

1. Ouvrez 3-Tally Sheet depuis le lanceur et, sur la carte "Accès aux fichiers" de l'accueil, touchez "Accorder l'accès" pour que le plugin puisse lire et écrire les fichiers que vous choisissez.
2. Touchez "Ouvrir une feuille de calcul", choisissez un fichier, parcourez-le et modifiez-le dans la visionneuse, puis touchez "Enregistrer" ; pour seulement le consulter, cochez "Mode lecture seule" dans le menu en haut à droite.
3. Activez ce plugin dans le "Centre des plugins" d'AutoJs6.
4. Appelez le module `xlsx` dans vos scripts pour lire et écrire des feuilles de calcul ; voir les exemples ci-dessous.

### Fonctionnalités principales

- **Visionneuse** : affiche les styles, la mise en forme conditionnelle, les liens hypertexte, les commentaires, les images et les graphiques, avec la ligne d'en-tête et la première colonne figées ; change de feuille, trie, propose "Rechercher" et ouvre les classeurs chiffrés et les fichiers ODS ; un appui long sur une image propose "Enregistrer l'image", "Exporter en image" dans le menu latéral en haut à gauche enregistre ou partage en image la plage utilisée ou la sélection, et "Mode lecture seule" dans le menu en haut à droite garde la feuille en consultation seule tout en permettant de sélectionner des plages et de copier.
- **Éditeur** : les fichiers s'ouvrent directement pour modifier les valeurs et les formules, les lignes, les colonnes et les feuilles, les styles, la largeur des colonnes et la hauteur des lignes ; copie et colle les cellules avec leurs styles (les formules suivent la nouvelle position), propose "Insérer un graphique" sur une plage sélectionnée, avec "Annuler" et "Rétablir" ; s'il reste des modifications non enregistrées, revenir en arrière ou quitter demande d'abord s'il faut les enregistrer.
- **ODS** : ouvre et enregistre les fichiers ODS utilisés par LibreOffice et d'autres logiciels ; le contenu qu'ODS ne peut pas stocker (par exemple les liens hypertexte et la validation des données) est listé avant le premier écrasement du fichier, et le bouton par défaut est "Enregistrer sous".
- **Boîte à outils** : "Convertir le format", "Fusionner des fichiers", "Diviser un fichier", "Changer l'encodage du csv", "Supprimer les lignes en double", "Remplir un modèle" et "Convertir en image" s'exécutent en arrière-plan avec leur progression dans une notification, et "Tâches" sur l'accueil les liste ; "Code de script" sur les pages de confirmation et de résultat fournit l'appel `xlsx` équivalent, que l'on peut copier ou ouvrir avec "Nouveau script dans AutoJs6".
- **Chiffrement** : la visionneuse et la boîte à outils ouvrent les XLSX et XLS protégés par mot de passe ; quand la boîte à outils écrit un résultat, elle peut garder le mot de passe d'origine, en définir un nouveau ou n'en mettre aucun.
- **CSV** : détecte l'encodage (GBK et UTF-16 compris) et le séparateur, et se rabat sur "Encodage de lecture par défaut" ; écrit par défaut en UTF-8 avec BOM, pour qu'Excel n'affiche pas de caractères illisibles.
- **Entrées du gestionnaire de fichiers** : le gestionnaire de fichiers d'AutoJs6 ouvre directement les feuilles de calcul avec ce plugin et lance la conversion de format (y compris "Convertir en ods" et "Convertir en image"), la fusion, la division et le changement d'encodage csv sur les fichiers sélectionnés.
- **Paramètres** : le "Dossier de sortie" de la boîte à outils (Documents/3-Tally Sheet par défaut), les encodages csv par défaut en lecture et en écriture, l'"Indicateur d'ordre des octets (BOM)" et "Rechercher les mises à jour".
- **Apparence** : "Langue", "Mode nuit" et "Couleur du thème" suivent AutoJs6 par défaut et peuvent être réglés séparément ; l'"Icône du lanceur" peut aussi être changée.

### Utilisation dans les scripts

Dans les scripts Rhino d'AutoJs6, lisez et écrivez les feuilles de calcul avec le module global `xlsx` (alias `$xlsx`). L'exemple ci-dessous écrit report.xlsx, avec des formules et une ligne d'en-tête figée, dans le répertoire de travail du script, puis le relit avec l'en-tête comme clés :

```js
xlsx.write('./report.xlsx', [
    ['Item', 'Qty', 'Price', 'Total'],
    ['Pen', 3, 1.5, { f: 'B2*C2' }],
    ['Book', 2, 12, { f: 'B3*C3' }],
], { header: true, columnWidths: 'auto', freeze: { rows: 1 } });
let items = xlsx.read('./report.xlsx', { header: true });
toastLog(items[1].Item + ': ' + items[1].Total);
```

L'exemple ci-dessous ouvre report.xlsx dans la visionneuse ; quand l'utilisateur touche une ligne, il affiche les valeurs de cette ligne et ferme la visionneuse. AutoJs6 doit être au premier plan pour ouvrir la visionneuse :

```js
let session = xlsx.view('./report.xlsx', { selectable: true });
session.on('select', (e) => {
    toastLog(e.values.join(', '));
    session.close({ finish: true });
});
```

- Les méthodes simplifiées comme `read` et `write` ouvrent et ferment le fichier à chaque appel ; pour plusieurs opérations sur un même fichier, ouvrez le classeur avec `xlsx.open` et appelez `close()` à la fin.
- Les méthodes synchrones bloquent le thread courant ; dans les rappels d'interface des scripts ui, utilisez plutôt la méthode `Async` correspondante, qui renvoie une Promise, rapporte la progression avec `onProgress` et peut être annulée.
- Dans Node.js, chargez-le avec `require('autojs6:xlsx')` ; dans Bun, utilisez `host.xlsx`. Les méthodes sont les mêmes et renvoient toutes des Promise.
- L'utilisation complète et les codes d'erreur sont décrits dans [Documentation AutoJs6 > Xlsx](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx).

### Prérequis

- Android 7.0 ou ultérieur. La visionneuse, l'éditeur et la boîte à outils n'ont pas besoin d'AutoJs6.
- Le module `xlsx` et les entrées du gestionnaire de fichiers nécessitent AutoJs6 6.8.1 ou ultérieur, avec ce plugin activé dans le "Centre des plugins".
- Les applications empaquetées par AutoJs6 peuvent aussi utiliser le module `xlsx` : elles doivent être empaquetées par AutoJs6 6.8.1 ou ultérieur, et ce plugin doit être installé sur l'appareil qui les exécute.
- Les scripts Node.js nécessitent Node.js Runtime 2.2.0 ou ultérieur et doivent déclarer `files` et les autres capacités utiles dans `node.permissions` de `project.json`.
- Les scripts Bun nécessitent Bun Runtime 0.23.0 ou ultérieur (Android 13 et ultérieur), avec `xlsx.control` activé dans ses paramètres.
- L'autorisation "Accès à tous les fichiers" sert uniquement à ouvrir et enregistrer des fichiers dans les écrans du plugin, et les fichiers des scripts n'en ont pas besoin ; l'autorisation des notifications (Android 13 et ultérieur) affiche la progression des tâches de la boîte à outils.

### Questions fréquentes

**Ouverture des grandes feuilles de calcul**

Les classeurs jusqu'à 1 million de cellules sont chargés entièrement ; au-delà, ils sont lus automatiquement en flux, avec une mémoire indépendante de la taille, et la visionneuse affiche alors les valeurs sans les styles. Les scripts traitent les grandes feuilles par lots avec `sheet.eachRow` et les écrivent ligne par ligne avec `xlsx.createWriter`.

**Pourquoi le résultat d'un outil du gestionnaire de fichiers est marqué "Copie"**

Sans l'autorisation "Accès à tous les fichiers", le plugin ne peut pas ouvrir directement le fichier de résultat et en ouvre une copie. La copie peut être modifiée tout de suite, mais les modifications ne peuvent être gardées qu'avec "Enregistrer sous" dans un nouveau fichier ; une fois l'autorisation accordée dans le plugin, les résultats s'ouvrent directement.

**Traitement des macros (VBA)**

Le plugin n'exécute ni ne modifie les macros. Les fichiers XLSM peuvent être lus et gardent leurs macros intactes à l'enregistrement.

La compatibilité, les autorisations et la sécurité sont décrites sur la [page du projet](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet).
