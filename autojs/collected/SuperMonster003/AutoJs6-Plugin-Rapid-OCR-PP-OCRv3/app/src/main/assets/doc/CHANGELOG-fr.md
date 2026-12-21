******

### Historique des versions

******

# v1.0.7

###### 2026/12/04

* `Amélioration` Réécriture des instructions affichées dans le Centre des plugins en trois parties: prise en main, utilisation dans les scripts et prérequis
* `Amélioration` Remplacement des liens vers autojs6.com par leurs adresses GitHub (ce domaine expire en mars 2027)

# v1.0.6

###### 2026/10/10

* `Correction` Les assets de l'APK contenaient un fichier marqueur de déploiement des modèles vide
* `Correction` Les erreurs natives lors du chargement du modèle ou de l'inférence arrêtaient le processus du plugin; elles sont désormais renvoyées à l'hôte comme erreurs
* `Amélioration` Les icônes du centre de plugins utilisent les tailles, positions, images claires et sombres et fonds circulaires réglés dans Icon Studio, avec les sources et paramètres permettant de les reproduire
* `Amélioration` Les icônes des informations d'application Android utilisent les illustrations et les fonds clairs et sombres d'Icon Studio, en conservant les images transparentes du centre de plugins et les choix du lanceur
* `Amélioration` Le manifeste du paquet déclare les ABI prises en charge (`org.autojs.plugin.contract.SUPPORTED_ABIS`) pour l'hôte AutoJs6 et l'index officiel des plugins, avec les plugins de compilation partagés 1.9.0
* `Amélioration` OpenCV est lié de manière statique et privée et seules les méthodes JNI sont exportées; l'APK n'inclut plus libopencv_java4.so, il est plus léger et les applications empaquetées peuvent l'utiliser avec une autre version d'OpenCV
* `Dépendance` Remplacement du runtime partagé OpenCV 4.8.0 par les bibliothèques statiques du SDK Android OpenCV 4.8.0

# v1.0.5

###### 2026/09/19

* `Correction` Avertissements de lecture SDK XML v4 avec AGP 9.1 et contrôles d'alignement natif des APK déclenchés par erreur lors de l'assemblage des tests unitaires JVM, avec les plugins de compilation partagés 1.8.3
* `Amélioration` compileSdk et targetSdk passent à 37 (Android 17) ; le comportement du plugin ne dépend pas de la nouvelle cible

# v1.0.4

###### 2026/09/13

* `Correction` Accumulation de références locales JNI lors de la conversion de nombreux blocs de texte, pouvant saturer la table de références sous Android 7.x _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `Correction` Tampons natifs et références JNI temporaires conservés lors de la conversion des chaînes pendant l'initialisation, et traitement incorrect des chaînes vides _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `Correction` Les informations de version et d'ABI du centre des plugins correspondent à l'APK installé
* `Correction` Les images encodées sont limitées à 64 MiB avec prise en charge des fichiers et des tubes
* `Correction` Les dates de version utilisent un format anglais uniforme
* `Amélioration` Validation des versions, signatures et variantes complètes des APK avant la création des fichiers à télécharger
* `Amélioration` Les images peuvent contenir jusqu'à 16777216 pixels; les tampons bruts sont limités à 64 MiB
* `Amélioration` Étendre les ABI natives et les métadonnées du plugin à arm64-v8a, armeabi-v7a, x86 et x86_64, avec des APK universels et par ABI cohérents

# v1.0.3

###### 2026/09/12

* `Correction` Texte reconnu incorrect après la recréation du service ou des initialisations répétées du moteur, causé par l'ajout répété du dictionnaire OCR
* `Correction` Anciennes sessions ONNX conservées lors de la réinitialisation et accès concurrents entre l'initialisation et la reconnaissance dans le même processus

# v1.0.2

###### 2026/09/12

* `Correction` Correction de l'absence de `libc++_shared.so` dans les bibliothèques natives empaquetées : CMake utilise désormais explicitement la STL `c++_shared`, AGP embarque la libc++ du NDK r28.2 pour les 4 ABI et le moteur OCR se charge de nouveau sur les appareils à pages de 16 Ko
* `Correction` Échec de la tâche `clean` lorsque l'option de nettoyage des dépendances natives de Rapid OCR n'était pas initialisée
* `Amélioration` Bibliothèque native OpenCV 4.8.0 synchronisée avec la recompilation NDK r28c (Clang 19.0.1) (donneur : AutoJs6-Plugin-OpenCV) ; `libopencv_java4.so` des 4 ABI conserve l'alignement `PT_LOAD` de 16 Ko et embarque un manifeste de provenance

# v1.0.1

###### 2026/09/11

* `Correction` Un plantage lors de l'utilisation successive de Paddle OCR et Rapid OCR dans la même application empaquetée
* `Amélioration` Bibliothèque native RapidOcr recompilée avec le NDK r28.2 et des options d'édition de liens explicites pour les pages de 16 KB; les bibliothèques 64 bits RapidOcr et ONNX Runtime utilisent un alignement `PT_LOAD` de 16 KB
* `Amélioration` Vérification à la compilation de l'alignement des pages de 16 KB des bibliothèques natives 64 bits, avec contrôle du contrat manifest et rapports JSON
* `Dépendance` Mise a niveau de ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) version 1.14.0 -> 1.21.1
* `Dépendance` Mise à jour de OpenCV version 4.5.3 à 4.8.0

# v1.0.0

###### 2026/09/01

* `Ajout` Service de plugin Rapid OCR (PP-OCRv3 Mobile), avec ID de plugin `rapid-ocr-pp-ocrv3`, moteur `rapid-ocr` et variante `pp-ocrv3`
* `Ajout` Prise en charge de la découverte et de l'appel du plugin via l'action AIDL OCR partagée `org.autojs.plugin.PADDLE_OCR`
* `Ajout` Prise en charge de la reconnaissance de texte `ocr.rapid.recognizeText(image)` et de la détection de texte `ocr.rapid.detect(image)` pour les captures d'écran, les fichiers image locaux et les entrées image brutes ARGB_8888
* `Ajout` Les résultats de détection incluent le texte reconnu, les scores de confiance et les cadres englobants
* `Ajout` Intègre des modèles ONNX CPU PP-OCRv3 Mobile provenant de RapidOcrOnnx 1.2.2, exécutés avec ONNX Runtime 1.14.0 et OpenCV Mobile 4.5.3
* `Ajout` Ressources multilingues pour les informations du plugin, les instructions, README et CHANGELOG: espagnol/français/russe/arabe/japonais/coréen/anglais/chinois simplifié/chinois traditionnel de Hong Kong/chinois traditionnel de Taïwan
* `Amélioration` Prise en charge des builds APK par ABI, y compris `arm64-v8a`/`armeabi-v7a`/`x86_64` et un paquet `universal`
* `Amélioration` Déclaration des variantes ABI prises en charge dans les informations d'exécution du plugin
* `Amélioration` Les noms de fichiers APK de publication incluent le nom du projet, le numéro de version et la variante ABI
* `Amélioration` Ajout d'une tâche qui copie les APK de publication dans un répertoire distinct et ajoute un résumé CRC32 à chaque nom de fichier
* `Amélioration` Uniformiser la mise en page du README et la gestion des versions de la plateforme Gradle
