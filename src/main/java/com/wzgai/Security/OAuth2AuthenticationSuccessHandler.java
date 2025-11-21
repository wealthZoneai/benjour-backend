//package com.wzgai.Security;
//
//import java.io.IOException;
//import java.net.URLEncoder;
//import java.nio.charset.StandardCharsets;
//import java.util.Optional;
//
//import org.springframework.context.annotation.Lazy;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
//import org.springframework.stereotype.Component;
//
//import com.wzgai.Entity.User;
//import com.wzgai.Service.UserService;
//
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@Component
//public class OAuth2AuthenticationSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
//
//    private final JwtUtil jwtUtil;
//    private final UserService userService;
//
//    public OAuth2AuthenticationSuccessHandler(JwtUtil jwtUtil, @Lazy UserService userService) {
//        this.jwtUtil = jwtUtil;
//        this.userService = userService;
//    }
//
//    @Override
//    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
//                                        Authentication authentication) throws IOException {
//        String email = userService.extractEmailFromAuthentication(authentication);
//        User user = userService.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
//        String token = jwtUtil.generateToken(user.getEmail());
//        response.sendRedirect("http://localhost:3000/oauth2/redirect?token=" + token);
//    }
//}
