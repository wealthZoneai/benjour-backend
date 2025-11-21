//package com.wzgai.Entity;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//import com.fasterxml.jackson.annotation.JsonManagedReference;
//
//import jakarta.persistence.CascadeType;
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.FetchType;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.JoinTable;
//import jakarta.persistence.ManyToMany;
//import jakarta.persistence.OneToOne;
//import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Entity
////@Getter
////@Setter
////@NoArgsConstructor
////@AllArgsConstructor
//@Builder
//@Table(name = "user")
//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // Ignore Hibernate proxies
//public class User {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(nullable = false)
//    private String username;
//
//    @Column(nullable = false, unique = true)
//    private String email;
//
//    @Column(nullable = false)
//    private String password;
//
//    private boolean enabled = false;
//
//    private String otp;
//    private LocalDateTime otpExpiry;
//
//    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
//    @JsonIgnore
//    private CustomerProfile customerProfile;
//
//    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
//    @JsonIgnore
//    private MerchantProfile merchantProfile;
//
//    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
//    @JsonIgnore
//    private DeliveryProfile deliveryProfile;
//
//    @ManyToMany(fetch = FetchType.EAGER)
//    @JoinTable(
//        name = "user_roles",
//        joinColumns = @JoinColumn(name = "user_id"),
//        inverseJoinColumns = @JoinColumn(name = "role_id")
//    )
//    @JsonManagedReference // Manage serialization of roles
//    private List<Role> roles;
//
//	public Long getId() {
//		return id;
//	}
//
//	public void setId(Long id) {
//		this.id = id;
//	}
//
//	public String getUsername() {
//		return username;
//	}
//
//	public void setUsername(String username) {
//		this.username = username;
//	}
//
//	public String getEmail() {
//		return email;
//	}
//
//	public void setEmail(String email) {
//		this.email = email;
//	}
//
//	public String getPassword() {
//		return password;
//	}
//
//	public void setPassword(String password) {
//		this.password = password;
//	}
//
//	public boolean isEnabled() {
//		return enabled;
//	}
//
//	public void setEnabled(boolean enabled) {
//		this.enabled = enabled;
//	}
//
//	public String getOtp() {
//		return otp;
//	}
//
//	public void setOtp(String otp) {
//		this.otp = otp;
//	}
//
//	public LocalDateTime getOtpExpiry() {
//		return otpExpiry;
//	}
//
//	public void setOtpExpiry(LocalDateTime otpExpiry) {
//		this.otpExpiry = otpExpiry;
//	}
//
//	public CustomerProfile getCustomerProfile() {
//		return customerProfile;
//	}
//
//	public void setCustomerProfile(CustomerProfile customerProfile) {
//		this.customerProfile = customerProfile;
//	}
//
//	public MerchantProfile getMerchantProfile() {
//		return merchantProfile;
//	}
//
//	public void setMerchantProfile(MerchantProfile merchantProfile) {
//		this.merchantProfile = merchantProfile;
//	}
//
//	public DeliveryProfile getDeliveryProfile() {
//		return deliveryProfile;
//	}
//
//	public void setDeliveryProfile(DeliveryProfile deliveryProfile) {
//		this.deliveryProfile = deliveryProfile;
//	}
//
//	public List<Role> getRoles() {
//		return roles;
//	}
//
//	public void setRoles(List<Role> roles) {
//		this.roles = roles;
//	}
//    
//    
//   public  User(){
//    	
//    }
//
//   public User(Long id, String username, String email, String password, boolean enabled, String otp,
//		LocalDateTime otpExpiry, CustomerProfile customerProfile, MerchantProfile merchantProfile,
//		DeliveryProfile deliveryProfile, List<Role> roles) {
//	super();
//	this.id = id;
//	this.username = username;
//	this.email = email;
//	this.password = password;
//	this.enabled = enabled;
//	this.otp = otp;
//	this.otpExpiry = otpExpiry;
//	this.customerProfile = customerProfile;
//	this.merchantProfile = merchantProfile;
//	this.deliveryProfile = deliveryProfile;
//	this.roles = roles;
//   }
//   
//   
//
//}
