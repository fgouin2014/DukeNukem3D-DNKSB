# 📖 Duke Nukem 3D — Manuel de Rétro-Ingénierie des Animations

> **Comment relier les définitions (DEFS.CON) et les comportements (USER.CON / GAME.CON) pour extraire les bons sprites.**

Pour trouver exactement quelles images (`tiles`) composent une animation dans Duke Nukem 3D, vous avez besoin de combiner les informations de deux sources :

1. **L'ID de Base du sprite** (Défini dans `DEFS.CON` - *voir duke3d_con_reference.md*)
2. **Les paramètres de l'Action** (Défini dans `USER.CON` ou `GAME.CON` - *voir duke3d_actions_reference.md*)

---

## 🧪 La Formule Mathématique

Le moteur Build Engine calcule le numéro de la première image d'une animation comme ceci :

**`Image de Départ = (ID de Base) + (Offset de l'Action)`**

Une fois l'Image de Départ trouvée, l'animation se lit de manière séquentielle sur le **(Nombre de Frames)** défini par l'Action.

---

## 🐷 Exemple Pratique n°1 : Le Pig Cop qui tire

**Étape 1 : Trouver l'ID de Base du monstre**
- Cherchez le monstre dans `duke3d_con_reference.md`.
- Vous trouvez : `PIGCOP` = **2000**.
- **Votre ID de Base est 2000.**

**Étape 2 : Trouver l'Action d'attaque**
- Cherchez "PIG" et "SHOOT" dans `duke3d_actions_reference.md`.
- Vous trouvez l'action : `APIGSHOOT`.
- Les données indiquent : **Offset = 20** | **Frames = 3**.

**Étape 3 : Calculer la séquence**
- `Image de Départ = 2000 + 20 = 2020`.
- L'animation dure 3 images.
- **Résultat :** Le Pig Cop qui tire correspond aux tiles **2020, 2021 et 2022**.

*(Pour l'extraire avec notre script Python : `start_tile=2020`, `end_tile=2022`)*

---

## 🏃 Exemple Pratique n°2 : Duke qui marche (Multijoueur)

**Étape 1 : Trouver l'ID de Base du joueur**
- Dans `duke3d_con_reference.md`, le joueur principal est `DUKENUKEM` = **2497**.
- **Votre ID de Base est 2497.**

**Étape 2 : Trouver l'Action de marche**
- Dans `duke3d_actions_reference.md`, l'action de marche est généralement appelée `APLAYERWALK` (ou liée via `pwalking`).
- L'action `APLAYERWALK` a un **Offset de 5** et compte **4 Frames**.

**Étape 3 : Calculer la séquence**
- `Image de Départ = 2497 + 5 = 2502`.
- L'animation dure 4 images.
- **Résultat :** Duke qui marche correspond aux tiles **2502, 2503, 2504 et 2505**.

---

## 🔫 Cas Particulier : Le HUD et les Armes de Duke

Pour les éléments vus à la première personne (HUD), le jeu n'utilise pas toujours le système complexe d'`action`. Les animations des armes sont souvent "codées en dur" dans la logique de tir.

Cependant, la règle de séquence séquentielle s'applique presque toujours.
- Vous cherchez le coup de pied dans `duke3d_con_reference.md` et trouvez : `KNEE = 2521`.
- Sans avoir besoin d'action spécifique, vous pouvez déduire visuellement en parcourant les assets extraits que l'animation du coup de pied est la séquence immédiate : **2521, 2522, 2523**.

---

## 📐 Glossaire des Paramètres d'Action

| Paramètre | Description |
|-----------|-------------|
| **Offset** | Le nombre à ajouter à l'ID de Base (Défini dans `DEFS.CON`). |
| **Frames** | Combien d'images composent l'animation. |
| **Vues (ViewType)** | Définit si le sprite est 2D statique ou 3D directionnel. <br> `1` = Vue de Face uniquement.<br> `5` = 5 Angles (Face, Diagonale, Profil, Dos-Diagonale, Dos). Le moteur inverse le profil pour l'autre côté.<br> `8` = 8 Angles (utilisé surtout pour le joueur en multijoueur). |
| **Délai** | Le temps d'attente (en tics du moteur de jeu) entre chaque image. Un petit chiffre = animation très rapide. |

*(💡 Astuce : Dans Duke Nukem 3D, un sprite avec 5 angles ("Vues = 5") prendra `5 × Frames` images au total dans le fichier `.ART`.)*
