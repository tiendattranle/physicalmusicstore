package com.example.physicalmusicstore.app.cart.facade;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.physicalmusicstore.app.cart.dto.CartItemRequest;
import com.example.physicalmusicstore.app.cart.dto.CartItemResponse;
import com.example.physicalmusicstore.app.cart.dto.CartResponse;
import com.example.physicalmusicstore.app.cart.entity.CartItem;
import com.example.physicalmusicstore.app.cart.service.CartService;
import com.example.physicalmusicstore.app.product.entity.Product;
import com.example.physicalmusicstore.app.product.service.ProductService;

@Service
public class CartFacade {
    
    private final CartService cartService;
    private final ProductService productService;

    public CartFacade(
        CartService cartService,
        ProductService productService
    ) {
        this.cartService = cartService;
        this.productService = productService;
    }

    public CartResponse getByUserId(Long id) {
        List<CartItemResponse> items 
                    = this.cartService.getByUserId(id)
                                      .stream()
                                      .map(item -> new CartItemResponse(item))
                                      .toList();
        return new CartResponse(id, (long) items.size(), items);
    }

    public CartResponse addItem(CartItemRequest request) {
        Product product = this.productService.getById(request.productId());

        CartItem item = this.cartService.addItem(request, product);
        
        return new CartResponse(
            item.getCartId(),
            1L,
            List.of(new CartItemResponse(item))
        );
    }

    public CartResponse editItem(CartItemRequest request) {
        CartItem item = this.cartService.editItem(request);
        
        return new CartResponse(
            item.getCartId(),
            1L,
            List.of(new CartItemResponse(item))
        );
    }

    public CartResponse deleteItem(CartItemRequest request) {
        CartItem item = this.cartService.deleteItem(request);
        
        return new CartResponse(
            item.getCartId(),
            1L,
            List.of(new CartItemResponse(item))
        );
    }
}
