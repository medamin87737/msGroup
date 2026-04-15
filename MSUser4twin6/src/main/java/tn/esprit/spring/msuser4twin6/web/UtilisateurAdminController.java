package tn.esprit.spring.msuser4twin6.web;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.spring.msuser4twin6.domain.Utilisateur;
import tn.esprit.spring.msuser4twin6.service.UtilisateurService;
import tn.esprit.spring.msuser4twin6.web.dto.UtilisateurRequest;

import java.util.List;

@RestController
@RequestMapping("/portal/admin/utilisateurs")
public class UtilisateurAdminController {

    private final UtilisateurService utilisateurService;

    public UtilisateurAdminController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping
    public List<Utilisateur> lister() {
        return utilisateurService.findAll();
    }

    @GetMapping("/{id}")
    public Utilisateur get(@PathVariable Long id) {
        return utilisateurService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Utilisateur creer(@RequestBody UtilisateurRequest body) {
        return utilisateurService.create(body);
    }

    @PutMapping("/{id}")
    public Utilisateur modifier(@PathVariable Long id, @RequestBody UtilisateurRequest body) {
        return utilisateurService.update(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        utilisateurService.delete(id);
    }
}
