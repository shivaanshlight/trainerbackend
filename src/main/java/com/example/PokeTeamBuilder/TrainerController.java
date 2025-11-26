package com.example.PokeTeamBuilder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TrainerController {
    @Autowired TrainerService trainerService;


    @PostMapping("/trainer")
    public Trainer cretaetrainer(@RequestBody Trainer trainer){
        return trainerService.addTrainer(trainer);
    }
    @GetMapping("/trainers")
    public List<Trainer> getalltra(){
        return trainerService.getAll();
    }
    @PostMapping("/trainer/{id}")
    public Trainer byid(@PathVariable Long id,@RequestBody Trainer trainer){
        return trainerService.getbyid(id);
    }

    @PostMapping("/trainer/{id}/pokemon")
    public Pokemon addpokemon(@PathVariable Long id,@RequestBody Pokemon pokemon){
        return trainerService.addpokemon(id,pokemon);
    }
    @DeleteMapping("/pokemon/{id}")
    public String deletePokemon(@PathVariable Long id) {
        return trainerService.deletedbyid(id);
    }

}
