******

### Historique des versions

******

# v1.0.6

###### 2026/12/04

* `Amelioration` Réécriture des instructions affichées dans le Centre des plugins en trois parties: prise en main, utilisation dans les scripts et prérequis
* `Amelioration` Remplacement des liens vers autojs6.com par leurs adresses GitHub (ce domaine expire en mars 2027)

# v1.0.5

###### 2026/10/15

* `Correctif` La détection des codes-barres échouait avec une NullPointerException à chaque appel dans les versions de publication (R8 supprimait les constructeurs sans argument des classes d'enregistrement des composants de ML Kit)
* `Amelioration` Les icônes du centre de plugins utilisent les tailles, positions, images claires et sombres et fonds circulaires réglés dans Icon Studio, avec les sources et paramètres permettant de les reproduire
* `Amelioration` Les icônes des informations d'application Android utilisent les illustrations et les fonds clairs et sombres d'Icon Studio, en conservant les images transparentes du centre de plugins et les choix du lanceur

# v1.0.4

###### 2026/09/19

* `Correctif` Avertissements de lecture SDK XML v4 avec AGP 9.1 et contrôles d'alignement natif des APK déclenchés par erreur lors de l'assemblage des tests unitaires JVM, avec les plugins de compilation partagés 1.8.3
* `Amelioration` Après compileSdk, targetSdk passe à 37 (Android 17) ; le comportement du plugin ne dépend pas de la nouvelle cible

# v1.0.3

###### 2026/09/15

* `Amelioration` compileSdk passe à 37 (Android 17) ; targetSdk reste à 36 jusqu'à la vérification du comportement dépendant de la cible

# v1.0.2

###### 2026/09/13

* `Correctif` Les informations de version et d'ABI du centre des plugins correspondent à l'APK installé
* `Correctif` Les images encodées sont limitées à 64 MiB avec prise en charge des fichiers et des tubes
* `Correctif` Les dates de version utilisent un format anglais uniforme
* `Amelioration` Validation des versions, signatures et variantes complètes des APK avant la création des fichiers à télécharger
* `Amelioration` Les images peuvent contenir jusqu'à 16777216 pixels

# v1.0.1

###### 2026/09/11

* `Amelioration` Vérification à la compilation de l'alignement des pages de 16 KB des bibliothèques natives 64 bits, avec contrôle du contrat manifest et rapports JSON

# v1.0.0

###### 2026/09/01

* `Ajout` Ajout du service de plugin ML Kit Barcode avec l'ID `mlkit-barcode` et le moteur `mlkit-barcode`
* `Ajout` Ajout de la decouverte et de l'appel par l'hote via `org.autojs.plugin.MLKIT_BARCODE`
* `Ajout` Ajout de l'API de detection de codes-barres `detect(imageFd, options)` basee sur les descripteurs de fichiers image
* `Ajout` Ajout des filtres de formats de codes-barres, des limites de resultats et de l'option ML Kit `enableAllPotentialBarcodes`
* `Ajout` Retour de `rawValue`, `displayValue`, `rawBytes`, des noms de format, des noms de type de valeur, des rectangles englobants, des points d'angle et du JSON de charge utile structuree
* `Ajout` Ajout des metadonnees de plugin et des instructions d'utilisation localisees en espagnol/francais/russe/arabe/japonais/coreen/anglais/chinois simplifie/chinois traditionnel de Hong Kong/chinois traditionnel de Taiwan
* `Ajout` Ajout de builds APK separes par ABI pour `arm64-v8a`, `armeabi-v7a`, `x86_64`, `x86` et un APK `universal`
* `Amelioration` Conservation des dependances Google ML Kit barcode scanning, des bibliotheques natives et des assets de modele en dehors de l'APK hote AutoJs6
* `Amelioration` Les noms des APK de publication incluent la version et la variante ABI
* `Amelioration` Uniformiser la mise en page du README et la gestion des versions de la plateforme Gradle
* `Amelioration` Simplifier la description du plugin et normaliser la ponctuation des ressources multilingues
* `Dependance` Integration de `com.google.mlkit:barcode-scanning:17.3.0`
