# Algorigramme

Une application web simple et intuitive pour créer des algorigrammes (organigrammes de programmation / flowcharts).

![Algorigramme](https://img.shields.io/badge/version-1.0-blue) ![License](https://img.shields.io/badge/license-MIT-green)

## 🎯 Fonctionnalités

- **3 types de formes** : Début/Fin (ovale), Action (rectangle), Condition (losange)
- **Labels automatiques** : Les conditions ont automatiquement les labels "Oui" et "Non"
- **Connexions intelligentes** : Les flèches se créent et se routent automatiquement
- **Contournement d'obstacles** : Les flèches évitent les formes et les labels
- **Alignement automatique** : Les formes s'alignent entre elles lors du placement
- **Drag & Drop** : Glissez les formes depuis la barre latérale vers le canvas
- **Édition facile** : Double-clic pour modifier le texte des formes et labels
- **Undo/Redo** : Annuler et rétablir vos actions (Ctrl+Z / Ctrl+Y)
- **Export** : PNG et PDF
- **Sauvegarde** : Format XML pour sauvegarder et recharger vos travaux
- **Grille** : Affichage optionnel d'une grille de fond

## 🚀 Utilisation

### Installation

Aucune installation requise ! Il suffit d'ouvrir le fichier `algorigramme.html` dans un navigateur web moderne.

### Raccourcis clavier

| Touche | Action |
|--------|--------|
| `V` | Outil Sélection |
| `D` | Ajouter Début/Fin |
| `A` | Ajouter Action |
| `C` | Ajouter Condition |
| `F` | Outil Flèche |
| `Suppr` | Supprimer l'élément sélectionné |
| `Échap` | Désélectionner / Annuler |
| `Ctrl+Z` | Annuler |
| `Ctrl+Y` | Rétablir |

### Créer un algorigramme

1. **Ajouter des formes** : Cliquez sur les boutons de la barre latérale ou utilisez les raccourcis clavier
2. **Déplacer** : Cliquez et glissez les formes pour les repositionner
3. **Connecter** : Survolez une forme pour voir les connecteurs, puis glissez vers une autre forme
4. **Éditer** : Double-cliquez sur une forme ou un label pour modifier son texte
5. **Supprimer** : Sélectionnez un élément et appuyez sur Suppr, ou clic droit > Supprimer

### Navigation

- **Déplacer le canvas** : Cliquez et glissez dans une zone vide, ou maintenez Alt + clic
- **Molette** : Faites défiler le canvas

## 📁 Fichiers

- `algorigramme.html` - Application principale (fichier unique autonome)
- `elea-auto.js` - Script optionnel pour l'intégration Éléa (peut être ignoré)

## 💾 Sauvegarde

L'application sauvegarde automatiquement votre travail dans le localStorage du navigateur. Vous pouvez également :

- **Sauvegarder en XML** : Cliquez sur "Sauvegarder" pour télécharger un fichier `.xml`
- **Charger un XML** : Cliquez sur "Charger" pour ouvrir un fichier sauvegardé précédemment

## 🖼️ Export

- **PNG** : Export en image haute résolution (2x)
- **PDF** : Ouvre une fenêtre d'impression pour sauvegarder en PDF

## 🛠️ Technologies

- HTML5 Canvas
- JavaScript vanilla (aucune dépendance)
- CSS3

## 📱 Compatibilité

Fonctionne sur tous les navigateurs modernes :
- Chrome / Edge
- Firefox
- Safari

## 👨‍🏫 Contexte

Cette application a été créée pour un usage pédagogique, notamment pour l'enseignement de l'algorithmique au collège.

## ❤️ Soutenir le projet

Si cette application vous plaît, vous pouvez soutenir mon travail :

👉 [fr.tipeee.com/maxtechno](https://fr.tipeee.com/maxtechno/)

Merci ! 🙏

## 📄 Licence

MIT License - Libre d'utilisation, modification et distribution.

---

Créé avec ❤️ par Max
