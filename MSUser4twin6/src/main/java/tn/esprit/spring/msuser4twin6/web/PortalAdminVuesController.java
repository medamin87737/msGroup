package tn.esprit.spring.msuser4twin6.web;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.spring.msuser4twin6.feign.dto.RefDto;
import tn.esprit.spring.msuser4twin6.portal.PortalAdminService;
import tn.esprit.spring.msuser4twin6.portal.PortalViewResponse;

import java.util.List;

@RestController
@RequestMapping("/portal/admin/vues")
public class PortalAdminVuesController {

    private final PortalAdminService portalAdminService;

    public PortalAdminVuesController(PortalAdminService portalAdminService) {
        this.portalAdminService = portalAdminService;
    }

    @GetMapping("/etudiants")
    public PortalViewResponse<List<RefDto>> etudiants() {
        return portalAdminService.tousEtudiants();
    }

    @GetMapping("/enseignants")
    public PortalViewResponse<List<RefDto>> enseignants() {
        return portalAdminService.tousEnseignants();
    }

    @GetMapping("/classes")
    public PortalViewResponse<List<RefDto>> classes() {
        return portalAdminService.toutesClasses();
    }

    @GetMapping("/matieres")
    public PortalViewResponse<List<RefDto>> matieres() {
        return portalAdminService.toutesMatieres();
    }

    @GetMapping("/salles")
    public PortalViewResponse<List<RefDto>> salles() {
        return portalAdminService.toutesSalles();
    }

    @GetMapping("/notes/historique")
    public PortalViewResponse<JsonNode> historiqueNotes() {
        return portalAdminService.historiqueNotes();
    }
}
