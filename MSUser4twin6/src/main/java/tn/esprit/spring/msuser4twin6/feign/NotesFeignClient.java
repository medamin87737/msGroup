package tn.esprit.spring.msuser4twin6.feign;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MSNotes4twin6", contextId = "notesFeignClient", path = "/notes")
public interface NotesFeignClient {

    @GetMapping("/etudiants/{etudiantId}")
    JsonNode notesPourEtudiant(@PathVariable("etudiantId") Long etudiantId);

    @GetMapping("/historique")
    JsonNode historiqueSansFiltre();
}
