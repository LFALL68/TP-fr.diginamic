# TP-fr.diginamic
TP – AUTO-FORMATION
# approche-objet

Projet Java réalisé dans le cadre de la formation, illustrant les concepts fondamentaux de la programmation orientée objet : encapsulation, héritage, abstraction, interfaces, polymorphisme, manipulation de chaînes et de dates.

## Prérequis

- JDK 17 ou supérieur
- IntelliJ IDEA (ou tout autre IDE Java)

## Structure du projet

```
approche-objet/
├── src/
│   ├── fr/diginamic/operations/
│   │   ├── Operations.java
│   │   └── CalculMoyenne.java
│   │
│   ├── fr/diginamic/entites/
│   │   ├── Theatre.java
│   │   └── Salarie.java
│   │
│   ├── fr/diginamic/essais/
│   │   ├── TestOperations.java
│   │   ├── TestMoyenne.java
│   │   └── TestTheatre.java
│   │
│   ├── fr/diginamic/chaines/
│   │   └── ManipulationChaine.java
│   │
│   ├── fr/diginamic/maison/
│   │   ├── Piece.java
│   │   ├── Chambre.java
│   │   ├── Cuisine.java
│   │   ├── Salon.java
│   │   ├── SalleDeBain.java
│   │   ├── WC.java
│   │   └── Maison.java
│   │
│   └── fr/diginamic/combat/
│       ├── Aleatoire.java
│       ├── Potion.java
│       ├── PotionSoin.java
│       ├── PotionAttaqueMineure.java
│       ├── PotionAttaqueMajeure.java
│       ├── Creature.java
│       ├── Loup.java
│       ├── Gobelin.java
│       ├── Troll.java
│       ├── Bestiaire.java
│       ├── Personnage.java
│       ├── Combat.java
│       └── TestCombat.java
│
└── README.md
```

## Exercices

### 1. Operations

**Package :** `fr.diginamic.operations` · **Test :** `fr.diginamic.essais.TestOperations`

Classe utilitaire `Operations` avec une méthode statique `calcul(double a, double b, char operateur)` qui effectue une addition, soustraction, multiplication ou division selon l'opérateur passé en paramètre (`+`, `-`, `*`, `/`).

### 2. CalculMoyenne

**Package :** `fr.diginamic.operations` · **Test :** `fr.diginamic.essais.TestMoyenne`

Classe utilitaire `CalculMoyenne` qui stocke des valeurs `double` dans un tableau dynamique (réagrandi manuellement à chaque ajout via `ajout(double)`) et calcule leur moyenne via `calcul()`.

### 3. Theatre

**Package :** `fr.diginamic.entites` · **Test :** `fr.diginamic.essais.TestTheatre`

Modélise un théâtre avec une capacité maximale. La méthode `inscrire(int nombreClients, double prixPlace)` inscrit les clients et calcule la recette, en gérant le cas où la demande dépasse la capacité restante : le théâtre se remplit jusqu'à sa capacité max et refuse uniquement les personnes en surplus.

### 4. ManipulationChaine

**Package :** `fr.diginamic.chaines` (classe `Salarie` dans `fr.diginamic.entites`)

Découverte des méthodes principales de la classe `String` (`charAt`, `length`, `indexOf`, `substring`, `toUpperCase`, `toLowerCase`, `split`, `replace`) à partir d'une chaîne au format CSV (`"Durand;Marcel;2 523.5"`), puis construction d'un objet `Salarie` à partir des données extraites.

### 5. Immobilier

**Package :** `fr.diginamic.maison`

Modélisation d'une maison composée de pièces (`Piece`, classe abstraite) de différents types (`Chambre`, `Cuisine`, `Salon`, `SalleDeBain`, `WC`). La classe `Maison` permet d'ajouter des pièces (avec contrôle des valeurs `null` ou négatives), et propose des méthodes de calcul : superficie totale, superficie par étage, superficie et nombre de pièces par type (via réflexion `Class<? extends Piece>`).

### 6. Combat

**Package :** `fr.diginamic.combat` · **Classe exécutable :** `TestCombat`

Mini-jeu de rôle textuel en mode console. Le joueur crée un personnage (force, points de santé, score tirés aléatoirement) équipé de potions, puis affronte des créatures aléatoires (`Loup`, `Gobelin`, `Troll`) au fil de combats tour par tour. Menu interactif : créer le personnage, combattre, consommer une potion, afficher le score, quitter.

Architecture :
- `Potion` (abstraite) → `PotionSoin`, `PotionAttaqueMineure`, `PotionAttaqueMajeure`
- `Creature` (abstraite) → `Loup`, `Gobelin`, `Troll`
- `Bestiaire` : génère une créature aléatoire
- `Combat` : orchestre le déroulement d'un combat entre un `Personnage` et une `Creature`
- `TestCombat` : classe exécutable, gère uniquement le menu et délègue le traitement aux classes métier

## Exécution

Chaque exercice possède sa propre classe exécutable (contenant une méthode `main`), à lancer indépendamment depuis l'IDE :

| Exercice | Classe à exécuter |
|---|---|
| Operations | `fr.diginamic.essais.TestOperations` |
| CalculMoyenne | `fr.diginamic.essais.TestMoyenne` |
| Theatre | `fr.diginamic.essais.TestTheatre` |
| ManipulationChaine | `fr.diginamic.chaines.ManipulationChaine` |
| Immobilier | `fr.diginamic.essais.TestMaison` |
| Combat | `fr.diginamic.combat.TestCombat` |

## Notions abordées

- Encapsulation (attributs privés, getters/setters)
- Constructeurs et surcharge
- Héritage (`extends`) et polymorphisme
- Classes et méthodes abstraites
- Interfaces (`implements`)
- Redéfinition de `toString()`, `equals()`, `hashCode()`
- Manipulation de chaînes de caractères
- Tableaux dynamiques
- Réflexion (`getClass()`, `Class<?>`)
