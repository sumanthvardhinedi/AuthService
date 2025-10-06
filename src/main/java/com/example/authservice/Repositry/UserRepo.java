package com.example.authservice.Repositry;

import com.example.authservice.Entites.UserInfo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends CrudRepository<UserInfo, Long> {

    public static UserInfo findByUsername(String username) {
        return UserRepo.findByUsername(username);
    }

    public Optional<UserInfo> findByEmail(String email);
//    public static UserInfo findByUsername(String username);
//
//    UserInfo findByUsername(String username);

//    List<UserInfo> username(String username);
}
