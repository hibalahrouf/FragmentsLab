# 📱 Fragments Lab - Application Android

##  Objectif du projet
Ce projet a pour objectif de comprendre et pratiquer :

- La création de fragments dynamiques
- La navigation entre fragments avec FragmentManager
- La gestion des événements (clics, SeekBar)
- La sauvegarde et restauration de l’état
- Le cycle de vie d’un fragment

---

##  Fonctionnalités

###  Navigation entre fragments
L’application permet de basculer entre deux fragments :
- Fragment 1
- Fragment 2

---

###  Fragment 1
- Affiche un texte simple
- Bouton interactif
- Change le texte lors du clic

---

###  Fragment 2
- Contient une SeekBar (barre de progression)
- Affiche la valeur en temps réel
- Sauvegarde l’état lors de la rotation de l’écran

---

##  Navigation
- Les fragments sont affichés dans un `FrameLayout`
- Les boutons permettent de changer de fragment
- `addToBackStack()` permet de revenir en arrière avec le bouton "Back"

---


## 🎥 Démo vidéo
https://github.com/user-attachments/assets/9e076ca0-4314-4a49-af7b-dac17fe7f0b3
