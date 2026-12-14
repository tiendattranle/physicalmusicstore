package com.example.physicalmusicstore.app.cart.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.physicalmusicstore.app.cart.entity.CartItem;
import com.example.physicalmusicstore.app.cart.entity.id.CartItemId;

@Repository 
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findAllByCartItemId_CartId(Long id); 
    CartItem findByCartItemId(CartItemId id);   
}
