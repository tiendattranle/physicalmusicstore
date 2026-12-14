package com.example.physicalmusicstore.app.cart.entity;

import com.example.physicalmusicstore.app.cart.entity.id.CartItemId;
import com.example.physicalmusicstore.app.product.entity.Product;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity 
@Table(name="cartitems")
public class CartItem {
    
    @EmbeddedId
    private CartItemId cartItemId;

    @ManyToOne
    @MapsId("cartId")
    @JoinColumn(name="cart_id", referencedColumnName="id")
    private Cart cart;

    @ManyToOne 
    @MapsId("productId")
    @JoinColumn(name="product_id", referencedColumnName="id")
    private Product product;

    private Integer pieces;

    public CartItem() {}

    public CartItem(Cart cart, Product product, Integer pieces) {
        this.cartItemId = new CartItemId(cart.getId(), product.getId());
        this.cart = cart;
        this.product = product;
        this.pieces = pieces;
    }

    public Long getCartId() {
        return this.cartItemId.getCartId();
    }

    public Long getProductId() {
        return this.cartItemId.getProductId();
    }

    public Cart getCart() {
        return this.cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
        this.cartItemId.setCartId(cart.getId());
    }

    public Product getProduct() {
        return this.product;
    }

    public void setProduct(Product product) {
        this.product = product;
        this.cartItemId.setProductId(product.getId());
    }

    public Integer getPieces() {
        return this.pieces;
    }

    public void setPieces(Integer pieces) {
        this.pieces = pieces;
    }
}
