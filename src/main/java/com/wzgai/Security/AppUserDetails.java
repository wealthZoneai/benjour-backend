package com.wzgai.Security;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.wzgai.Entity.Admin;
import com.wzgai.Entity.Customer;
import com.wzgai.Entity.DeliveryBoy;
import com.wzgai.Entity.Merchant;

public class AppUserDetails implements UserDetails {

    private String username;
    private String email;
    private String password;
    private Collection<? extends GrantedAuthority> authorities;
    private boolean enabled;

    // Constructor for Customer
    public AppUserDetails(Customer customer) {
        this.username = customer.getUsername();
        this.email = customer.getEmail();
        this.password = customer.getPassword();
        this.enabled = customer.isEnabled();
        this.authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_CUSTOMER"));
    }

    // Constructor for Merchant
    public AppUserDetails(Merchant merchant) {
        this.username = merchant.getUsername();
        this.email = merchant.getEmail();
        this.password = merchant.getPassword();
        this.enabled = merchant.isEnabled();
        this.authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_MERCHANT"));
    }

    // Constructor for DeliveryBoy
    public AppUserDetails(DeliveryBoy delivery) {
        this.username = delivery.getUsername();
        this.email = delivery.getEmail();
        this.password = delivery.getPassword();
        this.enabled = delivery.isEnabled();
        this.authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_DELIVERY"));
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() { return password; }

    @Override
    public String getUsername() { return email; } // login by email

    public String getName() { return username; }

    public String getEmail() { return email; }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return enabled; }
    
    
    
    public AppUserDetails(Admin a) {
   	 this.username = a.getUsername();
        this.email = a.getEmail();
        this.password = a.getPassword();
        this.enabled = a.isEnabled();
        this.authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN"));
		
	}

}
