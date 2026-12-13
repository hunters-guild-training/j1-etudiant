# La guilde, jour 1

## Avant de venir

Dans `guilde` et dans `redania` : `./mvnw -q -DskipTests package`
(dependances telechargees une fois). Sous PowerShell : `.\mvnw.cmd -q -DskipTests package`.

## Lancer la guilde

    cd guilde
    ./mvnw spring-boot:run

- API : http://localhost:8080
- Swagger : http://localhost:8080/swagger-ui.html
- Pour modifier des donnees (affecter, terminer), l'API demande une authentification (voir `redania`).

## Lancer le client de Redania

    cd redania
    ./mvnw -q compile exec:java -Dexec.mainClass=redania.Redania

(ou depuis votre IDE : executer `Redania.main`).

## Le Tresor royal (a lancer des le matin, dans un second terminal)

    cd tresor
    java Tresor.java

La guilde l'appelle a chaque quete terminee. Sa console montre ce qui a ete paye.

Les besoins du matin sont dans `docs/besoins-redania.md`.
Les endroits a completer sont marques `A VOUS`, avec le numero du bloc.
Sous PowerShell, remplacer `curl` par `curl.exe`.

## Essayer un paiement (bloc 9)

Avec la guilde et le Tresor lances, dans un troisieme terminal :

    cd outils
    java NouvelleMission.java

Le programme publie une quete, la confie au chasseur 1, puis la termine : c'est ce qui declenche le paiement.
Il affiche le code HTTP et la duree. Il suppose que vous avez deja ecrit la publication d'une quete (bloc 4).

Le détail du bloc 9 (modes du Trésor, délai maximal, reprises) est dans `aides/bloc-9-delai-maximal.md`.
