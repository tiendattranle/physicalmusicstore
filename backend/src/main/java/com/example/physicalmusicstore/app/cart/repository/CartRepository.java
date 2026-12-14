package com.example.physicalmusicstore.app.cart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.physicalmusicstore.app.cart.entity.Cart;

@Repository 
public interface CartRepository extends JpaRepository<Cart, Long> {

    Cart findByUser_Id(Long id);
}
