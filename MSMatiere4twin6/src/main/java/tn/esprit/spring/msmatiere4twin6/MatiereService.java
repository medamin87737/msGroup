package tn.esprit.spring.msmatiere4twin6;

import feign.FeignException;
import org.springframework.stereotype.Service;
import tn.esprit.spring.msmatiere4twin6.dto.MatiereAvecEnseignantDto;
import tn.esprit.spring.msmatiere4twin6.feign.EnseignantFeignClient;
import tn.esprit.spring.msmatiere4twin6.feign.EnseignantInfo;

import java.util.List;
import java.util.Optional;

@Service
public class MatiereService implements IMatiereService {

    private final MatiereRepository repository;
    private final EnseignantFeignClient enseignantFeignClient;

    public MatiereService(MatiereRepository repository, EnseignantFeignClient enseignantFeignClient) {
        this.repository = repository;
        this.enseignantFeignClient = enseignantFeignClient;
    }

    @Override
    public List<Matiere> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Matiere> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Matiere create(Matiere entity) {
        entity.setId(null);
        return repository.save(entity);
    }

    @Override
    public Optional<Matiere> update(Long id, Matiere entity) {
        return repository.findById(id).map(existing -> {
            existing.setNom(entity.getNom());
            existing.setDescription(entity.getDescription());
            return repository.save(existing);
        });
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<MatiereAvecEnseignantDto> getDetailAvecEnseignant(Long matiereId, Long enseignantId) {
        Optional<Matiere> matOpt = repository.findById(matiereId);
        if (matOpt.isEmpty()) {
            return Optional.empty();
        }
        Matiere mat = matOpt.get();
        try {
            EnseignantInfo ens = enseignantFeignClient.getById(enseignantId);
            MatiereAvecEnseignantDto dto = new MatiereAvecEnseignantDto();
            dto.setMatiereId(mat.getId());
            dto.setMatiereNom(mat.getNom());
            dto.setMatiereDescription(mat.getDescription());
            dto.setEnseignantId(ens.getId());
            dto.setEnseignantNom(ens.getNom());
            dto.setEnseignantDescription(ens.getDescription());
            return Optional.of(dto);
        } catch (FeignException e) {
            if (e.status() == 404) {
                return Optional.empty();
            }
            throw e;
        }
    }
}
