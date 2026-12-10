# Fabrique abstraite (*Abstract Factory*)

> **Catégorie ([TD5.pdf](./TD5.pdf), § 3.1–3.2) :** Modèle de conception de **Création** (*de construction*). Il définit la manière dont les classes et les objets sont instanciés et configurés dans une application.

---

## 1. Problème à résoudre

Dans une application orientée objet, on a souvent besoin d'**établir et d'exécuter un ensemble de méthodes cohérentes en fonction d'une condition prédéfinie** au démarrage ou selon le contexte d'exécution (par exemple : le système d'exploitation détecté, un thème visuel clair/sombre, ou un environnement de configuration).

Sans modèle de conception adapté, le programme teste cette condition partout où il doit créer des objets (`if / else` ou `switch` répétés dans tout le code). Cela entraîne trois difficultés :
1. **Duplication et lourdeur :** la condition initiale est dispersée dans toute l'application.
2. **Risque d'incohérence :** on peut mélanger par erreur des éléments qui ne correspondent pas à la même condition.
3. **Rigidité :** ajouter un nouveau cas oblige à parcourir et modifier de nombreuses classes existantes.

La **Fabrique abstraite** règle ça : on teste la condition **une seule fois** pour choisir la bonne fabrique, et c'est ensuite elle qui crée tous les objets dont on a besoin, en étant sûr qu'ils vont ensemble.

---

## 2. Principe et piste de solution

Le fonctionnement de ce modèle s'appuie sur deux mécanismes centraux de la Programmation Orientée Objet (POO) :

* **L'utilisation d'interfaces (contrat commun) :** le code principal ne manipule pas directement les classes concrètes, mais passe par des interfaces qui définissent *quelles* méthodes sont disponibles, sans dépendre de *comment* elles sont implémentées.
* **Le polymorphisme (hypothèse simplificatrice) :** une fois la fabrique choisie selon la condition de départ, toute la suite du programme appelle exactement les mêmes méthodes sur l'interface. À l'exécution, Java exécute automatiquement la bonne version concrète grâce à la redéfinition des méthodes (`@Override`).

### Illustration simple
Supposons qu'une application affiche des composants graphiques selon une condition initiale (`theme = "Sombre"` ou `theme = "Clair"`) :
1. Au lancement, une seule condition instancie soit `FabriqueSombre`, soit `FabriqueClaire` (qui implémentent toutes deux l'interface `FabriqueTheme`).
2. Le reste de l'application appelle uniquement `fabrique.creerBouton()` et `fabrique.creerMenu()`, sans jamais avoir à re-tester le thème actif.

### La notion de « famille d'objets »
Une fabrique abstraite ne crée pas un seul objet mais tout un groupe d'objets qui vont ensemble : c'est ce qu'on appelle une famille. Avec le thème du dessus, la famille « Sombre » c'est un bouton sombre et un menu sombre, la famille « Claire » un bouton clair et un menu clair.

Les objets d'une même famille sont faits pour fonctionner ensemble. Si tout passe par la même fabrique, on ne peut pas se retrouver avec un bouton clair dans un menu sombre. C'est pour ça que l'interface de la fabrique déclare plusieurs méthodes de création et pas une seule : chaque fabrique concrète doit fournir **toute** la famille.

Refactoring.Guru prend l'exemple d'un magasin de meubles (chaise, canapé, table basse) en style Moderne, Victorien ou Art déco. Le client veut une chaise et un canapé du même style, pas un mélange des deux.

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

### Comment on lit ce schéma
- `AbstractFactory` est une interface : elle dit juste quelles méthodes de création existent (`creerElementA()`, `creerElementB()`), mais pas comment elles marchent.
- `FabriqueCas1` et `FabriqueCas2` implémentent cette interface (flèche en pointillés avec un triangle au bout). Il y a une fabrique par condition de départ, par exemple une pour Windows et une pour Mac.
- `ElementA` est aussi une interface, et `ElementACas1` et `ElementACas2` en sont les versions concrètes.
- La flèche « instancie » montre que chaque fabrique crée seulement les éléments de sa famille : `FabriqueCas1` ne fabrique que des `ElementACas1`, jamais des `ElementACas2`.
- Le `Client` n'est relié qu'aux interfaces (flèches pleines). Il ne connaît jamais les classes concrètes, et c'est justement ça l'intérêt du pattern : on peut changer de famille sans toucher au client.

Dans notre exemple Java (partie 4), `AbstractFactory` c'est `IOsFactory`, `FabriqueCas1` et `FabriqueCas2` ce sont `WOsFactory`, `MOsFactory` et `LOsFactory`, `ElementA` c'est `IWindow` (et `ElementB` c'est `IButton`), et le `Client` c'est `Main`.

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

## 5. Quand utiliser la Fabrique abstraite ?

En lisant les sources, on a retenu ces cas :

- Quand le programme doit marcher avec plusieurs variantes d'un même ensemble d'objets, sans que le reste du code dépende de la variante choisie. L'exemple classique, c'est une appli qui tourne sur Windows, Mac et Linux, ou qui a un thème clair et un thème sombre.
- Quand on sait qu'on va sûrement ajouter d'autres variantes plus tard (un 4e OS, un nouveau thème...).
- Quand on veut être sûr que les objets créés vont bien ensemble, sans mélange entre familles.
- Quand une classe se retrouve avec plein de méthodes de création qui n'ont pas grand-chose à voir avec son vrai rôle. On peut alors sortir ces créations dans une fabrique à part.

Wikipédia donne aussi l'exemple d'un `DocumentCreator` qui crée des lettres et des CV, avec une version *fancy* et une version *modern* : tous les documents créés ont le même style.

### Liens avec d'autres patterns
- **Singleton** : on n'a besoin que d'une seule fabrique par famille, donc elle est souvent codée en Singleton.
- **Fabrique (*Factory Method*)** : chaque méthode `createXxx()` d'une fabrique abstraite est en fait une méthode de fabrique.
- **Façade** (notre 2e pattern) : une fabrique abstraite peut remplacer une façade quand on veut seulement cacher au client la façon dont les objets d'un sous-système sont créés.

---

## 6. Avantages et inconvénients

### Avantages
- **Cohérence** : tout ce qui sort d'une même fabrique appartient à la même famille, donc pas de mélange possible.
- **Le client ne connaît que des interfaces** : `Main` ne sait pas s'il manipule un `WButton` ou un `LButton`. On peut changer de famille sans toucher au reste du code.
- **Toute la création est au même endroit** (principe de responsabilité unique) : si on doit changer la façon de créer un bouton Mac, on sait où aller.
- **Ajouter une famille est facile** (principe ouvert/fermé) : pour ajouter Android par exemple, on crée `AOsFactory`, `AWindow` et `AButton`, puis on rajoute un cas dans le `switch`. Les classes qui existent déjà ne bougent pas.

### Inconvénients
- **Beaucoup de classes** : avec 3 familles et 2 produits, on a déjà 12 fichiers rien que pour le pattern (4 interfaces et 8 classes). Pour un petit besoin, c'est lourd.
- **Ajouter un produit est pénible** : si on veut une case à cocher `ICheckbox`, il faut ajouter `createCheckbox()` dans `IOsFactory`, donc modifier les 3 fabriques concrètes, en plus de créer les 3 cases à cocher. Toutes les familles doivent suivre.

En gros : ajouter une famille c'est simple, ajouter un produit c'est là que ça coince.

---

## 7. Synthèse de la Séance Aller (Groupe)

- **Connaissances mobilisées** : POO, UML, architecture et structure d'application, classes, interfaces, implémentation.
- **Niveau estimé du groupe** : Bon (*Good*).
- **Hypothèse simplificatrice** : le fonctionnement repose sur le **polymorphisme**.
- **Piste de solution retenue** : structurer la création via des **interfaces**.

Ce qu'on a dû revoir après la séance (TD5, § 4.1, étape 5) :
- la différence entre une `interface` et une classe qui l'implémente (`implements`) ;
- la redéfinition de méthode avec `@Override` ;
- le polymorphisme : l'appel sur l'interface lance la méthode de l'objet concret au moment de l'exécution ;
- les flèches des diagrammes de classes UML (implémentation, association et dépendance).

---

## Sources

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

### Mise en forme du wiki
* [Markdown Guide — Basic Syntax](https://www.markdownguide.org/basic-syntax/) : la syntaxe Markdown de base qu'on a utilisée pour écrire ce wiki
* [Mermaid — Class diagrams](https://mermaid.js.org/syntax/classDiagram.html) : pour le schéma UML de la partie 3

---

## Utilisation de l'IA

On a utilisé l'IA pour ce wiki, voici comment on s'y est pris :

1. **Première synthèse par IA** : à partir des notes qu'on avait prises pendant la séance aller, on a fait rédiger une première version du wiki entièrement par une IA (Google Antigravity, avec le modèle Gemini Neon). On lui a aussi demandé une partie Sources pour compléter ce qui manquait dans nos notes.
2. **Reprise à la main** : on a ensuite repris cette synthèse. On a lu les documents proposés par l'IA (Refactoring.Guru, Wikipédia, les tutoriels Oracle) pour vérifier ce qu'elle avait écrit et surtout le comprendre.
3. **Simplification** : on a réécrit avec nos mots ce qui était trop compliqué, enlevé le code générique pour parler de notre propre exemple, et complété les parties qui manquaient (famille d'objets, cas d'utilisation, avantages et inconvénients).
4. **Diagramme UML** : le diagramme de la partie 3 a été généré par l'IA et on l'a gardé tel quel (on l'a seulement allégé). Pour montrer qu'on l'avait bien compris, on a ajouté en dessous une explication écrite avec nos mots.

On peut voir ces étapes dans l'historique Git du projet.
