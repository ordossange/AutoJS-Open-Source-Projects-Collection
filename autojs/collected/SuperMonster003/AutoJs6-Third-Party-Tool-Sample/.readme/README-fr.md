<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>Un exemple de plugin tiers qui ajoute ses propres outils aux scripts AutoJs6 et à MCP, en Kotlin et en Java</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Third-Party-Tool-Sample?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Langues

******

Ce README est disponible dans les langues suivantes:

- [简体中文](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/README.md)
- [繁體中文 (香港)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-TW.md)
- [English](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-en.md)
- [Français](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-fr.md) [actuel]
- [Español](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-es.md)
- [Русский](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ru.md)
- [العربية](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ar.md)
- [日本語](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ja.md)
- [한국어](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ko.md)

******

### Introduction

******

Depuis le contrat d'outils de plugin v1, une application Android peut ajouter des outils à [AutoJs6](https://github.com/SuperMonster003/AutoJs6) sans aucune modification d'AutoJs6: le plugin décrit chaque outil (nom, description, paramètres, risque) dans un catalogue, et AutoJs6 liste les outils, vérifie chaque appel et le transmet. Les scripts appellent les outils via `plugins.tools`, les clients d'IA via [MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server). Ce dépôt est un exemple complet et fonctionnel d'un tel plugin, ainsi que le guide pour écrire le vôtre.

Il contient deux modules avec les trois mêmes outils: `ktsample` est écrit en Kotlin et `javasample` en Java. Tous deux reposent sur `PluginToolProviderService`, la classe de base facultative de la bibliothèque du contrat, et n'utilisent que des bibliothèques publiques de Maven Central et de Google.

Les APK sont signés avec leur propre clé, et non avec le certificat des plugins officiels d'AutoJs6. AutoJs6 les traite donc comme n'importe quel plugin tiers: ils apparaissent dans le Centre des plugins, restent inutilisés tant que vous ne les y avez pas autorisés, et leurs outils restent désactivés dans MCP tant que vous ne les activez pas. L'exemple montre tout ce parcours.

******

### Prérequis

******

- AutoJs6 6.8.0 ou version ultérieure (contrat d'outils de plugin v1, et détection dans le Centre des plugins des plugins qui ne fournissent que des outils)
- Android 7.0 (API 24) ou version ultérieure
- Pour compiler: JDK 17 ou ultérieur, Android Gradle Plugin 9.x, compileSdk 36 ou ultérieur; Kotlin 2.1 ou ultérieur pour le code Kotlin

******

### Outils

******

| Outil | Risque | Ce qu'il fait |
|---|---|---|
| `hash` | `readonly` | Calcule les empreintes MD5, SHA-1 et SHA-256 d'un fichier (un paramètre fichier, lu via son descripteur sans copie) |
| `thumbnail` | `write` | Réduit un fichier image ou l'écran actuel et l'écrit dans un fichier PNG (un paramètre image et une sortie fichier) |
| `split` | `write` | Découpe un fichier texte en parties de N lignes dans un répertoire et ignore les parties qui existent déjà (une sortie de répertoire) |

AutoJs6 nomme un outil `<short name>_<tool>`: le module Kotlin fournit `ktsample_hash`, `ktsample_thumbnail` et `ktsample_split`, le module Java les mêmes outils sous `javasample_`. Les clients MCP les voient sous les noms `mcp__autojs6__ktsample_hash`, etc.

******

### Démarrage rapide

******

- Installez `ktsample` ou `javasample` (ou les deux) depuis [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage), ou compilez les APK vous-même (voir ci-dessous).
- Ouvrez AutoJs6 > Centre des plugins, activez le plugin et autorisez-le. AutoJs6 ne se lie à aucun plugin tiers avant cela.
- Appelez les outils depuis un script, ou depuis un client d'IA via MCP Server.

Dans un script (les chemins sont relatifs au répertoire de travail du script):

```js
// Les outils du module Kotlin
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// Un outil en lecture seule: le résultat est l'objet JSON renvoyé par l'outil
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// Un paramètre image ('screen' ou un chemin) et une sortie fichier écrite dans un chemin de votre choix
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// Une sortie de répertoire: les parties sont placées dans un répertoire; les parties existantes sont conservées sauf si vous passez overwrite: true
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// Pourquoi un outil manque-t-il? La liste des fournisseurs l'indique (désactivé, non autorisé, catalogue refusé...)
console.log(plugins.tools.providers());
```

Dans MCP Server, les outils des plugins tiers sont désactivés jusqu'à ce que vous les activiez dans ses paramètres, car leurs descriptions parviennent au modèle d'IA telles que l'auteur les a écrites. Les outils `readonly` suivent l'interrupteur du plugin; les outils `write` se trouvent derrière un second interrupteur, désactivé par défaut.

******

### Écrire votre propre plugin d'outils

******

Les étapes ci-dessous suivent le module Kotlin; le module Java fait de même en Java. Les règles complètes se trouvent dans le [document du protocole](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md).

#### 1. Ajouter la bibliothèque du contrat

La bibliothèque contient le contrat Binder, les constantes et `PluginToolProviderService`. Elle apporte avec elle `autojs6-common-plugin-api` (pour `PluginInfo`) et la bibliothèque standard Kotlin, et nécessite `minSdk` 24 et `compileSdk` 36 ou ultérieur.

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

Vous pouvez aussi publier les bibliothèques depuis les sources d'AutoJs6 dans un dépôt local et faire pointer la propriété Gradle `autojs6.pluginApiRepo` vers celui-ci (voir [Publication des bibliothèques du contrat](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md)); ce dépôt lit déjà cette propriété dans `settings.gradle.kts`.

#### 2. Exporter le service fournisseur

Un seul service exporté pour l'action `org.autojs.plugin.TOOL_PROVIDER`, protégé par la permission `org.autojs.permission.PLUGIN` afin que seul AutoJs6 puisse s'y lier. Rien d'autre n'est nécessaire: AutoJs6 liste dans son Centre des plugins un plugin qui ne fournit que des outils, avec le nom et la version issus de `createPluginInfo` et la description issue de la ressource de chaîne `plugin_description` lorsqu'elle existe.

```xml
<service
    android:name=".SampleToolProviderService"
    android:exported="true"
    android:permission="org.autojs.permission.PLUGIN">
    <intent-filter>
        <action android:name="org.autojs.plugin.TOOL_PROVIDER" />
    </intent-filter>
</service>
```

Facultatif mais recommandé: certains systèmes, comme ColorOS, refusent de se lier à une application qui n'a jamais été lancée. Ajoutez une activité invisible pour l'action `org.autojs.plugin.action.WAKE` (voir `WakeActivity` et le manifeste de ce dépôt), et AutoJs6 la démarre une fois pour réveiller le plugin.

#### 3. Décrire les outils dans un catalogue

Le catalogue est un document JSON; cet exemple le conserve dans `src/main/assets/catalog.json`. Extrait:

```json
{
  "shortName": "ktsample",
  "tools": [
    {
      "name": "hash",
      "title": "Hash a file (Kotlin sample)",
      "description": "Computes the MD5, SHA-1 and SHA-256 digests of a file and its size in bytes.",
      "inputSchema": {
        "type": "object",
        "properties": {
          "file": {"type": "string", "x-autojs6-type": "file", "description": "The file to hash."},
          "algorithms": {"type": "array", "items": {"type": "string", "enum": ["md5", "sha1", "sha256"]}, "minItems": 1, "maxItems": 3}
        },
        "required": ["file"],
        "additionalProperties": false
      },
      "risk": "readonly",
      "timeoutMs": 120000
    }
  ]
}
```

- `shortName`: 2 à 16 lettres minuscules et chiffres commençant par une lettre, unique parmi tous les plugins. Lorsque deux plugins du même niveau de confiance revendiquent le même nom court, les deux sont refusés, choisissez donc un nom qui vous est propre.
- `name`: des mots en minuscules reliés par `_`; `<shortName>_<name>` compte au plus 50 caractères. `description` est en anglais et parvient au modèle d'IA telle qu'elle est écrite.
- `inputSchema`: un objet JSON Schema fermé (`additionalProperties: false`) limité à un petit sous-ensemble: `type`, `description`, `default`, `enum`, `properties`, `required`, `minLength` / `maxLength`, `minimum` / `maximum`, `items`, `minItems` / `maxItems`, `oneOf`. Les mots-clés inconnus rendent l'outil invalide. AutoJs6 vérifie chaque appel par rapport au schéma et complète les valeurs par défaut avant l'exécution de votre code.
- `x-autojs6-type` sur une chaîne de premier niveau la transforme en `image` (`'screen'` ou un chemin), en `file` ou en `directory`: AutoJs6 vérifie le chemin, ouvre le fichier et vous remet un descripteur au lieu de la chaîne.
- `outputSchema` (facultatif) décrit l'objet résultat; `risk` vaut `readonly`, `write`, `destructive` ou `network`; `timeoutMs` (30000 par défaut, au plus 300000) et `maxConcurrency` (1 par défaut, au plus 4) sont facultatifs.
- `outputs` déclare les sorties binaires: `{name, mimeType}` pour un fichier, `{name, kind: 'directory'}` pour un répertoire. C'est l'appelant qui choisit où elles vont.

#### 4. Implémenter le fournisseur

Héritez de `PluginToolProviderService`: cette classe répond aux appels Binder d'AutoJs6, vérifie la version du contrat, refuse les outils absents du catalogue, exécute chaque appel sur un thread de travail, transmet l'annulation, applique les limites, ferme chaque descripteur et signale chaque appel exactement une fois. Vous écrivez trois méthodes:

```kotlin
class SampleToolProviderService : PluginToolProviderService() {

    private val catalog by lazy { assets.open("catalog.json").use { it.readBytes().decodeToString() } }

    override fun createPluginInfo() = PluginInfo().apply {
        name = "Tool Sample (Kotlin)"
        author = "Your Name"
        versionName = BuildConfig.VERSION_NAME
        versionCode = BuildConfig.VERSION_CODE.toLong()
    }

    override fun createCatalogJson(): String = catalog

    override fun onCall(call: PluginToolCall): PluginToolResult = when (call.tool) {
        "hash" -> HashTool.run(call)
        else -> throw PluginToolException(PluginToolErrorCodes.UNKNOWN_TOOL, "no tool ${call.tool}")
    }
}
```

En Java, la même classe étend `PluginToolProviderService` et redéfinit les trois mêmes méthodes; chaque utilitaire de la bibliothèque du contrat dispose d'une forme statique ou d'un getter pour Java (voir le module `javasample`).

```java
public class SampleToolProviderService extends PluginToolProviderService {

    @Override
    protected PluginToolResult onCall(PluginToolCall call) throws Exception {
        PluginToolInput input = call.requireInput("file");
        // ... read input.openStream(), check call.throwIfCancelled() now and then ...
        return new PluginToolResult(new JSONObject().put("bytes", 42)).withText("42 bytes");
    }

    // createPluginInfo() and createCatalogJson() as in Kotlin
}
```

#### 5. Entrées, sorties et annulation

- `call.arguments` est l'objet JSON des arguments ordinaires. Les paramètres image, fichier et répertoire n'y figurent pas: lisez-les avec `call.requireInput(name)` / `call.input(name)` (un fichier) ou `call.inputsOf(name)` (les fichiers d'un répertoire), puis `openStream()` ou `readBytes(maxBytes)`.
- Renvoyez `PluginToolResult(json)`, éventuellement avec `.withText(summary)` et `.withOutput(name, mimeType, file | bytes | descriptor)` pour les sorties fichier. Interrogez d'abord `call.wantsOutput(name)` pour éviter un travail que personne n'a demandé.
- Pour une sortie de répertoire, `call.directoryOutput(name)` fournit `createDirectory(path)` et `openFile(path)`. `openFile` renvoie null lorsque le fichier existe et que l'appelant n'a pas autorisé l'écrasement: ignorez-le et continuez (`existing` liste ces chemins). AutoJs6 ne met les fichiers en place que si l'appel réussit.
- Un travail long vérifie `call.isCancelled` ou appelle `call.throwIfCancelled()` de temps en temps. L'annulation interrompt aussi le thread de travail, et `call.onCancel { ... }` permet d'arrêter un travail bloquant.

#### 6. Erreurs

- Levez `PluginToolException(code, message)` avec un code de `PluginToolErrorCodes`, par exemple `NOT_READY` tant qu'un modèle manque ou `INPUT_UNREADABLE` pour une image endommagée. Le message est en anglais et parvient à l'appelant.
- Une `IllegalArgumentException` (par exemple issue de `require` en Kotlin) est signalée comme `INVALID_ARGUMENTS`, toute autre exception comme `FAILED`, et tout ce qui suit une annulation comme `CANCELLED`.

#### 7. Confiance et interrupteurs

- Les plugins signés par l'auteur d'AutoJs6 sont OFFICIAL; ceux d'autres auteurs deviennent USER_GRANTED une fois que l'utilisateur les a autorisés dans le Centre des plugins.
- Les scripts peuvent appeler tous les outils d'un plugin activé et autorisé.
- MCP Server laisse désactivés les outils des plugins USER_GRANTED jusqu'à ce que l'utilisateur les active; les outils de risque `write`, `destructive` ou `network` nécessitent un second interrupteur. Déclarez le risque réel: c'est lui qui détermine quel interrupteur protège l'outil.

#### 8. Limites

- Catalogue: au plus 256 KiB d'UTF-8 et 64 outils
- Arguments: 64 KiB; JSON du résultat et texte ensemble: 512 KiB en UTF-8 et 192 Ki unités UTF-16
- Entrées image et sorties fichier: 8 MiB chacune; entrées fichier: 512 MiB chacune; jusqu'à 16 fichiers par paramètre répertoire
- Sorties de répertoire: jusqu'à 100000 fichiers, chemins jusqu'à 4096 octets (255 par segment)
- Durée: le `timeoutMs` de l'outil, au plus 300000 ms

#### 9. Tests

- Gardez autant que possible la logique de chaque outil indépendante des classes Android et testez-la sur la JVM (voir `ToolLogicTest` dans les deux modules).
- Sur le téléphone, `plugins.tools.providers()` affiche l'état de chaque fournisseur et les raisons pour lesquelles AutoJs6 a refusé un catalogue ou un outil; `plugins.tools.list()` affiche ce qui est disponible.

******

### Compiler ce dépôt

******

La seconde commande utilise les bibliothèques du contrat d'un dépôt local au lieu de Maven Central:

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

Sans `sign.properties`, les APK release restent non signés. Copiez `sign.properties.example` vers `sign.properties` (ignoré par git), faites-le pointer vers votre propre keystore hors du dépôt et renseignez les mots de passe.

******

### Historique des versions

******

##### v1.0.0 (2026-10-16)

* `fonctionnalité` Tool Sample (Kotlin) et Tool Sample (Java), deux plugins d'exemple qui ajoutent les outils `hash` (empreintes de fichiers), `thumbnail` (miniatures d'images ou de l'écran) et `split` (découpage de fichiers texte) aux scripts AutoJs6 et à MCP
* `fonctionnalité` Guide en dix langues pour écrire votre propre plugin d'outils: dépendance, manifeste, catalogue d'outils, fournisseur, entrées et sorties, erreurs, confiance et limites

******

### Liens

******

- [AutoJs6](https://github.com/SuperMonster003/AutoJs6)
- [Protocole d'outils de plugin v1](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (en anglais)
- [Publication des bibliothèques du contrat sur Maven Central](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) (en anglais)
- [AutoJs6 MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)
- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)

******

### Licence

******

L'exemple est publié sous la [licence MIT](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE): copiez-en n'importe quelle partie dans votre propre plugin.
