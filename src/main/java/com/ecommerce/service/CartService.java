package com.ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.Cart;
import com.ecommerce.entity.User;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.UserRepository;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private UserRepository userRepo;

    public Cart addToCart(Long userId, Cart cart)
    {
        if(userId == null) 
        	throw new RuntimeException("User not logged in");
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        cart.setUser(user);
        return cartRepo.save(cart);
    }

    public List<Cart> getCartItems(User user) 
    {
        if(user == null || user.getId() == null) 
        	return List.of();

        User u = userRepo.findById(user.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartRepo.findByUser(u);
    }

    public void removeFromCart(Long cartId, Long userId) {
        Cart cart = cartRepo.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        if (!cart.getUser().getId().equals(userId)) {
            throw new RuntimeException("You cannot remove this item");
        }

        cartRepo.delete(cart);
    }

    public void clearCart(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Cart> items = cartRepo.findByUser(user);
        cartRepo.deleteAll(items);
    }
}