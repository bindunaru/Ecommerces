package com.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.entity.Address;
import com.ecommerce.entity.User;
import com.ecommerce.service.AddressService;
import com.ecommerce.service.CartService;
import com.ecommerce.service.UserService;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import java.util.Optional;

@Controller
public class CartController 
{
    @Autowired 
    private UserService userService;
    @Autowired 
    private AddressService addressService;
    @Autowired
    private CartService cartService;

    @GetMapping("/search")
    public String searchPage() 
    {
    	return "search";
    }
    @GetMapping("/cartPage")
    public String showCartPage(HttpSession session, Model model)
    {
        Long userId = (Long) session.getAttribute("userId");
        if(userId == null) return "redirect:/login";
        User user = userService.getUserById(userId);
        model.addAttribute("cartItems", cartService.getCartItems(user));
        return "cart";
    }
    @GetMapping("/address")
    public String showAddressPage(HttpSession session, Model model,
                   @RequestParam(value="newAddress", required=false) Boolean newAddress) 
    {
        Long userId = (Long) session.getAttribute("userId");
        if(userId == null)
        	return "redirect:/login";
        User user = userService.getUserById(userId);
        List<Address> addresses = addressService.getAddressesByUser(user);
        Address addressToShow;
        if (newAddress != null && newAddress)
        {
          addressToShow = new Address();
        } 
        else if (!addresses.isEmpty()) 
        {
            addressToShow = addresses.get(addresses.size() - 1);
        } 
        else 
        {
            addressToShow = new Address();
        }
        model.addAttribute("user", user);
        model.addAttribute("addresses", addresses);
        model.addAttribute("address", addressToShow);
        return "address";
    }
    @PostMapping("/address")
    public String saveAddress(@ModelAttribute Address address, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if(userId == null) 
        	return "redirect:/login";
        User user = userService.getUserById(userId);
        address.setUser(user);
        addressService.saveAddress(address);
        return "redirect:/payment";
    }

    @GetMapping("/payment")
    public String showPaymentPage(HttpSession session)
    {
    	return "payment"; 
    }

    @PostMapping("/delivery")
    public String deliveryPage(HttpSession session) 
    {
    	return "success"; 
    }
}