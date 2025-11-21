package com.wzgai.Service;
 
import java.math.BigDecimal;

import java.util.ArrayList;

import java.util.List;

import java.util.Optional;

import java.util.stream.Collectors;
 
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
 
import com.wzgai.DTO.CartDTO;

import com.wzgai.DTO.CartItemDTO;

import com.wzgai.Entity.Cart;

import com.wzgai.Entity.CartItem;

import com.wzgai.Entity.Customer;

import com.wzgai.Entity.MenuItem;

import com.wzgai.Repository.CartItemRepository;

import com.wzgai.Repository.CartRepository;

import com.wzgai.Repository.CustomerRepository;

import com.wzgai.Repository.MenuItemRepository;
 
import lombok.RequiredArgsConstructor;
 
@Service

@RequiredArgsConstructor

@Transactional

public class CartService {
 
    private final CartRepository cartRepository;

    private final MenuItemRepository menuItemRepository;

    private final CustomerRepository customerRepository;

    private final CartItemRepository cartItemRepository;
 
    private Cart getOrCreateCart(Long customerId) {

        Customer customer = customerRepository.findById(customerId)

                .orElseThrow(() -> new RuntimeException("Customer not found"));
 
        return cartRepository.findByCustomerId(customer)

                .orElseGet(() -> {

                    Cart newCart = Cart.builder()

                            .customerId(customer)

                            .totalAmount(BigDecimal.ZERO)

                            .cartItems(new ArrayList<>())

                            .build();

                    return cartRepository.save(newCart);

                });

    }
 
    

        public CartDTO addToCart(Long customerId, Long menuItemId, Integer quantity) {

        Customer customer = customerRepository.findById(customerId)

                .orElseThrow(() -> new RuntimeException("Customer not found"));
 
        Cart cart = getOrCreateCart(customer.getId());

        MenuItem item = menuItemRepository.findById(menuItemId)

                .orElseThrow(() -> new RuntimeException("Menu item not found"));
 
        Optional<CartItem> existing = cart.getCartItems().stream()

                .filter(ci -> ci.getMenuItem().getId().equals(menuItemId))

                .findFirst();
 
        if (existing.isPresent()) {

            existing.get().setQuantity(existing.get().getQuantity() + quantity);

        } else {

            CartItem newItem = CartItem.builder()

                    .cart(cart)

                    .menuItem(item)

                    .quantity(quantity)

                    .price(item.getPrice())

                    .build();

            cart.getCartItems().add(newItem);

        }
 
        cart.recalculateTotal();

        cartRepository.save(cart);
 
        return convertToDTO(cart);

    }
 
    public CartDTO updateQuantity(Long customerId, Long menuItemId, Integer quantity) {

        Customer customer = customerRepository.findById(customerId)

                .orElseThrow(() -> new RuntimeException("Customer not found"));
 
        Cart cart = getOrCreateCart(customer.getId());
 
        cart.getCartItems().stream()

                .filter(ci -> ci.getMenuItem().getId().equals(menuItemId))

                .findFirst()

                .ifPresent(ci -> ci.setQuantity(quantity));
 
        cart.recalculateTotal();

        cartRepository.save(cart);

        return convertToDTO(cart);

    }
 
    public CartDTO removeItem(Long customerId, Long menuItemId) {

        Customer customer = customerRepository.findById(customerId)

                .orElseThrow(() -> new RuntimeException("Customer not found"));
 
        Cart cart = getOrCreateCart(customer.getId());
 
        cart.getCartItems().removeIf(ci -> ci.getMenuItem().getId().equals(menuItemId));

        cart.recalculateTotal();

        cartRepository.save(cart);
 
        return convertToDTO(cart);

    }
 
    public void clearCart(Long customerId) {

        Customer customer = customerRepository.findById(customerId)

                .orElseThrow(() -> new RuntimeException("Customer not found"));
 
        cartRepository.findByCustomerId(customer)

                .ifPresent(cartRepository::delete);

    }
 
    public CartDTO getCart(Long customerId) {

        Customer customer = customerRepository.findById(customerId)

                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Cart cart = getOrCreateCart(customer.getId());

        return convertToDTO(cart);

    }
 
    private CartDTO convertToDTO(Cart cart) {

        List<CartItemDTO> items = cart.getCartItems().stream()

                .map(ci -> CartItemDTO.builder()

                        .menuItemId(ci.getMenuItem().getId())

                        .itemName(ci.getMenuItem().getItemName())

                        .imageUrl(ci.getMenuItem().getImageUrl())

                        .quantity(ci.getQuantity())

                        .price(ci.getPrice())

                        .subTotal(ci.getSubTotal())

                        .build())

                .collect(Collectors.toList());
 
        return CartDTO.builder()

                .cartId(cart.getId())

                .customerId(cart.getCustomerId().getId())

                .totalAmount(cart.getTotalAmount())

                .items(items)

                .build();

    }

}

 