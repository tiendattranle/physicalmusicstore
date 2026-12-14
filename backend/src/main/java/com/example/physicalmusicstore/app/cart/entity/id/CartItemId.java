package com.example.physicalmusicstore.app.cart.entity.id;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable 
public class CartItemId implements Serializable {
    
    @Column(name="cart_id")
    private Long cartId;

    @Column(name="product_id")
    private Long productId;

    public CartItemId() {}

    public CartItemId(Long cartId, Long productId) {
        this.cartId = cartId;
        this.productId = productId;
    }

    public Long getCartId() {
        return this.cartId;
    }

    public void setCartId(Long id) {
        this.cartId = id;
    }

    public Long getProductId() {
        return this.productId;
    }

    public void setProductId(Long id) {
        this.productId = id;
    }

}
