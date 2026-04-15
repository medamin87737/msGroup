package tn.esprit.spring.msuser4twin6.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Compte portail local (Keycloak pourra remplacer / synchroniser plus tard).
 * refPersonneId : id métier côté MSEtudiant ou MSEnseignant selon le rôle.
 */
@Entity
@Table(name = "utilisateurs_portail")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String username;

    @Column(nullable = false, length = 180)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RoleUtilisateur role;

    /** Id étudiant ou enseignant dans le microservice métier correspondant (nullable pour ADMIN). */
    @Column(name = "ref_personne_id")
    private Long refPersonneId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public RoleUtilisateur getRole() {
        return role;
    }

    public void setRole(RoleUtilisateur role) {
        this.role = role;
    }

    public Long getRefPersonneId() {
        return refPersonneId;
    }

    public void setRefPersonneId(Long refPersonneId) {
        this.refPersonneId = refPersonneId;
    }
}
