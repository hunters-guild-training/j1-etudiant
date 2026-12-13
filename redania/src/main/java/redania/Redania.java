package redania;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

/**
 * Le client de Redania. Il ne connait que le contrat de l'API de la guilde :
 * il ne partage aucune classe avec elle.
 */
public class Redania {

    // Ce dont Redania a besoin d'une quete
    public record Quete(Long id, String title, String status, String hunterType, Map<String, Lien> _links) {}

    // Un lien proposé par la guilde (bloc 6)
    public record Lien(String href) {}

    // La guilde tourne sur le port 8080. L'authentification est deja configuree.
    static final RestClient GUILDE = RestClient.builder()
            .baseUrl("http://localhost:8080")
            .defaultHeaders(h -> h.setBasicAuth("userA", "pass"))
            .build();

    public static void main(String[] args) {
        List<Quete> disponibles = listerLesQuetes();
        System.out.println("Quetes disponibles : " + disponibles);
        if (disponibles.isEmpty()) {
            System.out.println("Rien a faire : completez d'abord listerLesQuetes().");
            return;
        }

        Quete choisie = disponibles.get(0);
        affecter(choisie.id(), 1L);
        affecter(choisie.id(), 1L); // le chasseur est maintenant occupe

        terminerSiPossible(choisie.id());
    }

    static List<Quete> listerLesQuetes() {
        return List.of();
    }

    static void affecter(Long queteId, Long chasseurId) {
    }

    // lisez la quête (GET /api/quests/{id}), regardez ses liens (_links).
    // S'il y a un lien « complete », suivez son href avec un PATCH. Sinon, affichez qu'il n'y a rien à terminer.
    static void terminerSiPossible(Long queteId) {
    }
}
