package com.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ecommerce.service.ProductService;
import com.ecommerce.entity.Product;
import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;
    @GetMapping("/searchPage")
    public String showSearchPage()
    {
        return "search";
    }
    @GetMapping("/searchProducts")
    @ResponseBody
    public List<Product> searchProducts(@RequestParam String keyword) 
    {
        return productService.searchByKeyword(keyword);
    }
}