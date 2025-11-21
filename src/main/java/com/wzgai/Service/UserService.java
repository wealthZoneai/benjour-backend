package com.wzgai.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.wzgai.Entity.Admin;
import com.wzgai.Entity.Customer;
import com.wzgai.Entity.DeliveryBoy;
import com.wzgai.Entity.Merchant;
import com.wzgai.Repository.AdminRepository;
import com.wzgai.Repository.CustomerRepository;
import com.wzgai.Repository.DeliveryBoyRepository;
import com.wzgai.Repository.MerchantRepository;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;


@Service
public class UserService {

    @Autowired 
    private CustomerRepository customerRepo;
    @Autowired 
    private MerchantRepository merchantRepo;
    @Autowired
    private DeliveryBoyRepository deliveryRepo;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private EmailService emailService;
    @Autowired 
    private JavaMailSender mailSender;
    @Autowired
    private AdminRepository adminRepo;

    private final Map<String, String> otpStore = new ConcurrentHashMap<>();
    



    // ===================== CUSTOMER ======================
    public String registerCustomer(String username, String email, String password) throws MessagingException {
        if (customerRepo.findByEmail(email).isPresent()) {
            return "Email already exists for a Customer account!";
        }

        Customer c = new Customer();
        c.setUsername(username);
        c.setEmail(email);
        c.setPassword(passwordEncoder.encode(password));
        c.setEnabled(false);

        // Generate OTP
        String otp = generateOtp();
        otpStore.put(email, otp);

        customerRepo.save(c);

        // Send OTP via email
        emailService.sendOtpEmail(email, otp);

        return "OTP sent to your email for verification.";
    }

    public String verifyCustomerOtp(String email, String otp) {
        Customer c = customerRepo.findByEmail(email).orElseThrow(() -> 
            new IllegalArgumentException("Customer not found"));

        String savedOtp = otpStore.get(email);
        if (savedOtp == null || !savedOtp.equals(otp)) {
            return "Invalid or expired OTP!";
        }

        c.setEnabled(true);
        customerRepo.save(c);
        otpStore.remove(email);

        return "OTP verified! Customer account activated.";
    }

    // ===================== MERCHANT ======================
    public String registerMerchant(String username, String email, String password) throws MessagingException {
        if (merchantRepo.findByEmail(email).isPresent()) {
            return "Email already exists for a Merchant account!";
        }

        Merchant m = new Merchant();
        m.setUsername(username);
        m.setEmail(email);
        m.setPassword(passwordEncoder.encode(password));
        m.setEnabled(false);

        String otp = generateOtp();
        otpStore.put(email, otp);

        merchantRepo.save(m);
        emailService.sendOtpEmail(email, otp);

        return "OTP sent to your email for verification.";
    }

    public String verifyMerchantOtp(String email, String otp) {
        Merchant m = merchantRepo.findByEmail(email).orElseThrow(() -> 
            new IllegalArgumentException("Merchant not found"));

        String savedOtp = otpStore.get(email);
        if (savedOtp == null || !savedOtp.equals(otp)) {
            return "Invalid or expired OTP!";
        }

        m.setEnabled(true);
        merchantRepo.save(m);
        otpStore.remove(email);

        return "OTP verified! Merchant account activated.";
    }

    // ===================== DELIVERY ======================
    public String registerDelivery(String username, String email, String password) throws MessagingException {
        if (deliveryRepo.findByEmail(email).isPresent()) {
            return "Email already exists for a Delivery account!";
        }

        DeliveryBoy d = new DeliveryBoy();
        d.setUsername(username);
        d.setEmail(email);
        d.setPassword(passwordEncoder.encode(password));
        d.setEnabled(false);

        String otp = generateOtp();
        otpStore.put(email, otp);

        deliveryRepo.save(d);
        emailService.sendOtpEmail(email, otp);

        return "OTP sent to your email for verification.";
    }

    public String verifyDeliveryOtp(String email, String otp) {
        DeliveryBoy d = deliveryRepo.findByEmail(email).orElseThrow(() -> 
            new IllegalArgumentException("Delivery not found"));

        String savedOtp = otpStore.get(email);
        if (savedOtp == null || !savedOtp.equals(otp)) {
            return "Invalid or expired OTP!";
        }

        d.setEnabled(true);
        deliveryRepo.save(d);
        otpStore.remove(email);

        return "OTP verified! Delivery account activated.";
    }

    // ===================== HELPER METHODS ======================
    private String generateOtp() {
        return String.valueOf(new Random().nextInt(9000) + 1000);
    }


    public String extractEmailFromAuthentication(Authentication authentication) {
        if (authentication == null) return null;

        Object principal = authentication.getPrincipal();

        if (principal instanceof Customer customer) {
            return customer.getEmail();
        } else if (principal instanceof Merchant merchant) {
            return merchant.getEmail();
        } else if (principal instanceof DeliveryBoy delivery) {
            return delivery.getEmail();
        } else if (principal instanceof OAuth2User oauthUser) {
            return oauthUser.getAttribute("email");
        }

        return null;
    }
    
    
 // ====================== FORGOT PASSWORD ======================
    public String forgotPassword(String role, String email) throws MessagingException {
        String otp = String.format("%06d", new Random().nextInt(999999));
        LocalDateTime expiry = LocalDateTime.now().plusMinutes(5);

        switch (role.toUpperCase()) {
            case "CUSTOMER":
                Optional<Customer> customer = customerRepo.findByEmail(email);
                if (customer.isEmpty()) return "Customer not found!";
                Customer c = customer.get();
                c.setOtp(otp);
                c.setOtpExpiry(expiry);
                customerRepo.save(c);
                sendOtpEmail(email, otp);
                return "OTP sent to your email.";

            case "MERCHANT":
                Optional<Merchant> merchant = merchantRepo.findByEmail(email);
                if (merchant.isEmpty()) return "Merchant not found!";
                Merchant m = merchant.get();
                m.setOtp(otp);
                m.setOtpExpiry(expiry);
                merchantRepo.save(m);
                sendOtpEmail(email, otp);
                return "OTP sent to your email.";

            case "DELIVERY":
                Optional<DeliveryBoy> delivery = deliveryRepo.findByEmail(email);
                if (delivery.isEmpty()) return "Delivery Boy not found!";
                DeliveryBoy d = delivery.get();
                d.setOtp(otp);
                d.setOtpExpiry(expiry);
                deliveryRepo.save(d);
                sendOtpEmail(email, otp);
                return "OTP sent to your email.";
             
            case "ADMIN":
                Optional<Admin> admin = adminRepo.findByEmail(email);
                if (admin.isEmpty()) return " admin not found!";
                Admin a = admin.get();
                a.setOtp(otp);
                a.setOtpExpiry(expiry);
                adminRepo.save(a);
                sendOtpEmail(email, otp);
                return "OTP sent to your email.";
 
 

            default:
                return "Invalid role type!";
        }
    }

    // ====================== RESET PASSWORD ======================
    public String resetPassword(String role, String email, String otp, String newPassword) {
        LocalDateTime now = LocalDateTime.now();

        switch (role.toUpperCase()) {
            case "CUSTOMER":
                Optional<Customer> customer = customerRepo.findByEmail(email);
                if (customer.isEmpty()) return "Customer not found!";
                Customer c = customer.get();
                if (!otp.equals(c.getOtp()) || c.getOtpExpiry().isBefore(now))
                    return "Invalid or expired OTP!";
                c.setPassword(passwordEncoder.encode(newPassword));
                c.setOtp(null);
                c.setOtpExpiry(null);
                customerRepo.save(c);
                return "Password reset successful.";

            case "MERCHANT":
                Optional<Merchant> merchant = merchantRepo.findByEmail(email);
                if (merchant.isEmpty()) return "Merchant not found!";
                Merchant m = merchant.get();
                if (!otp.equals(m.getOtp()) || m.getOtpExpiry().isBefore(now))
                    return "Invalid or expired OTP!";
                m.setPassword(passwordEncoder.encode(newPassword));
                m.setOtp(null);
                m.setOtpExpiry(null);
                merchantRepo.save(m);
                return "Password reset successful.";

            case "DELIVERY":
                Optional<DeliveryBoy> delivery = deliveryRepo.findByEmail(email);
                if (delivery.isEmpty()) return "Delivery Boy not found!";
                DeliveryBoy d = delivery.get();
                if (!otp.equals(d.getOtp()) || d.getOtpExpiry().isBefore(now))
                    return "Invalid or expired OTP!";
                d.setPassword(passwordEncoder.encode(newPassword));
                d.setOtp(null);
                d.setOtpExpiry(null);
                deliveryRepo.save(d);
                return "Password reset successful.";
                
                
            case "ADMIN":
                Optional<Admin> admin = adminRepo.findByEmail(email);
                if (admin.isEmpty()) return "Admin not found!";
                Admin a = admin.get();
                if (!otp.equals(a.getOtp()) || a.getOtpExpiry().isBefore(now))
                    return "Invalid or expired OTP!";
                a.setPassword(passwordEncoder.encode(newPassword));
                a.setOtp(null);
                a.setOtpExpiry(null);
                adminRepo.save(a);
                return "Password reset successful.";
 
 

            default:
                return "Invalid role type!";
        }
    }
    
    
 // ========== ADMIN ==========
    public String registerAdmin(String username, String email, String password) throws MessagingException {
        if (adminRepo.findByEmail(email).isPresent()) {
            return "Email already exists for an Admin account!";
        }
 
        Admin admin = new Admin();
        admin.setUsername(username);
        admin.setEmail(email);
        admin.setPassword(passwordEncoder.encode(password));
        admin.setEnabled(false);
 
        String otp = generateOtp();
        otpStore.put(email, otp);
 
        adminRepo.save(admin);
        emailService.sendOtpEmail(email, otp);
 
        return "OTP sent to your email for verification.";
    }
 
    public String verifyAdminOtp(String email, String otp) {
        Admin admin = adminRepo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Admin not found"));
 
        String savedOtp = otpStore.get(email);
        if (savedOtp == null || !savedOtp.equals(otp)) {
            return "Invalid or expired OTP!";
        }
 
        admin.setEnabled(true);
        adminRepo.save(admin);
        otpStore.remove(email);
 
        return "OTP verified! Admin account activated.";
    }
 
 
    
    
    
    // ====================== SEND EMAIL ======================
    private void sendOtpEmail(String email, String otp) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);
        helper.setTo(email);
        helper.setSubject("Password Reset OTP");
        helper.setText("Your OTP for password reset is: " + otp + "\n\nValid for 5 minutes.", true);
        mailSender.send(message);
    }



}
