package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Entity.Session;
import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Repositery.SessionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.security.auth.login.CredentialException;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
public class SessionService {


    @Autowired
    private SessionRepo sessionRepo;

    private  static  final Integer NUMBER_OF_SESSION = 2;

    public void generateSession(User user,String refreshToken)
    {
        List<Session> sessions = sessionRepo.findByUser(user);

        if(sessions.size()==NUMBER_OF_SESSION)
        {
            sessions.sort(Comparator.comparing(Session -> Session.getLocalDateTime()));
            Session session = sessions.getFirst();
            sessionRepo.delete(session);
        }

        Session session = Session.builder()
                .user(user)
                .refreshToken(refreshToken)
                .localDateTime(LocalDateTime.now())
                .build();
        sessionRepo.save(session);
    }

    public void validate(String refreshToken) throws CredentialException {
        Session session = sessionRepo.findByRefreshToken(refreshToken).orElseThrow(()-> new CredentialException("RefreshToken not found !!"));
        session.setLocalDateTime(LocalDateTime.now());

    }
}
