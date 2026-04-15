package tn.esprit.spring.msmatiere4twin6;

import tn.esprit.spring.msmatiere4twin6.dto.MatiereAvecEnseignantDto;

import java.util.List;
import java.util.Optional;

public interface IMatiereService {
    List<Matiere> getAll();
    Optional<Matiere> getById(Long id);
    Matiere create(Matiere entity);
    Optional<Matiere> update(Long id, Matiere entity);
    void delete(Long id);

    /** Matière + détail enseignant (OpenFeign vers MSEnseignant4twin6). */
    Optional<MatiereAvecEnseignantDto> getDetailAvecEnseignant(Long matiereId, Long enseignantId);
}
