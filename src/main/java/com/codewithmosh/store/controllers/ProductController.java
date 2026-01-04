package com.codewithmosh.store.controllers;

import java.util.List;
import com.codewithmosh.store.mappers.ProductMapperImpl;
import com.codewithmosh.store.repositories.ProductRepository;

import lombok.AllArgsConstructor;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codewithmosh.store.dtos.ProductDto;
import com.codewithmosh.store.entities.Product;
import com.codewithmosh.store.mappers.ProductMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@AllArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductMapperImpl productMapperImpl;

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @GetMapping
    public List<ProductDto> getAllProducts(
        @RequestParam (required = false, name = "categoryId") Byte categoryId
    ) {

        List <Product> products;
        if (categoryId != null) 
            products = productRepository.findByCategoryId(categoryId);
        else 
            products = productRepository.findAllWithCategory();
        

        return productRepository.findAll().stream()
                .map(productMapper::toDto).toList();

    }
}
