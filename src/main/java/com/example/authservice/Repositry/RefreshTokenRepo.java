package com.example.authservice.Repositry;

import com.example.authservice.Entites.RefreshToken;
//import com.example.authservice.Entites.UserInfo;
//import com.example.authservice.Service.RefreshToken;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepo extends CrudRepository<RefreshToken, Integer> {



    Optional<RefreshToken> findByToken(String token);

}
