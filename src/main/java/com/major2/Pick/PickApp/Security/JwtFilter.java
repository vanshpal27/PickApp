package com.major2.Pick.PickApp.Security;

import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Service.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;


@Configuration
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private  JwtHelper jwtHelper;

    @Autowired
    private UserService userService;

    @Autowired
    @Qualifier("handlerExceptionResolver")
    private HandlerExceptionResolver handlerExceptionResolver;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)  {
   try {
       String header = request.getHeader("Authorization");
       if (header == null || !header.startsWith("Bearer")) {
           filterChain.doFilter(request, response);
           return;
       }
       String token = header.split("Bearer ")[1];
       Long id = jwtHelper.getUserId(token);

       if (id != null && SecurityContextHolder.getContext().getAuthentication() == null) {
           User user = userService.getById(id);
           UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken
                   = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
           SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
       }

       filterChain.doFilter(request, response);
   }
   // this is for the handling exception inside the jwtfilter not in the dispatcher servlet(where all other exception get handle)
   // it will handle exception related to the jwt filter
   catch (Exception exception)
   {
      handlerExceptionResolver.resolveException(request,response,null,exception);
   }
    }
}
