//package com.major2.Pick.PickApp.Handler;
//
//import com.major2.Pick.PickApp.Entity.Enum.Role;
//import com.major2.Pick.PickApp.Entity.User;
//import com.major2.Pick.PickApp.Security.JwtHelper;
//import com.major2.Pick.PickApp.Service.Implementation.UserServiceImple;
//import com.major2.Pick.PickApp.Service.UserService;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.Cookie;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
//import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
//import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
//import org.springframework.stereotype.Service;
//
//import java.io.IOException;
//import java.util.Set;
//
//import static com.major2.Pick.PickApp.Entity.Enum.Role.RIDER;
//
//@Service
//public classOauth2Handler extends SimpleUrlAuthenticationSuccessHandler {
//
//   @Autowired
//   private JwtHelper jwtHelper;
//
//   @Autowired
//   private UserServiceImple userService;
//    @Override
//    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
//        OAuth2AuthenticationToken auth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
//        DefaultOAuth2User defaultOAuth2User  = (DefaultOAuth2User) auth2AuthenticationToken.getPrincipal();
//        String email = defaultOAuth2User.getAttribute("email");
//        User user = userService.findByEmail(email);
//        if(user==null)
//        {
//            User newUser = new User();
//            newUser.setEmail(email);
//            newUser.setName(defaultOAuth2User.getAttribute("name"));
//            newUser.setRoles(Set.of(Role.RIDER));
//            userService.create(newUser);
//        }
//
//        String accessToken = jwtHelper.createToken(user);
//        String refreshToken = jwtHelper.refreshToken(user);
//        Cookie cookie = new Cookie("refreshToken",refreshToken);
//        cookie.setHttpOnly(true);
//        response.addCookie(cookie);
//        String frontEndUrl = "http://localhost:8080/home.html?token=" + accessToken;
//        response.sendRedirect(frontEndUrl);
//
//    }
//}
package com.major2.Pick.PickApp.Handler;

import com.major2.Pick.PickApp.Entity.Enum.Role;
import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Security.JwtHelper;
import com.major2.Pick.PickApp.Service.Implementation.UserServiceImple;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Set;

@Service
public class Oauth2Handler extends SimpleUrlAuthenticationSuccessHandler {

    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private UserServiceImple userService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;
        DefaultOAuth2User oauthUser = (DefaultOAuth2User) token.getPrincipal();

        String email = oauthUser.getAttribute("email");

        User user = userService.findByEmail(email);

        if (user == null) {
            user = new User();
            user.setEmail(email);
            user.setName(oauthUser.getAttribute("name"));
            user.setRoles(Set.of(Role.RIDER));
            userService.create(user);
        }

        String accessToken = jwtHelper.createToken(user);
        String refreshToken = jwtHelper.refreshToken(user);

        Cookie cookie = new Cookie("refreshToken", refreshToken);
        cookie.setHttpOnly(true);
        response.addCookie(cookie);

        String frontEndUrl = "http://localhost:8080/home.html?token=" + accessToken;
        response.sendRedirect(frontEndUrl);
    }
}
