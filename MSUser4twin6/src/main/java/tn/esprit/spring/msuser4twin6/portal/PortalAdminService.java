package tn.esprit.spring.msuser4twin6.portal;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;
import tn.esprit.spring.msuser4twin6.feign.ClasseFeignClient;
import tn.esprit.spring.msuser4twin6.feign.EnseignantFeignClient;
import tn.esprit.spring.msuser4twin6.feign.EtudiantFeignClient;
import tn.esprit.spring.msuser4twin6.feign.MatiereFeignClient;
import tn.esprit.spring.msuser4twin6.feign.NotesFeignClient;
import tn.esprit.spring.msuser4twin6.feign.SalleFeignClient;
import tn.esprit.spring.msuser4twin6.feign.dto.RefDto;

import java.util.List;

@Service
public class PortalAdminService {

    private final EtudiantFeignClient etudiantFeignClient;
    private final EnseignantFeignClient enseignantFeignClient;
    private final ClasseFeignClient classeFeignClient;
    private final MatiereFeignClient matiereFeignClient;
    private final SalleFeignClient salleFeignClient;
    private final NotesFeignClient notesFeignClient;

    public PortalAdminService(
            EtudiantFeignClient etudiantFeignClient,
            EnseignantFeignClient enseignantFeignClient,
            ClasseFeignClient classeFeignClient,
            MatiereFeignClient matiereFeignClient,
            SalleFeignClient salleFeignClient,
            NotesFeignClient notesFeignClient) {
        this.etudiantFeignClient = etudiantFeignClient;
        this.enseignantFeignClient = enseignantFeignClient;
        this.classeFeignClient = classeFeignClient;
        this.matiereFeignClient = matiereFeignClient;
        this.salleFeignClient = salleFeignClient;
        this.notesFeignClient = notesFeignClient;
    }

    public PortalViewResponse<List<RefDto>> tousEtudiants() {
        return wrap("ADMIN", null, "MS_ETUDIANT", etudiantFeignClient.getAll());
    }

    public PortalViewResponse<List<RefDto>> tousEnseignants() {
        return wrap("ADMIN", null, "MS_ENSEIGNANT", enseignantFeignClient.getAll());
    }

    public PortalViewResponse<List<RefDto>> toutesClasses() {
        return wrap("ADMIN", null, "MS_CLASSE", classeFeignClient.getAll());
    }

    public PortalViewResponse<List<RefDto>> toutesMatieres() {
        return wrap("ADMIN", null, "MS_MATIERE", matiereFeignClient.getAll());
    }

    public PortalViewResponse<List<RefDto>> toutesSalles() {
        return wrap("ADMIN", null, "MS_SALLE", salleFeignClient.getAll());
    }

    public PortalViewResponse<JsonNode> historiqueNotes() {
        JsonNode data = notesFeignClient.historiqueSansFiltre();
        return new PortalViewResponse<>(
                "ADMIN",
                null,
                "MS_NOTES_HISTORIQUE_GLOBAL",
                "GET /notes/historique sans filtre étudiant.",
                data);
    }

    private PortalViewResponse<List<RefDto>> wrap(String role, Long ctx, String agg, List<RefDto> data) {
        return new PortalViewResponse<>(
                role,
                ctx,
                agg,
                "Vue agrégée lecture seule depuis le microservice métier.",
                data);
    }
}
