package tn.esprit.spring.msuser4twin6.web.dto;

/**
 * role : ADMIN | ENSEIGNANT | ETUDIANT
 */
public record UtilisateurRequest(String username, String email, String role, Long refPersonneId) {}
