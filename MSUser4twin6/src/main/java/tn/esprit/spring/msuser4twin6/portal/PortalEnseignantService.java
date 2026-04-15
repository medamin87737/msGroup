package tn.esprit.spring.msuser4twin6.portal;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;
import tn.esprit.spring.msuser4twin6.feign.ClasseFeignClient;
import tn.esprit.spring.msuser4twin6.feign.EtudiantFeignClient;
import tn.esprit.spring.msuser4twin6.feign.MatiereFeignClient;
import tn.esprit.spring.msuser4twin6.feign.NotesFeignClient;
import tn.esprit.spring.msuser4twin6.feign.SalleFeignClient;
import tn.esprit.spring.msuser4twin6.feign.dto.RefDto;

import java.util.List;

@Service
public class PortalEnseignantService {

    private static final String HINT =
            "Pas de lien enseignant–étudiant–matière dans les entités JPA actuelles ; "
                    + "liste complète des ressources métier. À restreindre avec règles métier ou Keycloak.";

    private final EtudiantFeignClient etudiantFeignClient;
    private final ClasseFeignClient classeFeignClient;
    private final SalleFeignClient salleFeignClient;
    private final MatiereFeignClient matiereFeignClient;
    private final NotesFeignClient notesFeignClient;

    public PortalEnseignantService(
            EtudiantFeignClient etudiantFeignClient,
            ClasseFeignClient classeFeignClient,
            SalleFeignClient salleFeignClient,
            MatiereFeignClient matiereFeignClient,
            NotesFeignClient notesFeignClient) {
        this.etudiantFeignClient = etudiantFeignClient;
        this.classeFeignClient = classeFeignClient;
        this.salleFeignClient = salleFeignClient;
        this.matiereFeignClient = matiereFeignClient;
        this.notesFeignClient = notesFeignClient;
    }

    public PortalViewResponse<List<RefDto>> mesEtudiants(Long enseignantId) {
        return new PortalViewResponse<>(
                "ENSEIGNANT",
                enseignantId,
                "LISTE_COMPLETE_MS_ETUDIANT",
                HINT,
                etudiantFeignClient.getAll());
    }

    public PortalViewResponse<List<RefDto>> mesClasses(Long enseignantId) {
        return new PortalViewResponse<>(
                "ENSEIGNANT",
                enseignantId,
                "LISTE_COMPLETE_MS_CLASSE",
                HINT,
                classeFeignClient.getAll());
    }

    public PortalViewResponse<List<RefDto>> mesSalles(Long enseignantId) {
        return new PortalViewResponse<>(
                "ENSEIGNANT",
                enseignantId,
                "LISTE_COMPLETE_MS_SALLE",
                HINT,
                salleFeignClient.getAll());
    }

    public PortalViewResponse<List<RefDto>> mesMatieres(Long enseignantId) {
        return new PortalViewResponse<>(
                "ENSEIGNANT",
                enseignantId,
                "LISTE_COMPLETE_MS_MATIERE",
                HINT,
                matiereFeignClient.getAll());
    }

    /** Consultation des notes d'un étudiant (proxy MSNotes) — pas de contrôle d'accès ici. */
    public PortalViewResponse<JsonNode> notesPourEtudiant(Long enseignantId, Long etudiantId) {
        JsonNode data = notesFeignClient.notesPourEtudiant(etudiantId);
        return new PortalViewResponse<>(
                "ENSEIGNANT",
                enseignantId,
                "MS_NOTES_PROXY",
                "Données de GET /notes/etudiants/{etudiantId}. Sécurisation / filtrage enseignant à ajouter plus tard.",
                data);
    }
}
