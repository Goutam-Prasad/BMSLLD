package com.goutamprasad.bookmyshowllld.repositories;

import com.goutamprasad.bookmyshowllld.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

//    // select * from users where id = userId;
//    @Override
//    Optional<User> findById(Long userId);

    // select * from users where email = "";
    Optional<User> findByEmail(String email);
}
