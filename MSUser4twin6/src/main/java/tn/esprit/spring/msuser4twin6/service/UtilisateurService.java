package tn.esprit.spring.msuser4twin6.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.spring.msuser4twin6.domain.RoleUtilisateur;
import tn.esprit.spring.msuser4twin6.domain.Utilisateur;
import tn.esprit.spring.msuser4twin6.domain.UtilisateurRepository;
import tn.esprit.spring.msuser4twin6.web.dto.UtilisateurRequest;

import java.util.List;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;

    public UtilisateurService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    public List<Utilisateur> findAll() {
        return utilisateurRepository.findAll();
    }

    public Utilisateur findById(Long id) {
        return utilisateurRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Utilisateur create(UtilisateurRequest req) {
        utilisateurRepository
                .findByUsername(req.username())
                .ifPresent(u -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "username déjà utilisé");
                });
        Utilisateur u = new Utilisateur();
        u.setUsername(req.username());
        u.setEmail(req.email());
        u.setRole(parseRole(req.role()));
        u.setRefPersonneId(req.refPersonneId());
        return utilisateurRepository.save(u);
    }

    public Utilisateur update(Long id, UtilisateurRequest req) {
        Utilisateur u = findById(id);
        utilisateurRepository
                .findByUsername(req.username())
                .filter(other -> !other.getId().equals(id))
                .ifPresent(x -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "username déjà utilisé");
                });
        u.setUsername(req.username());
        u.setEmail(req.email());
        u.setRole(parseRole(req.role()));
        u.setRefPersonneId(req.refPersonneId());
        return utilisateurRepository.save(u);
    }

    private static RoleUtilisateur parseRole(String role) {
        try {
            return RoleUtilisateur.valueOf(role.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "role invalide (ADMIN, ENSEIGNANT, ETUDIANT)");
        }
    }

    public void delete(Long id) {
        utilisateurRepository.delete(findById(id));
    }
}
