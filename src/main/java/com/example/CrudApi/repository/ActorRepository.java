package com.example.CrudApi.repository;

import com.example.CrudApi.models.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActorRepository extends JpaRepository<Actor, Integer> {
List<Actor> findAll();
}
