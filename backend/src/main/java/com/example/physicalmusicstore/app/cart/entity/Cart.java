package com.example.physicalmusicstore.app.cart.entity;

import com.example.physicalmusicstore.app.user.entity.User;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name="carts")
public class Cart {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @OneToOne 
    @JoinColumn(name="user_id", referencedColumnName="id")
    private User user;

    public Cart() {}
    
    public Cart(User user) {
        this.user = user;
    }

    public Long getId() {
        return this.id;
    }

    public User getUser() {
        return this.user;
    }

}
