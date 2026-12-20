Le plugin Pinyin4j apporte aux scripts AutoJs6 la romanisation du chinois caractère par caractère. Via le module global `pinyin4j`, les scripts convertissent du texte chinois en chaînes de pinyin au format réglable, consultent toutes les lectures de chaque caractère en Hanyu Pinyin, Wade-Giles et d'autres systèmes, et convertissent les tons numériques en marques de ton.

### Prise en main

1. Vérifiez que ce plugin est activé dans le Centre des plugins d'AutoJs6.
2. Exécutez `console.log(pinyin4j.of("拼音"))` dans un script. La sortie `pinyin` indique que le plugin est prêt. D'autres exemples suivent.

### Utilisation dans les scripts

`pinyin4j.of` renvoie une chaîne de pinyin, en minuscules et sans tons par défaut; `pinyin4j.as` convertit les tons numériques en marques de ton:

```js
console.log(pinyin4j.of("汉语拼音"));                             // "hanyupinyin"
console.log(pinyin4j.of("汉语拼音", " "));                        // "han yu pin yin"
console.log(pinyin4j.of("汉语拼音", { tone: "MARK", sep: " " })); // "hàn yǔ pīn yīn"
console.log(pinyin4j.as("han4 yu3 pin1 yin1"));                   // "hàn yǔ pīn yīn"
```

`pinyin4j.readings` renvoie toutes les lectures de chaque caractère, et l'option `system` change de système de romanisation:

```js
console.log(JSON.stringify(pinyin4j.readings("重A")));                          // [["zhong4","chong2"],["A"]]
console.log(JSON.stringify(pinyin4j.readings("间", { system: "WADE_GILES" }))); // [["chien1","chien4"]]
```

Avec AutoJs6 6.8.1 ou version ultérieure, les scripts peuvent aussi utiliser directement les classes Java de la bibliothèque Pinyin4j d'origine:

```js
let PinyinHelper = net.sourceforge.pinyin4j.PinyinHelper;
console.log(PinyinHelper.toHanyuPinyinStringArray("汉".charCodeAt(0))[0]); // han4
```

- L'option `tone` de `of` fixe le format des tons: `WITHOUT_TONE` (par défaut), `WITH_TONE_NUMBER` ou `WITH_TONE_MARK`, aussi abrégés en `NO`, `NUMBER` et `MARK`.
- L'option `case` fixe la casse, `v` l'écriture de ü et `sep` le séparateur entre syllabes; une chaîne passée en second argument sert de séparateur.
- L'option `system` de `readings` accepte `HANYU` (par défaut), `TONGYONG`, `WADE_GILES`, `YALE`, etc.
- Dans Node.js, chargez le module avec `require('autojs6:pinyin4j')`; dans Bun, utilisez `host.pinyin4j`. Les méthodes sont les mêmes et renvoient toutes une Promise.

### Prérequis

- Android 7.0 ou version ultérieure, AutoJs6 6.8.0 ou version ultérieure.
- L'utilisation directe des classes Java de `net.sourceforge.pinyin4j` nécessite AutoJs6 6.8.1 ou version ultérieure.
- La conversion s'effectue hors ligne sur l'appareil, sans réseau ni autorisation supplémentaire.

### Questions fréquentes

**Raisons pour lesquelles un appel à `pinyin4j` lève une exception**

Un appel lève une exception lorsque AutoJs6 ne trouve aucun plugin Pinyin4j utilisable, le plus souvent parce que ce plugin est désactivé dans le Centre des plugins ou que sa version n'est pas compatible avec AutoJs6. Activez ou mettez à jour ce plugin dans le Centre des plugins, puis relancez le script.

**Différences avec le plugin Pinyin**

Les deux plugins sont indépendants et peuvent être installés ensemble. Ce plugin fournit le module `pinyin4j`, renvoie des chaînes de pinyin et prend en charge plusieurs systèmes de romanisation; le plugin Pinyin fournit le module `pinyin`, renvoie les lectures candidates caractère par caractère et prend en charge la segmentation ainsi que les modes nom de famille et toponyme.

Toutes les méthodes et options sont décrites dans [Documentation AutoJs6 > Pinyin4j](https://supermonster003.github.io/AutoJs6-Documentation/#/pinyin4j); les autres informations se trouvent sur la [page du projet](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j).
