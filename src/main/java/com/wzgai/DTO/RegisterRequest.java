package com.wzgai.DTO;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
 private String username;
 private String email;
 private String password;
}
