package com.wzgai.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.wzgai.Service.CustomUserDetailsService;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final CustomUserDetailsService userDetailsService; // inject your service
    private final BCryptPasswordEncoder passwordEncoder; // inject encoder

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
        .cors().and()
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/api/Benjour/auth/register/customer",
                    "/api/Benjour/auth/register/merchant",
                    "/api/Benjour/auth/register/delivery",
                    "/api/Benjour/auth/**",
                    "/FindRestaurants/restaurants/nearest",
                    "/Merchant/getAllMenu",
                    "/Merchant/getById",
                    "/Merchant/menuItem/getAll",
					"/Merchant/menuItem/getById/{itemId}",
                    "/Merchant/menuItem/getByMenu/**",
                    "/RestaurantProfile/getAll",
                    "/RestaurantProfile/getById/**",
                    "/RestaurantTimings/getAll",
                    "/RestaurantTimings/getAll/{restaurantProfileId}",
                    "/RestaurantTimings/getById/{restaurantProfileId}/{timingId}",
                    "/RestaurantTimings/delete/{restaurantProfileId}/{timingId}",
                    
                    //CUSTOMER MODULE
                    "/CustomerSearchRestaurants/GetAllCategories",
                    "/CustomerSearchRestaurants/GetAllRestaurants",
                    "/CustomerSearchRestaurants/searchBarForRestaurantAndMenuItems",
                    "/CustomerSearchRestaurants/GetRestaurantsWithMenusAndItems",
                    "/CustomerSearchRestaurants/GetRestaurant/Info/{merchantId}",
                    "/Food/Search",
                    
                    //Terms And Conditions
                    "/api/TermsAndConditions/GetAllTermsAndConditions",
                    //FAQ's
                    "/FAQ/GetAll",
                    
                    //CART
                    "/Cart/**"
                    
                    
                ).permitAll()
                
                .requestMatchers("/food/**").permitAll()  //to access image 
                
                .requestMatchers(
                				
                				"/Reviews_And_Ratings/submit"
                				
                				
                				
                				).hasRole("CUSTOMER")
                
                
                .requestMatchers("/Merchant/{merchantId}/addMenu",
                					"/Merchant/{menuId}/updateMenu",
                					"/Merchant/{menuId}/deleteMenu",
                					"/Merchant/menuItem/{menuId}/add",
                					"/Merchant/menuItem/update/{itemId}",
                					"/Merchant/menuItem/delete/{itemId}",
                					
                					"/orders/merchant/{merchantId}",
                					"/orders/GetByOrderStatus",
                					"/orders/searchbar",
                					"/orders/filterOrdersWithDate",
                                 "/orders/getAllStatusCounts",
                					
                					
                					"/RestaurantProfile/save/{merchantId}",
                					"/RestaurantProfile/update/{id}",
                					"/RestaurantProfile/delete/{id}"  ,              			
                					"/RestaurantTimings/save/{restaurantProfileId}",
                					"RestaurantTimings/update/{restaurantProfileId}/{timingId}",
                                 "/CustomerSearchRestaurants/UpdateMerchantInfo/{merchantId}",
                                 
                                 //API's For Admin
                                 //Terms And Conditions
                                 "/api/TermsAndConditions/saveConditions",
                                 "/api/TermsAndConditions/GetById/{id}",
                                 "/api/TermsAndConditions/UpdateById/{id}",
                                 "/api/TermsAndConditions/DeleteById/{id}",                             
                                 //FAQ's
                                 "/FAQ/SaveFaq",
                                 "/FAQ/GetById/{id}",
                                 "/FAQ/UpdateById/{id}",
                                 "/FAQ/DeleteById/{id}",

                                 //Ask For Leave
                                 "/Delivery-boy/AskForLeave/GetAllLeaveRequests",
                                 "/Delivery-boy/AskForLeave/UpdateStatus",
                                 
                                 //Ratings and Reviews
                                 "/Reviews_And_Ratings/restaurant/{merchantId}",
                                 
                                 
                                 
                                 //Merchant Dasobard API's
                                 "/orders/DashBoard/orders/count",
                                 "/orders/DashBoard/GetAllAprovedOrders",
             					"/orders/DashBoard/sales/analytics",
             					"/orders/DashBoard/earnings"
                                 
                					).hasRole("MERCHANT")
                
                
                .requestMatchers(
                					
//                					"/DeliveryBoy/documents/upload/passport",
//                					"/DeliveryBoy/documents/upload/visa",
//                					"/DeliveryBoy/documents/upload/license",
//                					"/DeliveryBoy/documents/upload/vehicleRegistration",
//                					"/DeliveryBoy/documents/verified/{deliveryBoyId}",
                		
                					//Delivery Boy Document Submition
                					"/DeliveryBoy/documents/submit",                	
                					"/DeliveryBoy/documents/GetAllDocumets-deliveryboy",
                					"/DeliveryBoy/documents/GetAllDeliveryBoyDocuments",
                					"/DeliveryBoy/documents/updateDocumentStatus", // this api is for admin
                					"/DeliveryBoy/documents/by-status", //this api is for admin
                					
                					
                					
                					"/DeliveryBoyProfile/SaveDeliveryBoyProfile/{deliveryBoyId}",
                					"/DeliveryBoyProfile/GetAllDeliveryBoyProfiles",   //this api is for admin 
                					"/DeliveryBoyProfile/GetDeliveryBoyProfileById/{id}",
                					"/DeliveryBoyProfile/UpdateDeliveryBoyProfileById/{id}",
                					"/api/DeliveryBoy/ActiveStatus/{id}",
                					"/api/DeliveryBoy/getDeliveryBoysWithAcitve" ,// this api is for admin
                					"/api/DeliveryBoy/submitMobileNumber",
                					
                					//Ask For Leave
                					"/Delivery-boy/AskForLeave/Apply",
                					"/Delivery-boy/AskForLeave/GetAllLeavesByDeliveryBoyId",
                					
                					//Reviews and Ratings
                					"/Reviews_And_Ratings/deliveryboy/{deliveryBoyId}"
                					).hasRole("DELIVERY")
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authenticationProvider(authenticationProvider()) // set auth provider
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder); // important for login
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}

