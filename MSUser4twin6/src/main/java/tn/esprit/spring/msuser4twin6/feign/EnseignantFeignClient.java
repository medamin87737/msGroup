package tn.esprit.spring.msuser4twin6.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import tn.esprit.spring.msuser4twin6.feign.dto.RefDto;

import java.util.List;

@FeignClient(name = "MSEnseignant4twin6", contextId = "enseignantFeignClient", path = "/enseignants")
public interface EnseignantFeignClient {

    @GetMapping
    List<RefDto> getAll();

    @GetMapping("/{id}")
    RefDto getById(@PathVariable("id") Long id);
}
