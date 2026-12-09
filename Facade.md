# Façade

<table align="right" width="320">
  <tr><th colspan="2" align="center">Façade</th></tr>
  <tr><td><b>Type</b></td><td>Patron de conception structurel</td></tr>
  <tr><td><b>Objectif</b></td><td>Offrir une interface simple cachant un ensemble complexe de classes</td></tr>
  <tr><td><b>Participants</b></td><td>Client, Façade, Autre Façade, Sous-Système</td></tr>
  <tr><td><b>Exemple</b></td><td>Java</td></tr>
</table>

## Sommaire

1. [Intention](#intention)
   1. [Définition](#définition)
   2. [Problème](#problème)
2. [Solution](#solution)
   1. [Façades simples](#façades-simples)
   2. [Division en sous-façades](#division-en-sous-façades)
3. [Structure : Diagramme UML](#structure--diagramme-uml)
4. [Exemple en Java (Timéo)](#exemple-en-java-timéo)
5. [Avantages et inconvénients](#avantages-et-inconvénients)
6. [Conclusion : Cas d'utilisation](#conclusion--cas-dutilisation)
7. [Sources](#sources)

---

## Intention

### Définition

Le Design Pattern de Façade est un patron de conception structurelle. Il offre une interface simple cachant un ensemble complexe de classes.

### Problème

Lors de la réalisation d'un programme sophistiqué appelant diverses classes et bibliothèques, on instancie des objets dans un ordre précis selon des dépendances spécifiques entre les classes.

Ainsi, la logique métier devient fortement couplée avec les détails de l'implémentation des classes. Le code devient plus difficile à comprendre et à maintenir.

## Solution

### Façades simples

Le principe d'une Façade est de créer une interface simple qui contrôle toutes les dépendances des classes d'un sous-système complexe.

Ainsi à l'appel d'une méthode simple, la classe Façade instancie tous les objets et exécute des algorithmes complexes que l'utilisateur n'a plus à gérer lui-même.

### Division en sous-façades

Sur un projet informatique conséquent, une seule interface peut ne plus suffire.

Dans ce cas, le Design Pattern de Façade nous permet de décomposer la structure en plusieurs sous-façades. On pourra appeler chacune d'entre elles grâce à une façade principale ne servant plus qu'à gérer l'accès aux autres façades.

> Idéalement, chaque sous-façade d'un système complexe doit représenter un **domaine d'action**.

## Structure : Diagramme UML

```mermaid
classDiagram
    direction LR
    class Client
    class Facade["Façade"] {
        - LiensVersObjetsSousSystème
        - AutreFaçade
        + OpérationSousSystème()
    }
    class AutreFacade["Autre Façade"] {
        ...
        + OpérationSousSystème()
    }
    class SousSysteme["Classe Sous Système"]

    Client --> Facade
    Facade --> AutreFacade
    Facade --> SousSysteme
    AutreFacade --> SousSysteme
```

| | |
|---|---|
| **Client** | Le client passe par la façade et non directement par le sous-système. |
| **Façade** | Elle procure un accès pratique vers les différentes fonctionnalités du sous-système. Elle interprète les requêtes du client et les traduit en appels du sous-système. |
| **Autre Façade** | Une Façade peut faire appel à une autre Façade pour éviter qu'elle ne devienne trop complexe. Elle peut aussi directement être appelée par le client. |
| **Sous-Système** | Il est composé d'une multitude d'objets liés entre eux, ayant chacun leurs spécificités. Les classes du sous-système ne connaissent pas l'existence des interfaces, elles ne font qu'opérer et interagir à l'intérieur de leur propre système. |

## Exemple en Java (Timéo)

Nous allons prendre l'exemple d'allumer un ordinateur. Il faut donc allumer l'alimentation, démarrer le processeur et faire charger l'OS (système d'exploitation). Au lieu de demander au client de faire toutes ces actions nous allons utiliser une façade comme ci-dessous.

### Les classes sous-systèmes

```java
public class Alimentation {
    public void allumer() {
        System.out.println("Alimentation allumée");
    }
}
```

```java
public class Processeur {
    public void demarrer() {
        System.out.println("Processeur démarré");
    }
}
```

```java
public class Systeme {
    public void charger() {
        System.out.println("Système chargé");
    }
}
```

### La classe façade

```java
public class Ordinateur {
    private Alimentation alimentation = new Alimentation();
    private Processeur processeur = new Processeur();
    private Systeme systeme = new Systeme();

    public void demarrer() {
        alimentation.allumer();
        processeur.demarrer();
        systeme.charger();
    }
}
```

Donc c'est la classe `Ordinateur` ci-dessus qui est notre façade. Elle regroupe les actions qui sont nécessaires pour le démarrage de l'ordinateur en une seule méthode.

### Client sans façade / avec façade

<table>
<tr><th>Sans façade</th><th>Avec façade</th></tr>
<tr>
<td>

```java
public class Main {
    public static void main(String[] args) {
        Alimentation alimentation = new Alimentation();
        Processeur processeur = new Processeur();
        Systeme systeme = new Systeme();

        alimentation.allumer();
        processeur.demarrer();
        systeme.charger();
    }
}
```

</td>
<td>

```java
public class Main {
    public static void main(String[] args) {
        Ordinateur ordinateur = new Ordinateur();
        ordinateur.demarrer();
    }
}
```

</td>
</tr>
<tr>
<td>Donc sans façade le client doit connaître toutes les classes et dans quel ordre appeler les méthodes.</td>
<td>Donc le client n'a plus besoin de connaître les différentes étapes du démarrage.</td>
</tr>
</table>

Nous pouvons voir que sans façade le client doit créer les différents objets et appeler leurs méthodes dans le bon ordre. Tandis qu'avec la façade appelée `Ordinateur`, il suffit d'appeler la méthode `demarrer()`, qui s'occupe elle de réaliser toutes les étapes. Cela permet donc de simplifier le code du client.

## Avantages et inconvénients

### Avantages

Cela simplifie l'utilisation, le client appelle une seule méthode et n'a pas besoin de comprendre tout le sous-système. Cela simplifie aussi le couplage, le client n'a besoin que de la façade et pas de tout le code qui peut être modifié et remplacé.

La logique métier est séparée des détails d'implémentation, ce qui rend le code plus clair. C'est important pour de gros projets structurés par domaine d'action. La façade n'empêche également pas d'utiliser directement le sous-système si besoin.

### Inconvénients

La façade présente un risque de « god object » : une façade mal conçue peut finir par être liée à toutes les classes de l'application et devenir trop lourde, les sous-façades limitent ce problème.

Une interface trop simplifiée peut aussi masquer des options avancées du sous-système. Le client qui en a besoin doit utiliser directement les classes du sous-système, et perd ainsi l'intérêt de la façade.

La façade ajoute également une couche supplémentaire au projet, il est important de définir s'il est nécessaire d'en utiliser une ou pas.

## Conclusion : Cas d'utilisation

Le Design Pattern de la Façade est très utile lorsqu'un client doit manipuler un ensemble complexe de classes alors qu'il n'a besoin que d'une partie de leurs fonctionnalités. Voici les principaux cas d'utilisation :

- **Simplifier l'utilisation d'une bibliothèque** : la façade expose donc seulement les méthodes dont l'application a besoin.
- **Structurer un système en couches** : chaque couche (accès aux données, logique, présentation) communique avec les autres grâce à la façade, ce qui peut permettre de réduire les dépendances.
- **Regrouper un processus en plusieurs étapes**
- **Isoler du code ancien** : une façade peut permettre de cacher du code ancien avec une interface propre au-dessus de code difficile à modifier.

## Utilisation de l'IA
L'IA a seulement été utilisé pour intégrer le schéma de l'exemple dans le markdown.

## Sources

- https://refactoring.guru/fr/design-patterns/facade
- https://en.wikipedia.org/wiki/Facade_pattern
- https://www.ionos.com/digitalguide/websites/web-development/whats-the-facade-pattern/
