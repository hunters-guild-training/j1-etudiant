import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;

/**
 * Le Tresor royal. Se lance avec : java Tresor.java
 *
 * Regler son comportement :  POST /mode/normal | lent | perdu | double | tardif
 * Voir ce qui a ete paye  :  GET /journal
 */
public class Tresor {
    static volatile String mode = "normal";
    static final List<String> journal = new CopyOnWriteArrayList<>();
    static final Set<String> dejaVus = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) throws IOException {
        var serveur = HttpServer.create(new InetSocketAddress("127.0.0.1", 8090), 0);
        serveur.setExecutor(Executors.newCachedThreadPool());

        serveur.createContext("/mode/", x -> {
            mode = x.getRequestURI().getPath().substring("/mode/".length());
            repondre(x, 200, "mode=" + mode);
        });
        serveur.createContext("/journal", x -> repondre(x, 200, String.join("\n", journal)));
        serveur.createContext("/paiements", Tresor::paiement);

        serveur.start();
        System.out.println("Tresor sur http://localhost:8090 (mode " + mode + ")");
    }

    static void paiement(HttpExchange x) throws IOException {
        var corps = new String(x.getRequestBody().readAllBytes());
        var cle = x.getRequestHeaders().getFirst("Idempotency-Key");
        var rappel = x.getRequestHeaders().getFirst("Callback-Url");

        if (mode.equals("lent")) pause(8000);

        boolean premiere = cle == null || dejaVus.add(cle);
        if (premiere) journal.add("PAYE " + corps + " cle=" + cle);
        System.out.println((premiere ? "PAYE " : "DEJA PAYE ") + corps + " cle=" + cle);

        // "perdu" : le paiement est fait, mais la reponse ne part jamais (la premiere fois)
        if (mode.equals("perdu") && premiere) {
            x.close();
            return;
        }

        if (rappel != null) {
            repondre(x, 202, "recu");
            int delai = mode.equals("tardif") ? 15000 : 1000;
            int fois = mode.equals("double") ? 2 : 1;
            CompletableFuture.runAsync(() -> {
                pause(delai);
                for (int i = 0; i < fois; i++) notifier(rappel, corps);
            });
            return;
        }
        repondre(x, 201, "paye");
    }

    static void notifier(String url, String corps) {
        try {
            var requete = HttpRequest.newBuilder(URI.create(url))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(corps)).build();
            var reponse = HttpClient.newHttpClient().send(requete, HttpResponse.BodyHandlers.discarding());
            System.out.println("RAPPEL " + reponse.statusCode());
        } catch (Exception e) {
            System.out.println("RAPPEL PERDU (" + e.getClass().getSimpleName() + ")");
        }
    }

    static void repondre(HttpExchange x, int code, String texte) throws IOException {
        var octets = texte.getBytes();
        x.sendResponseHeaders(code, octets.length);
        x.getResponseBody().write(octets);
        x.close();
    }

    static void pause(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
