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
    direction TB
    class Client {
        -AbstractFactory fabrique
        +executer()
    }
    class AbstractFactory {
        <<interface>>
        +creerElementA() ElementA
        +creerElementB() ElementB
    }
    class FabriqueCas1 {
        +creerElementA() ElementA
        +creerElementB() ElementB
    }
    class FabriqueCas2 {
        +creerElementA() ElementA
        +creerElementB() ElementB
    }
    class ElementA {
        <<interface>>
        +action()
    }
    class ElementACas1 {
        +action()
    }
    class ElementACas2 {
        +action()
    }

    Client --> AbstractFactory : utilise uniquement l'interface
    Client --> ElementA : manipule
    AbstractFactory <|.. FabriqueCas1 : implémente (@Override)
    AbstractFactory <|.. FabriqueCas2 : implémente (@Override)
    ElementA <|.. ElementACas1 : implémente (@Override)
    ElementA <|.. ElementACas2 : implémente (@Override)
    FabriqueCas1 ..> ElementACas1 : instancie
    FabriqueCas2 ..> ElementACas2 : instancie
```

---

## 4. Exemple minimal en Java (squelette générique)

> *Exemple illustrant l'articulation entre condition initiale, `interface`, `@Override` et polymorphisme. À remplacer ou enrichir avec votre propre cas concret pour le rendu final du TD5.*

```java
// 1. Produit abstrait (Interface commune)
public interface ElementA {
    void action();
}

// 2. Produits concrets (Implémentations spécifiques via @Override)
public class ElementACas1 implements ElementA {
    @Override
    public void action() {
        System.out.println("Exécution de ElementA pour le Cas 1");
    }
}

public class ElementACas2 implements ElementA {
    @Override
    public void action() {
        System.out.println("Exécution de ElementA pour le Cas 2");
    }
}

// 3. Fabrique abstraite : déclare l'ensemble des méthodes de création
public interface AbstractFactory {
    ElementA creerElementA();
}

// 4. Fabriques concrètes : une classe par condition
public class FabriqueCas1 implements AbstractFactory {
    @Override
    public ElementA creerElementA() {
        return new ElementACas1();
    }
}

public class FabriqueCas2 implements AbstractFactory {
    @Override
    public ElementA creerElementA() {
        return new ElementACas2();
    }
}

// 5. Client : la condition prédéfinie n'est évaluée qu'une seule fois
public class Main {
    public static void main(String[] args) {
        AbstractFactory fabrique;
        boolean conditionPredefinie = true;

        if (conditionPredefinie) {
            fabrique = new FabriqueCas1();
        } else {
            fabrique = new FabriqueCas2();
        }

        // Polymorphisme : la suite du programme ignore la classe concrète choisie
        ElementA element = fabrique.creerElementA();
        element.action();
    }
}
```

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
