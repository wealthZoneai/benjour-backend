//package com.wzgai.DTO;
//
//public class LoginResponse {
//    private String token;
//    private UserProjectionDTO user;
//    
//
//    public LoginResponse(String token, UserProjectionDTO user) {
//        this.token = token;
//        this.user = user;
//    }
//
//    public String getToken() { return token; }
//    public UserProjectionDTO getUser() { return user; }
//}

package com.wzgai.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {
	private Long id;
    private String token;
    private String username;
    private String email;
}
