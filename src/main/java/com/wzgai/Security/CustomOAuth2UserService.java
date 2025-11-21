//package com.wzgai.Security;
//
//import org.springframework.context.annotation.Lazy;
//import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
//import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
//import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
//import org.springframework.security.oauth2.core.user.OAuth2User;
//import org.springframework.stereotype.Service;
//
//import com.wzgai.Service.UserService;
//
//@Service
//public class CustomOAuth2UserService extends DefaultOAuth2UserService {
//
//    private final UserService userService;
//
//    public CustomOAuth2UserService(@Lazy UserService userService) {
//        this.userService = userService;
//    }
//
//    @Override
//    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
//        OAuth2User oauthUser = super.loadUser(userRequest);
//        // Create or load user in DB
//        userService.loadOrCreateFromOAuth2(oauthUser, userRequest.getClientRegistration().getRegistrationId());
//        return oauthUser;
//    }
//    
//    
//    
//}
//
