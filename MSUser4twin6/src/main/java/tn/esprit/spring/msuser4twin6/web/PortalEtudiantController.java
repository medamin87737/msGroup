package tn.esprit.spring.msuser4twin6.web;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.spring.msuser4twin6.feign.dto.RefDto;
import tn.esprit.spring.msuser4twin6.portal.PortalEtudiantService;
import tn.esprit.spring.msuser4twin6.portal.PortalViewResponse;

import java.util.List;

@RestController
@RequestMapping("/portal/etudiant/{etudiantId}")
public class PortalEtudiantController {

    private final PortalEtudiantService portalEtudiantService;

    public PortalEtudiantController(PortalEtudiantService portalEtudiantService) {
        this.portalEtudiantService = portalEtudiantService;
    }

    @GetMapping("/vues/notes")
    public PortalViewResponse<JsonNode> mesNotes(@PathVariable Long etudiantId) {
        return portalEtudiantService.mesNotes(etudiantId);
    }

    @GetMapping("/vues/matieres")
    public PortalViewResponse<List<RefDto>> mesMatieres(@PathVariable Long etudiantId) {
        return portalEtudiantService.mesMatieres(etudiantId);
    }

    @GetMapping("/vues/enseignants")
    public PortalViewResponse<List<RefDto>> mesEnseignants(@PathVariable Long etudiantId) {
        return portalEtudiantService.mesEnseignants(etudiantId);
    }

    @GetMapping("/vues/classes")
    public PortalViewResponse<List<RefDto>> mesClasses(@PathVariable Long etudiantId) {
        return portalEtudiantService.mesClasses(etudiantId);
    }

    @GetMapping("/vues/salles")
    public PortalViewResponse<List<RefDto>> mesSalles(@PathVariable Long etudiantId) {
        return portalEtudiantService.mesSalles(etudiantId);
    }
}
