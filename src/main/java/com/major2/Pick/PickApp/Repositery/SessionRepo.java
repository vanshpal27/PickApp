package com.major2.Pick.PickApp.Repositery;

import com.major2.Pick.PickApp.Entity.Session;
import com.major2.Pick.PickApp.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SessionRepo  extends JpaRepository<Session,Long> {
    List<Session> findByUser(User user);


    Optional<Session> findByRefreshToken(String refreshToken);
}