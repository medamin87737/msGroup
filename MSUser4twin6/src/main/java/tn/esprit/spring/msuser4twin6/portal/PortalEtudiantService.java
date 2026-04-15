package tn.esprit.spring.msuser4twin6.portal;

import com.fasterxml.jackson.databind.JsonNode;
import feign.FeignException;
import org.springframework.stereotype.Service;
import tn.esprit.spring.msuser4twin6.feign.ClasseFeignClient;
import tn.esprit.spring.msuser4twin6.feign.EnseignantFeignClient;
import tn.esprit.spring.msuser4twin6.feign.MatiereFeignClient;
import tn.esprit.spring.msuser4twin6.feign.NotesFeignClient;
import tn.esprit.spring.msuser4twin6.feign.SalleFeignClient;
import tn.esprit.spring.msuser4twin6.feign.dto.RefDto;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class PortalEtudiantService {

    private static final String HINT_LISTES_METIER =
            "Les entités métier (classe, salle, enseignant) ne sont pas encore liées à l'étudiant dans les MS existants ; "
                    + "liste complète renvoyée. À affiner avec modèle de données ou claims Keycloak.";

    private final NotesFeignClient notesFeignClient;
    private final MatiereFeignClient matiereFeignClient;
    private final ClasseFeignClient classeFeignClient;
    private final SalleFeignClient salleFeignClient;
    private final EnseignantFeignClient enseignantFeignClient;

    public PortalEtudiantService(
            NotesFeignClient notesFeignClient,
            MatiereFeignClient matiereFeignClient,
            ClasseFeignClient classeFeignClient,
            SalleFeignClient salleFeignClient,
            EnseignantFeignClient enseignantFeignClient) {
        this.notesFeignClient = notesFeignClient;
        this.matiereFeignClient = matiereFeignClient;
        this.classeFeignClient = classeFeignClient;
        this.salleFeignClient = salleFeignClient;
        this.enseignantFeignClient = enseignantFeignClient;
    }

    public PortalViewResponse<JsonNode> mesNotes(Long etudiantId) {
        JsonNode data = notesFeignClient.notesPourEtudiant(etudiantId);
        return new PortalViewResponse<>(
                "ETUDIANT",
                etudiantId,
                "MS_NOTES_INSCRIPTIONS_ET_NOTES",
                "Données issues de GET /notes/etudiants/{id} sur MSNotes4twin6.",
                data);
    }

    public PortalViewResponse<List<RefDto>> mesMatieres(Long etudiantId) {
        JsonNode arr = notesFeignClient.notesPourEtudiant(etudiantId);
        Set<Long> ids = new LinkedHashSet<>();
        if (arr != null && arr.isArray()) {
            for (JsonNode el : arr) {
                if (el.hasNonNull("matiereId")) {
                    ids.add(el.get("matiereId").asLong());
                }
            }
        }
        List<RefDto> out = new ArrayList<>();
        for (Long mid : ids) {
            try {
                out.add(matiereFeignClient.getById(mid));
            } catch (FeignException.NotFound ignored) {
                // matière supprimée côté métier
            }
        }
        return new PortalViewResponse<>(
                "ETUDIANT",
                etudiantId,
                "MATIERES_DEDUITES_INSCRIPTIONS_NOTES",
                "Matières déduites des inscriptions MSNotes pour cet étudiant.",
                out);
    }

    public PortalViewResponse<List<RefDto>> mesClasses(Long etudiantId) {
        return new PortalViewResponse<>(
                "ETUDIANT",
                etudiantId,
                "LISTE_COMPLETE_MS_CLASSE",
                HINT_LISTES_METIER,
                classeFeignClient.getAll());
    }

    public PortalViewResponse<List<RefDto>> mesSalles(Long etudiantId) {
        return new PortalViewResponse<>(
                "ETUDIANT",
                etudiantId,
                "LISTE_COMPLETE_MS_SALLE",
                HINT_LISTES_METIER,
                salleFeignClient.getAll());
    }

    public PortalViewResponse<List<RefDto>> mesEnseignants(Long etudiantId) {
        return new PortalViewResponse<>(
                "ETUDIANT",
                etudiantId,
                "LISTE_COMPLETE_MS_ENSEIGNANT",
                HINT_LISTES_METIER,
                enseignantFeignClient.getAll());
    }
}
