package com.example.CrudApi.service;

import com.example.CrudApi.models.Actor;
import com.example.CrudApi.repository.ActorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActorService {
    @Autowired
    private ActorRepository actorRepository;

    public Actor save(Actor actor){
        return actorRepository.save(actor);
    }
    public List<Actor> findAll(){
        return actorRepository.findAll();
    }
}
