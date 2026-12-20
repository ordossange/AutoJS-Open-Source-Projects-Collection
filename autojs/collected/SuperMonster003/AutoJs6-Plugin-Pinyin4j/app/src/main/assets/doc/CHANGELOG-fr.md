******

### Historique Des Versions

******

# v1.4.2

###### 2026/12/05

* `Amélioration` Réécriture des instructions affichées dans le Centre des plugins en quatre parties: prise en main, utilisation dans les scripts, prérequis et questions fréquentes
* `Amélioration` Remplacement des liens vers autojs6.com par leurs adresses GitHub (ce domaine expire en mars 2027)

# v1.4.1

###### 2026/11/18

* `Amélioration` Fond coloré de l'icône du plugin supprimé, motif "拼" d'origine conservé, sa couleur suit désormais les thèmes clair et sombre

# v1.4.0

###### 2026/11/03

* `Fonctionnalité` Les scripts peuvent de nouveau utiliser directement les classes Java du paquet net.sourceforge.pinyin4j (comme net.sourceforge.pinyin4j.PinyinHelper), avec la même écriture qu'avant AutoJs6 6.8.0 (nécessite AutoJs6 6.8.1 ou ultérieur)

# v1.3.2

###### 2026/10/05

* `Correctif` Avertissements de lecture SDK XML v4 avec AGP 9.1 et contrôles d'alignement natif des APK déclenchés par erreur lors de l'assemblage des tests unitaires JVM, avec les plugins de compilation partagés 1.8.3
* `Amélioration` compileSdk et targetSdk passent à 37 (Android 17) ; le comportement du plugin ne dépend pas de la nouvelle cible
* `Amélioration` Les icônes des informations d'application Android utilisent les illustrations et les fonds clairs et sombres d'Icon Studio, en conservant les images transparentes du centre de plugins et les choix du lanceur

# v1.3.1

###### 2026/09/13

* `Correctif` Conserver la date de version du plugin en anglais quelle que soit la langue de la machine de compilation
* `Amélioration` Ressources traduites cohérentes, activation explicite du plugin et validation des paquets de publication

# v1.3.0

###### 2026/09/11

* `Note` `pinyin4j.readings()` et le provider Node.js exigent un hôte AutoJs6 mis à jour avec le contrat readings v1; les anciens hôtes peuvent continuer à utiliser `of` et `as`
* `Fonctionnalité` `pinyin4j.readings(text, options)` renvoie toutes les prononciations ordonnées du dictionnaire, une ligne par point de code Unicode, et conserve une entrée non mappée comme candidat unique
* `Fonctionnalité` `romanization` / `system` expose Hanyu, Tongyong, Wade-Giles, MPS2, Yale et Gwoyeu Romatzyh; Hanyu prend en charge les tons numériques, marqués ou omis, la casse et les formes de `ü`
* `Amélioration` Ajout en fin de contrat de la transaction Binder `readings` et de la capacité entière `pinyin4j.readings.version = 1`; les nouveaux hôtes ne l'appellent qu'après négociation et se replient sans risque sur un candidat Hanyu par point pour les anciens plugins
* `Amélioration` Ajout de limites strictes pour la source, la matrice et le JSON UTF-8, avec couverture Binder Android 9/12/13/15; la même capacité est ouverte à Node.js via la capacité explicite `pinyin4j` de l'hôte
* `Amélioration` La vérification de compilation rejette les dépendances natives involontaires et produit un rapport JSON

# v1.2.0

###### 2026/09/01

* `Note` Les prononciations multiples et les six systèmes de romanisation existent actuellement seulement comme noyau testé côté plugin et proposition de contrat; `pinyin4j.readings()` ne sera pas une API de script publique avant la mise à niveau de l'AIDL et des routes hôte AutoJs6
* `Correctif` `of` ne supprime plus les trous du dictionnaire et ne scinde plus les caractères des plans supplémentaires: il parcourt les points de code Unicode, convertit chaque entrée réelle dont `〇`, conserve toute entrée non mappée intacte et aligne les séparateurs sur les points de code
* `Correctif` `pinyin4j.as(text)` ne convertit désormais que les syllabes numériques complètes et valides, conserve les fragments invalides ou intégrés à des caractères alphanumériques, gère la casse et `v` / `u:` / `ü`, et traite correctement les graphies `ue` simples comme `jue4` -> `juè`
* `Amélioration` Couverture réelle du dictionnaire figée par un test BMP exhaustif: 20 378 mappages, dont 20 377 dans U+4E00-U+9FA5 et le dernier pour `〇`; les 525 trous de l'ancienne plage et une empreinte SHA-256 du corpus sont aussi contrôlés
* `Amélioration` Ajout d'un noyau testé de toutes les prononciations candidates pour Hanyu, Tongyong, Wade-Giles, MPS2, Yale et Gwoyeu Romatzyh, ainsi que d'une proposition documentée pour un AIDL JSON additif, la négociation de capacité et le repli vers l'ancienne implémentation
* `Amélioration` Ajout d'un registre des risques de pinyin4j 2.5.1 avec empreintes binaires et sources, constats sur l'amont et les métadonnées de licence, limites connues et barrières de mise à niveau ou de fork
* `Amélioration` Ajout de bases reproductibles de performances JVM et du point d'entrée Android Service/AIDL, d'un analyseur ZIP/ressources du release APK et d'une comparaison de sélection des plugins fondée sur des mesures

# v1.1.0

###### 2026/09/01

* `Correctif` Suppression du séparateur final produit avec les séparateurs non blancs et conservation exacte des caractères non chinois, y compris les espaces en début et fin de texte
* `Correctif` Normalisation des voyelles de troisième ton avec brève héritées de pinyin4j 2.5.1 vers les formes standard avec caron (par exemple `yŭ` vers `yǔ`), en minuscules comme en majuscules
* `Amélioration` Ajout de tests unitaires JVM pour les noms et alias d'options, les valeurs abrégées, les combinaisons de sortie, les valeurs par défaut, les erreurs, la conversion des tons et les métadonnées d'exécution, ainsi que de tests Android instrumentation pour la découverte réelle du service et les allers-retours Binder
* `Amélioration` Ajout de workflows GitHub Actions qui refusent toute dérive des documents générés, exécutent les tests unitaires, construisent l'APK debug, compilent les tests instrumentation et téléversent l'APK produit
* `Amélioration` Ajout de `.python/prepare_release.py` pour construire et vérifier un APK universal signé, valider sa version, calculer CRC32 et SHA-256, puis générer atomiquement `SHA256SUMS.txt` et le fichier anglais `RELEASE_NOTES.md`
* `Amélioration` Uniformiser la mise en page du README et la gestion des versions de la plateforme Gradle

# v1.0.1

###### 2026/08/31

* `Note` Cette version n'améliore que la documentation et l'outillage associé; le comportement de conversion en pinyin et toutes les API de script restent inchangés
* `Correctif` Correction de l'usage erroné `pinyin4j.asTone(text)` présent dans les anciennes docs: l'hôte expose en réalité `pinyin4j.as(text)` (la méthode AIDL sous-jacente s'appelle toujours `asTone`)
* `Amélioration` Refonte du README en 10 langues: ajout des sections utilisation, démarrage rapide, tableau de référence des options, API de script, auto-vérification, FAQ, permissions et sécurité, comparaison des plugins frères et interface du plugin
* `Amélioration` Mise à niveau du générateur de docs vers l'implémentation unifiée partagée entre plugins frères: détection de dérive `--check`, validation des clés et des formes entre langues, rejet des symboles pleine largeur et contrôles d'alignement des versions
* `Amélioration` Intégration des instructions du centre de plugins (`plugin_instruction.md`) dans la même chaîne de génération JSON multilingue, éliminant la double maintenance des sources
* `Amélioration` Ajout de la feuille de route ROADMAP.md, avec renvois croisés bidirectionnels et comparaison avec le plugin frère Pinyin

# v1.0.0

###### 2026/07/15

* `Fonctionnalité` Service du plugin Pinyin4j: ID de plugin `pinyin4j`, découvert et appelé automatiquement par AutoJs6 via `org.autojs.plugin.PINYIN4J`, encapsulant la bibliothèque `com.belerweb:pinyin4j:2.5.1`
* `Fonctionnalité` API de conversion: `pinyin4j.of(text, options)` convertit le texte chinois en pinyin Hanyu caractère par caractère; une chaîne passée en second argument sert directement de séparateur
* `Fonctionnalité` API de restauration des tons: `pinyin4j.as(text)` restaure le pinyin à tons numériques (comme `han4`) en pinyin à marques de ton (comme `hàn`), via la méthode AIDL `asTone`
* `Fonctionnalité` Options flexibles: alias comme `case` / `tone` / `v` / `sep` et raccourcis de valeurs comme `MARK` / `NUMBER` / `NO`, avec erreurs localisées en cas de valeur invalide
* `Fonctionnalité` Ressources multilingues: métadonnées du plugin et instructions disponibles en 10 langues
* `Fonctionnalité` README et CHANGELOG générés en Markdown multilingue depuis les sources JSON via `.python/generate_markdown.py`
