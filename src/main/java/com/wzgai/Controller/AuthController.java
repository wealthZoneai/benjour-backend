package com.wzgai.Controller;

import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wzgai.DTO.LoginRequest;
import com.wzgai.DTO.LoginResponse;
import com.wzgai.Entity.Customer;
import com.wzgai.Entity.DeliveryBoy;
import com.wzgai.Entity.Merchant;
import com.wzgai.Repository.AdminRepository;
import com.wzgai.Repository.CustomerRepository;
import com.wzgai.Repository.DeliveryBoyRepository;
import com.wzgai.Repository.MerchantRepository;
import com.wzgai.Security.AppUserDetails;
import com.wzgai.Security.JwtUtils;
import com.wzgai.Service.UserService;

import jakarta.mail.MessagingException;

@RestController
@RequestMapping("/api/Benjour/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final UserService userService;
    private final JwtUtils jwtUtil;
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    public AuthController(AuthenticationManager authManager, UserService userService, JwtUtils jwtUtil) {
        this.authManager = authManager;
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    // ===================== REGISTER ======================
    @PostMapping("/register/customer")
    public ResponseEntity<String> registerCustomer(@RequestBody Map<String, String> req) throws MessagingException {
        String username = req.get("username");
        String email = req.get("email");
        String password = req.get("password");
        String message = userService.registerCustomer(username, email, password);
        return ResponseEntity.ok(message);
    }

    @PostMapping("/register/merchant")
    public ResponseEntity<String> registerMerchant(@RequestBody Map<String, String> req) throws MessagingException {
        String username = req.get("username");
        String email = req.get("email");
        String password = req.get("password");
        String message = userService.registerMerchant(username, email, password);
        return ResponseEntity.ok(message);
    }

    @PostMapping("/register/delivery")
    public ResponseEntity<String> registerDelivery(@RequestBody Map<String, String> req) throws MessagingException {
        String username = req.get("username");
        String email = req.get("email");
        String password = req.get("password");
        String message = userService.registerDelivery(username, email, password);
        return ResponseEntity.ok(message);
    }
    
    @PostMapping("/register/admin")
    public ResponseEntity<String> registerAdmin(@RequestBody Map<String, String> req) throws MessagingException {
        String message = userService.registerAdmin(req.get("username"), req.get("email"), req.get("password"));
        return ResponseEntity.ok(message);
    }
    
    
    

    // ===================== VERIFY OTP ======================
    @PostMapping("/verify/customer")
    public ResponseEntity<String> verifyCustomer(@RequestBody Map<String, String> req) {
        String email = req.get("email");
        String otp = req.get("otp");
        String message = userService.verifyCustomerOtp(email, otp);
        return ResponseEntity.ok(message);
    }

    @PostMapping("/verify/merchant")
    public ResponseEntity<String> verifyMerchant(@RequestBody Map<String, String> req) {
        String email = req.get("email");
        String otp = req.get("otp");
        String message = userService.verifyMerchantOtp(email, otp);
        return ResponseEntity.ok(message);
    }

    @PostMapping("/verify/delivery")
    public ResponseEntity<String> verifyDelivery(@RequestBody Map<String, String> req) {
        String email = req.get("email");
        String otp = req.get("otp");
        String message = userService.verifyDeliveryOtp(email, otp);
        return ResponseEntity.ok(message);
    }
    
    @PostMapping("/verify/admin")
    public ResponseEntity<String> verifyAdmin(@RequestBody Map<String, String> req) {
        String message = userService.verifyAdminOtp(req.get("email"), req.get("otp"));
        return ResponseEntity.ok(message);
    }
 

    // ===================== LOGIN ======================
    // ===================== LOGIN ======================
    @PostMapping("/login/customer")
    public ResponseEntity<?> loginCustomer(@RequestBody LoginRequest request) {
        return login("CUSTOMER", request);
    }

    @PostMapping("/login/merchant")
    public ResponseEntity<?> loginMerchant(@RequestBody LoginRequest request) {
        return login("MERCHANT", request);
    }

    @PostMapping("/login/delivery")
    public ResponseEntity<?> loginDelivery(@RequestBody LoginRequest request) {
        return login("DELIVERY", request);
    }
    
    @PostMapping("/login/admin")
    public ResponseEntity<?> loginAdmin(@RequestBody LoginRequest request) {
        return login("ADMIN", request);
    }
 
 
 
    
    @Autowired
    private MerchantRepository merchantRepository;
    
    @Autowired
    private DeliveryBoyRepository boyRepository;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    
    @Autowired
    private AdminRepository adminRepo;

//    private ResponseEntity<?> login(String role, LoginRequest request) {
//        try {
//            // Include role in username for CustomUserDetailsService
//            Authentication authentication = authManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(role + ":" + request.getEmail(), request.getPassword())
//            );
//            
//
//            AppUserDetails userDetails = (AppUserDetails) authentication.getPrincipal();
//            String token = jwtUtil.generateToken(userDetails,role); // Implement token using email and roles
//
//            Long id = null;
//            
//            if(role.equalsIgnoreCase("CUSTOMER")) {
//            	    Customer customerObject = customerRepository.findByEmail(userDetails.getEmail()).get();
//            	    id=customerObject.getId();
//            }
//            if(role.equalsIgnoreCase("MERCHANT")) {
//        	    Merchant merchant = merchantRepository.findByEmail(userDetails.getEmail()).get();
//        	    id=merchant.getId();
//        }
//            if(role.equalsIgnoreCase("DELIVERY")) {
//        	    DeliveryBoy deliveryBoy = boyRepository.findByEmail(userDetails.getEmail()).get();
//        	    id=deliveryBoy.getId();
//        }
//            
//            
//            return ResponseEntity.ok(new LoginResponse(id,token, userDetails.getName(), userDetails.getEmail()));
//        } catch (AuthenticationException ex) {
//            return ResponseEntity.status(401).body("Invalid credentials or account not verified");
//        }
//    }
    private ResponseEntity<?> login(String role, LoginRequest request) {
        try {
            Authentication authentication = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(role + ":" + request.getEmail(), request.getPassword())
            );

            AppUserDetails userDetails = (AppUserDetails) authentication.getPrincipal();
            String token = jwtUtil.generateToken(userDetails, role);

            Long id = null;

            switch (role.toUpperCase()) {
                case "CUSTOMER":
                    id = customerRepository.findByEmail(userDetails.getEmail())
                            .orElseThrow(() -> new RuntimeException("Customer not found"))
                            .getId();
                    break;
                case "MERCHANT":
                    id = merchantRepository.findByEmail(userDetails.getEmail())
                            .orElseThrow(() -> new RuntimeException("Merchant not found"))
                            .getId();
                    break;
                case "DELIVERY":
                    id = boyRepository.findByEmail(userDetails.getEmail())
                            .orElseThrow(() -> new RuntimeException("Delivery boy not found"))
                            .getId();
                    break;
                case "ADMIN" :
                    id = adminRepo.findByEmail(userDetails.getEmail()).orElseThrow().getId();
                        break;
                
            }

            return ResponseEntity.ok(new LoginResponse(id, token, userDetails.getName(), userDetails.getEmail()));

        } catch (AuthenticationException ex) {
            return ResponseEntity.status(401).body("Invalid credentials or account not verified");
        }
    }

    
    
 // ===================== FORGOT PASSWORD ======================
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestBody Map<String, String> req) throws MessagingException {
        String role = req.get("role"); // CUSTOMER / MERCHANT / DELIVERY
        String email = req.get("email");
        String message = userService.forgotPassword(role, email);
        return ResponseEntity.ok(message);
    }

    // ===================== RESET PASSWORD ======================
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody Map<String, String> req) {
        String role = req.get("role");
        String email = req.get("email");
        String otp = req.get("otp");
        String newPassword = req.get("newPassword");
        String message = userService.resetPassword(role, email, otp, newPassword);
        return ResponseEntity.ok(message);
    }

    
    
    

}
