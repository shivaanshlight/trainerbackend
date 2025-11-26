package com.example.PokeTeamBuilder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainerService {
    @Autowired
    private TrainerRepository trainerrepo;

    @Autowired
    private PokemonRepository pokemonrepo;

    public Trainer addTrainer(Trainer trainer){
        return trainerrepo.save(trainer);
    }
    public List<Trainer> getAll(){
        return trainerrepo.findAll();
    }
    public Trainer getbyid(Long id){
        return trainerrepo.findById(id).orElseThrow(()-> new RuntimeException("404 not fouund by id"));
    }
    public Pokemon addpokemon(Long id ,Pokemon pokemon){
        Trainer trainer=getbyid(id);
        if(trainer.getTeam().size()>=6){
            throw new RuntimeException("PARTY ONLY CAN HAVE 6 POKEMON");
        }
        pokemon.setTrainer(trainer);
        return pokemonrepo.save(pokemon);
    }
    public String deletedbyid(Long id){
        pokemonrepo.deleteById(id);
        return"SUCESSFULLY DELETED "+id;
    }


}
