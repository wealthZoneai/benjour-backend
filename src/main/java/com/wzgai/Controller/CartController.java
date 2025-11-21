package com.wzgai.Controller;
 
import com.wzgai.DTO.ApiResponse;

import com.wzgai.DTO.CartDTO;

import com.wzgai.Service.CartService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
 
@RestController

@RequestMapping("/Cart")

@RequiredArgsConstructor

public class CartController {
 
    private final CartService cartService;
 
    @PostMapping("/add")

    public ResponseEntity<ApiResponse<CartDTO>> addToCart(

            @RequestParam Long customerId,

            @RequestParam Long menuItemId,

            @RequestParam(defaultValue = "1") Integer quantity) {
 
        CartDTO cart = cartService.addToCart(customerId, menuItemId, quantity);

        return ResponseEntity.ok(ApiResponse.<CartDTO>builder()

                .success(true)

                .message("Item added to cart successfully")

                .data(cart)

                .build());

    }
 
    

    @PutMapping("/update")

    public ResponseEntity<ApiResponse<CartDTO>> updateQuantity(

            @RequestParam Long customerId,

            @RequestParam Long menuItemId,

            @RequestParam Integer quantity) {
 
        CartDTO cart = cartService.updateQuantity(customerId, menuItemId, quantity);

        return ResponseEntity.ok(ApiResponse.<CartDTO>builder()

                .success(true)

                .message("Quantity updated successfully")

                .data(cart)

                .build());

    }
 
   

    @DeleteMapping("/remove")

    public ResponseEntity<ApiResponse<CartDTO>> removeItem(

            @RequestParam Long customerId,

            @RequestParam Long menuItemId) {
 
        CartDTO cart = cartService.removeItem(customerId, menuItemId);

        return ResponseEntity.ok(ApiResponse.<CartDTO>builder()

                .success(true)

                .message("Item removed successfully")

                .data(cart)

                .build());

    }
 
    

    @DeleteMapping("/clear")

    public ResponseEntity<ApiResponse<String>> clearCart(@RequestParam Long customerId) {

        cartService.clearCart(customerId);

        return ResponseEntity.ok(ApiResponse.<String>builder()

                .success(true)

                .message("Cart cleared successfully")

                .data("Cart is empty")

                .build());

    }
 
   

    @GetMapping("/get")

    public ResponseEntity<ApiResponse<CartDTO>> getCart(@RequestParam Long customerId) {

        CartDTO cart = cartService.getCart(customerId);

        return ResponseEntity.ok(ApiResponse.<CartDTO>builder()

                .success(true)

                .message("Cart fetched successfully")

                .data(cart)

                .build());

    }

}

 