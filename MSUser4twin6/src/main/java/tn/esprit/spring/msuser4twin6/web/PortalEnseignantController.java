package tn.esprit.spring.msuser4twin6.web;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.spring.msuser4twin6.feign.dto.RefDto;
import tn.esprit.spring.msuser4twin6.portal.PortalEnseignantService;
import tn.esprit.spring.msuser4twin6.portal.PortalViewResponse;

import java.util.List;

@RestController
@RequestMapping("/portal/enseignant/{enseignantId}")
public class PortalEnseignantController {

    private final PortalEnseignantService portalEnseignantService;

    public PortalEnseignantController(PortalEnseignantService portalEnseignantService) {
        this.portalEnseignantService = portalEnseignantService;
    }

    @GetMapping("/vues/etudiants")
    public PortalViewResponse<List<RefDto>> mesEtudiants(@PathVariable Long enseignantId) {
        return portalEnseignantService.mesEtudiants(enseignantId);
    }

    @GetMapping("/vues/classes")
    public PortalViewResponse<List<RefDto>> mesClasses(@PathVariable Long enseignantId) {
        return portalEnseignantService.mesClasses(enseignantId);
    }

    @GetMapping("/vues/salles")
    public PortalViewResponse<List<RefDto>> mesSalles(@PathVariable Long enseignantId) {
        return portalEnseignantService.mesSalles(enseignantId);
    }

    @GetMapping("/vues/matieres")
    public PortalViewResponse<List<RefDto>> mesMatieres(@PathVariable Long enseignantId) {
        return portalEnseignantService.mesMatieres(enseignantId);
    }

    @GetMapping("/vues/notes-etudiant/{etudiantId}")
    public PortalViewResponse<JsonNode> notesEtudiant(
            @PathVariable Long enseignantId,
            @PathVariable Long etudiantId) {
        return portalEnseignantService.notesPourEtudiant(enseignantId, etudiantId);
    }
}
