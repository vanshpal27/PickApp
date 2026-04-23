package com.major2.Pick.PickApp.Security;

import com.major2.Pick.PickApp.Entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

import java.util.Date;

@Component
public class JwtHelper {

    @Value("${spring.secret.key}")
    private String  SECRET_KEY;


    public SecretKey getSecretKey()
    {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }
    public String createToken(User user)
    {
       return Jwts.builder()
               .subject(String.valueOf(user.getId()))
               .claim("userName",user.getName())
               .claim("email",user.getEmail())
               .issuedAt(new Date())
               .expiration(new Date(System.currentTimeMillis()+1000*60*5))
               .signWith(getSecretKey())
               .compact();
    }

    public  String refreshToken(User user)
    {
        return  Jwts.builder()
                .subject(String.valueOf(user.getId()))
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis()+1000*60*60*24*2))
            .signWith(getSecretKey())
            .compact();
    }

    public  Long getUserId(String token)
    {
        // Here the verification of token takes place with the help of secrete key
      Claims claims =Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
      return  Long.valueOf(claims.getSubject());
    }
}
