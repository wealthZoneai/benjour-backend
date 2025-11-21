package com.wzgai.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.wzgai.Entity.Customer;
import com.wzgai.Entity.DeliveryBoy;
import com.wzgai.Entity.Merchant;
import com.wzgai.Security.AppUserDetails;
import com.wzgai.Repository.CustomerRepository;
import com.wzgai.Repository.DeliveryBoyRepository;
import com.wzgai.Repository.MerchantRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired private CustomerRepository customerRepo;
    @Autowired private MerchantRepository merchantRepo;
    @Autowired private DeliveryBoyRepository deliveryRepo;

    @Override
    public UserDetails loadUserByUsername(String key) throws UsernameNotFoundException {
        // key format: CUSTOMER:email OR MERCHANT:email OR DELIVERY:email
        String[] parts = key.split(":", 2);
        if (parts.length != 2) {
            throw new UsernameNotFoundException("Invalid login format");
        }

        String role = parts[0];
        String email = parts[1];

        return switch (role.toUpperCase()) {
            case "CUSTOMER" -> {
                Customer customer = customerRepo.findByEmail(email)
                        .orElseThrow(() -> new UsernameNotFoundException("Customer not found"));
                if (!customer.isEnabled()) throw new UsernameNotFoundException("Customer not verified");
                yield new AppUserDetails(customer);
            }
            case "MERCHANT" -> {
                Merchant merchant = merchantRepo.findByEmail(email)
                        .orElseThrow(() -> new UsernameNotFoundException("Merchant not found"));
                if (!merchant.isEnabled()) throw new UsernameNotFoundException("Merchant not verified");
                yield new AppUserDetails(merchant);
            }
            case "DELIVERY" -> {
                DeliveryBoy delivery = deliveryRepo.findByEmail(email)
                        .orElseThrow(() -> new UsernameNotFoundException("Delivery not found"));
                if (!delivery.isEnabled()) throw new UsernameNotFoundException("Delivery not verified");
                yield new AppUserDetails(delivery);
            }
            default -> throw new UsernameNotFoundException("Unknown role: " + role);
        };
    }
}
