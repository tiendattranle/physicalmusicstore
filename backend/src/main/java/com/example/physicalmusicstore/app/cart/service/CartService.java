package com.example.physicalmusicstore.app.cart.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.physicalmusicstore.app.cart.dto.CartItemRequest;
import com.example.physicalmusicstore.app.cart.entity.Cart;
import com.example.physicalmusicstore.app.cart.entity.CartItem;
import com.example.physicalmusicstore.app.cart.entity.id.CartItemId;
import com.example.physicalmusicstore.app.cart.repository.CartItemRepository;
import com.example.physicalmusicstore.app.cart.repository.CartRepository;
import com.example.physicalmusicstore.app.product.entity.Product;
import com.example.physicalmusicstore.app.user.entity.User;
import com.example.physicalmusicstore.exception.BadRequestException;
import com.example.physicalmusicstore.exception.ConflictException;
import com.example.physicalmusicstore.exception.NotFoundException;

@Service 
public class CartService {
    
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    public CartService(CartRepository cartRepository, CartItemRepository cartItemRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
    }

    public List<CartItem> getByUserId(Long id) {
        Cart cart = this.cartRepository.findByUser_Id(id);

        return this.cartItemRepository.findAllByCartItemId_CartId(cart.getId());
    }

    public Cart createCart(User user) {
        Cart cart = this.cartRepository.findByUser_Id(user.getId());

        if (cart != null) throw new ConflictException("Cart overlap found");

        cart = new Cart(user);

        return this.cartRepository.save(cart);
    }

    public CartItem addItem(CartItemRequest request, Product product) {
        CartItemId itemId = new CartItemId(request.cartId(), request.productId());
        CartItem item = this.cartItemRepository.findByCartItemId(itemId);

        if (item != null) throw new ConflictException("");

        Cart cart = this.cartRepository.findById(request.cartId())
            .orElseThrow(() -> new NotFoundException("Cart cannot found"));

        return this.cartItemRepository.save(
            new CartItem(cart, product, request.pieces())
        );
    }

    public CartItem editItem(CartItemRequest request) {
        if (request.pieces() > 4) throw new BadRequestException("Number of pieces exceeds maximum value");

        CartItem item = this.cartItemRepository.findByCartItemId(
            new CartItemId(request.cartId(), request.productId())
        );

        if (item == null) throw new NotFoundException("Item cannot found");

        item.setPieces(request.pieces());

        return this.cartItemRepository.save(item);
    }

    public CartItem deleteItem(CartItemRequest request) {
        CartItemId itemId = new CartItemId(request.cartId(), request.productId());
        CartItem item = this.cartItemRepository.findByCartItemId(itemId);

        this.cartItemRepository.delete(item);

        return item;
    }
}
