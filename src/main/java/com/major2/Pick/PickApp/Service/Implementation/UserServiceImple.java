package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;
import com.major2.Pick.PickApp.Repositery.UserRepo;
import com.major2.Pick.PickApp.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.security.PublicKey;

@Service
public  class UserServiceImple  implements UserService, UserDetailsService {

    @Autowired
    private UserRepo userRepo;


    @Override
    public User getById(Long id) {
       return  userRepo.findById(id).orElseThrow( ()-> new ResourceNotFoundException("User not present with id : " +id));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      return  userRepo.findByEmail(username).orElseThrow(() ->new BadCredentialsException("User not present with this email : " + username));
    }

    public  User findByEmail(String email)
    {
        return  userRepo.findByEmail(email).orElse(null);
    }
    public User create(User user)
    {
        return  userRepo.save(user);
    }
}
