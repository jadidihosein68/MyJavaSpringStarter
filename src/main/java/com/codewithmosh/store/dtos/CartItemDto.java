package com.codewithmosh.store.dtos;

import java.math.BigDecimal;

import jakarta.persistence.criteria.CriteriaBuilder.In;
import lombok.Data;
@Data
public class CartItemDto {

    private CartProductDto product;
    private int quantity;
    private BigDecimal totalPrice;

}
