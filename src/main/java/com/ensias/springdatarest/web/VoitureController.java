package com.ensias.springdatarest.web;

import com.ensias.springdatarest.modele.Voiture;
import com.ensias.springdatarest.modele.VoitureRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class VoitureController {
    @Autowired
    private VoitureRepo voitureRepo;
    
    @GetMapping("/api/voitures")
    public Iterable<Voiture> getVoitures(){
        return voitureRepo.findAll();
    }
    
    @PostMapping("/api/voitures")
    public Voiture addVoiture(@RequestBody Voiture voiture){
        return voitureRepo.save(voiture);
    }
    
    @DeleteMapping("/api/voitures/{id}")
    public void deleteVoiture(@PathVariable Long id){
        voitureRepo.deleteById(id);
    }
}
