# Fabrique abstraite (*Abstract Factory*)

> **Catégorie ([TD5.pdf](./TD5.pdf), § 3.1–3.2) :** Modèle de conception de **Création** (*de construction*). Il définit la manière dont les classes et les objets sont instanciés et configurés dans une application.

---

## 1. Problème à résoudre

Dans une application orientée objet, on a souvent besoin d'**établir et d'exécuter un ensemble de méthodes cohérentes en fonction d'une condition prédéfinie** au démarrage ou selon le contexte d'exécution (par exemple : le système d'exploitation détecté, un thème visuel clair/sombre, ou un environnement de configuration).

Sans modèle de conception adapté, le programme teste cette condition partout où il doit créer des objets (`if / else` ou `switch` répétés dans tout le code). Cela entraîne trois difficultés :
1. **Duplication et lourdeur :** la condition initiale est dispersée dans toute l'application.
2. **Risque d'incohérence :** on peut mélanger par erreur des éléments qui ne correspondent pas à la même condition.
3. **Rigidité :** ajouter un nouveau cas oblige à parcourir et modifier de nombreuses classes existantes.

La **Fabrique abstraite** résout ce problème en testant la condition **une seule fois** pour sélectionner la fabrique adaptée, qui se charge ensuite de fournir tout l'ensemble des méthodes et objets cohérents entre eux.

---

## 2. Principe et piste de solution

Le fonctionnement de ce modèle s'appuie sur deux mécanismes centraux de la Programmation Orientée Objet (POO) :

* **L'utilisation d'interfaces (contrat commun) :** le code principal ne manipule pas directement les classes concrètes, mais passe par des interfaces qui définissent *quelles* méthodes sont disponibles, sans dépendre de *comment* elles sont implémentées.
* **Le polymorphisme (hypothèse simplificatrice) :** une fois la fabrique choisie selon la condition de départ, toute la suite du programme appelle exactement les mêmes méthodes sur l'interface. À l'exécution, Java exécute automatiquement la bonne version concrète grâce à la redéfinition des méthodes (`@Override`).

### Illustration simple
Supposons qu'une application affiche des composants graphiques selon une condition initiale (`theme = "Sombre"` ou `theme = "Clair"`) :
1. Au lancement, une seule condition instancie soit `FabriqueSombre`, soit `FabriqueClaire` (qui implémentent toutes deux l'interface `FabriqueTheme`).
2. Le reste de l'application appelle uniquement `fabrique.creerBouton()` et `fabrique.creerMenu()`, sans jamais avoir à re-tester le thème actif.

---

## 3. Schéma générique du Design Pattern (UML)

```mermaid
classDiagram
    class AbstractFactory {
        <<interface>>
        +creerElementA() ElementA
        +creerElementB() ElementB
    }
    class ElementA {
        <<interface>>
        +action()
    }

    Client --> AbstractFactory
    Client --> ElementA
    AbstractFactory <|.. FabriqueCas1
    AbstractFactory <|.. FabriqueCas2
    ElementA <|.. ElementACas1
    ElementA <|.. ElementACas2
    FabriqueCas1 ..> ElementACas1 : instancie
    FabriqueCas2 ..> ElementACas2 : instancie
```

ElementB fonctionne exactement comme ElementA, on ne l'a pas dessiné pour garder le schéma lisible.

---

## 4. Notre exemple en Java

On a codé notre propre exemple dans le dossier [src/main/java/fr/timeoms](./src/main/java/fr/timeoms). Le thème : une interface graphique qui doit s'adapter au système d'exploitation (Windows, Mac ou Linux).

Ce que ça donne par rapport au schéma au-dessus :

- **Fabrique abstraite** : [IOsFactory](./src/main/java/fr/timeoms/Factory/IOsFactory.java), avec `createWindow()` et `createButton()`
- **Fabriques concrètes** : `WOsFactory` (Windows), `MOsFactory` (Mac) et `LOsFactory` (Linux)
- **Produits abstraits** : [IWindow](./src/main/java/fr/timeoms/Window/IWindow.java) et [IButton](./src/main/java/fr/timeoms/Button/IButton.java)
- **Produits concrets** : `WWindow`, `MWindow`, `LWindow` et `WButton`, `MButton`, `LButton`
- **Client** : [Main](./src/main/java/fr/timeoms/Main.java)

Dans `Main`, on demande l'OS à l'utilisateur (W pour Windows, M pour Mac, n'importe quoi d'autre pour Linux). Le `switch` est le seul endroit du programme où on teste l'OS. Après, on appelle juste `factory.createWindow()` et `factory.createButton()` sans savoir quelle fabrique a été choisie, c'est le polymorphisme qui s'occupe du reste.

On a donc 3 familles et 2 produits par famille, ce qui couvre ce que demande le TD.

### Ce qui manque encore dans notre exemple

- La fenêtre et le bouton sont créés chacun de leur côté et ne travaillent pas ensemble. On ne voit donc pas vraiment pourquoi ils doivent être de la même famille. Une méthode comme `window.addButton(button)` le montrerait mieux.
- Le choix de la fabrique et son utilisation sont mélangés dans `Main`. Ce serait plus propre d'avoir une classe `Application` qui reçoit la fabrique dans son constructeur, comme dans l'exemple Java de Refactoring.Guru.
- Si on tape une mauvaise lettre, on tombe sur Linux sans aucun message (cas `default` du `switch`).
- On n'a pas encore testé dans le code l'ajout d'un 3e produit (voir la partie 6).
- `Main` utilise `static void main()` sans paramètre, il faut donc Java 25 pour le lancer (c'est la version mise dans le `pom.xml`).

---

## 5. Synthèse de la Séance Aller (Groupe)

| Point d'analyse (TD5, § 4.1) | Bilan du groupe |
| :--- | :--- |
| **Connaissances mobilisées** | POO, UML, architecture et structure d'application, classes, interfaces, implémentation. |
| **Niveau estimé du groupe** | Bon (*Good*). |
| **Hypothèse simplificatrice** | Le fonctionnement repose sur le **polymorphisme**. |
| **Piste de solution retenue** | Structurer la création via des **interfaces**. |

---

## 6. TODO — Choses à étudier et à ajouter par le groupe

### Notions techniques à (ré)apprendre
- [ ] **Classes et Interfaces :** bien maîtriser la différence entre contrat abstrait (`interface`) et classe d'implémentation (`implements`).
- [ ] **Redéfinition (`@Override`) :** revoir les règles de signature et les vérifications faites par le compilateur Java.
- [ ] **Polymorphisme :** comprendre comment l'appel sur une interface déclenche dynamiquement la méthode de l'objet concret à l'exécution.
- [ ] **Diagrammes de classes UML :** vérifier les flèches d'implémentation (`<|..`), d'association (`-->`) et d'instanciation/dépendance (`..>`).

### Contenu à rédiger vous-mêmes pour finaliser le Wiki (TD5, § 1.1, 2.1 & 2.2)
- [ ] **Développer la notion de « famille d'objets » :** expliquer pourquoi une fabrique abstraite regroupe *plusieurs* créations liées (`creerElementA()`, `creerElementB()`, etc.) qui doivent rester compatibles entre elles.
- [ ] **Concevoir votre propre exemple Java complet :** choisir un thème parlant (ex. : meubles *Moderne/Victorien*, interface *Windows/Mac*, monde de jeu *Feu/Glace*) avec au moins **2 familles** et **2 produits par famille**, puis adapter le schéma UML.
- [ ] **Identifier les cas d'utilisation :** lister quand choisir *Abstract Factory* dans un projet réel.
- [ ] **Analyser les avantages et inconvénients :** tester dans votre code l'ajout d'une 3e famille (facile) vs l'ajout d'un 3e produit dans `AbstractFactory` (impact sur toutes les fabriques).
- [ ] **Citer vos sources finales** dans la section 7 ci-dessous (obligatoire selon le TD5 § 2.1).
- [ ] **Préparer la présentation orale (10 min max)** accessible à toute la classe.

---

## 7. Sources et liens utiles pour vos recherches

### Ouvrages de référence conseillés dans le TD5 (§ 2.3)
* Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides — *Design Patterns, Catalogue des modèles de conception réutilisables* (GoF).
* Éric Freeman, Elisabeth Freeman — *Design Patterns, tête la première*.

### Documentation en ligne à consulter
* **Comprendre le pattern et voir des exemples :**
  * [Refactoring.Guru — Fabrique abstraite (cours illustré en français)](https://refactoring.guru/fr/design-patterns/abstract-factory)
  * [Refactoring.Guru — Exemple complet en Java](https://refactoring.guru/fr/design-patterns/abstract-factory/java/example)
  * [Wikipédia — Fabrique abstraite](https://fr.wikipedia.org/wiki/Fabrique_abstraite)
* **Réviser les notions Java identifiées par le groupe :**
  * [Oracle Java Tutorials — Defining an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/createinterface.html)
  * [Oracle Java Tutorials — Overriding and Hiding Methods (`@Override`)](https://docs.oracle.com/javase/tutorial/java/IandI/override.html)
  * [Oracle Java Tutorials — Polymorphism](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)
