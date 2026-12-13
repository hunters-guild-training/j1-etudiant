# Bloc 9 : le Trésor ne répond plus

Objectif : que la guilde ne reste pas bloquée, et ne paie jamais deux fois, quand le Trésor est lent ou muet.
Vous travaillez dans `TresorClient` (`A VOUS`, bloc 9).

## 1. Le Trésor et ses modes

Le Trésor tourne (`java Tresor.java`, dans le dossier `tresor`). Pour changer son comportement :

| Action | Commande |
|---|---|
| Comportement normal | `curl.exe -X POST localhost:8090/mode/normal` |
| Il répond après 8 secondes | `curl.exe -X POST localhost:8090/mode/lent` |
| Il paie, mais sa réponse se perd | `curl.exe -X POST localhost:8090/mode/perdu` |
| Voir ce qu'il a payé | `curl.exe localhost:8090/journal` (et sa console) |

Un mode ne se voit qu'au paiement suivant. Pensez à revenir à `normal` quand vous avez fini.

## 2. Déclencher un paiement sans Swagger

Avec la guilde et le Trésor lancés, depuis le dossier `outils` :

    java NouvelleMission.java

Le programme publie une quête, la confie au chasseur 1 et la termine. Il affiche le code HTTP et la durée.
Relancez la guilde après chaque modification de `TresorClient`.

## 3. Un délai maximal

Dans `TresorClient`, à la place de `RestClient.create(url)` :

```java
var factory = new JdkClientHttpRequestFactory(HttpClient.newBuilder()
        .version(HttpClient.Version.HTTP_1_1)
        .connectTimeout(Duration.ofSeconds(1)).build());
factory.setReadTimeout(Duration.ofSeconds(2));
this.tresor = RestClient.builder().requestFactory(factory).baseUrl(url).build();
```

Imports : `java.net.http.HttpClient`, `java.time.Duration`,
`org.springframework.http.client.JdkClientHttpRequestFactory`.

Essayez en mode `lent` : que voit la guilde, et que dit le journal du Trésor ?

## 4. Réessayer

Un échec ne dit pas si le Trésor a payé. On réessaie donc, mais pas n'importe comment.
Trois essais, puis on abandonne :

```java
for (int essai = 1; essai <= 3; essai++) {
    try {
        // votre appel au Trésor
        return;
    } catch (RestClientException e) {
        // que faire ?
    }
}
// que faire après trois échecs ?
```

`RestClientException` couvre le délai dépassé, la connexion refusée et les erreurs HTTP.

Questions à vous poser avant d'écrire :

- Si le Trésor a déjà payé au premier essai, que se passe-t-il au deuxième ?
- Le Trésor lit l'en-tête `Idempotency-Key`. Que doit-il y avoir dedans pour qu'il reconnaisse « la même demande » ?
- Testez en mode `perdu`, puis regardez le journal : combien de lignes `PAYE` ?
