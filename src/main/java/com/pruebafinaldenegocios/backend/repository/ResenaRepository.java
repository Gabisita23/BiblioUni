package com.pruebafinaldenegocios.backend.repository;

import com.pruebafinaldenegocios.backend.entity.Resena;
import org.springframework.data.mongodb.repository.MongoRepository;
//import org.springframework.data.mongodb.repository.Query;

//import java.util.Optional;

public interface ResenaRepository extends MongoRepository<Resena, String> {

    //@Query("{ '_id': ?0 }")
    //Optional<Resena> buscarPorIdMongo(String id);
}