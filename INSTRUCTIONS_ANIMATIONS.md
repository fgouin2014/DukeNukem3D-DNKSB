# 🎬 Système d'Animation Piloté par les Données

L'application est désormais entièrement contrôlable via le fichier Markdown. Voici comment l'utiliser.

## 🛠️ Composants mis en place

### 1. Fichier de Pilotage : `sound_animation_mapping.md`
C'est votre tableau de bord. Vous y associez les sons aux animations.
*   **Colonne "Animation"** : Utilisez le format `prefix_DEBUT_FIN` pour générer automatiquement une nouvelle animation (ex: `duke_2000_2004` ou `vaca_3670_3684`).
*   **Colonne "Loop"** : Déterminez si l'animation doit boucler (`Oui`) ou se jouer une seule fois (`Non`).

### 2. Le Super-Pilote : `auto_build.py`
Ce script fait tout le travail pénible :
*   Il lit votre `.md`.
*   Il cherche les sprites dans `ALL_SPRITES_COLLECTION` et `SPRITE_ENEMY`.
*   Il génère les fichiers `.png` et `.json` nécessaires.
*   Il met à jour le mapping interne de l'application (`sound_mapping.json`).

### 3. Application Android (MainActivity.kt)
*   **Source Unique** : La carte de son (`SoundCard`) n'utilise plus d'icônes séparées. Elle affiche automatiquement la **Frame 0** (la première image) de l'animation configurée comme image statique.
*   **Réactivité** : L'animation se lance au clic sur la même source visuelle, garantissant une cohérence parfaite.
*   **Mapping Dynamique** : L'app charge vos réglages au démarrage.

## 🚀 Mode d'emploi
1.  Modifiez le fichier `sound_animation_mapping.md`.
2.  Dans votre terminal, lancez : `python auto_build.py`.
3.  Lancez l'application pour voir le résultat.

> [!TIP]
> J'ai déjà configuré 3 exemples fonctionnels dans le fichier pour vous montrer : **Shake it baby**, **Piece of cake** et **Your going to die human**.
