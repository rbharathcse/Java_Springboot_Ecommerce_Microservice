package com.ecommerce.order.service;

import com.ecommerce.order.repository.CartItemRepository;
import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.model.CartItem;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
    private final CartItemRepository cartItemRepository;
//    private final ProductRepository productRepository;
//    private final UserRepository userRepository;

    public List<CartItem> getCartItems(String userId){
        return cartItemRepository.findByUserId(userId);
    }


    public boolean addToCart(String userId, CartItemRequest request) {
        if (userId == null || userId.isBlank() || request == null) {
            return false;
        }

        if (request.getProductId() == null || request.getQuantity() == null || request.getQuantity() <= 0) {
            return false;
        }


//        Optional<Product> productOpt = productRepository.findById(request.getProductId());
//        if (productOpt.isEmpty()) {
//            return false;
//        }
//
//        Product product = productOpt.get();
//
//        if (product.getStockQuantity() < request.getQuantity()) {
//            return false;
//        }
//
//        Optional<User> user = userRepository.findById(Long.valueOf(userId));
//        if (user.isEmpty()) {
//            return false;
//        }
//
//        User user1 = user.get();

        CartItem existingCartItem = cartItemRepository.findByUserIdAndProductId(userId,request.getProductId());

        if (existingCartItem != null) {
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity());
            existingCartItem.setPrice(BigDecimal.valueOf(1000.00)); // revisit again
            cartItemRepository.save(existingCartItem);
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setProductId(request.getProductId());
            cartItem.setUserId(userId);
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(cartItem);
        }

        return true;
    }

    public boolean deleteItemFromCart(String userId, Long productId) {
          CartItem cartItem =  cartItemRepository.findByUserIdAndProductId(userId,String.valueOf(productId));

        if(cartItem != null){
            cartItemRepository.delete(cartItem);
            return true;
        }
        return false;
    }

    public void clearCart(String userId) {
//        Optional<User> user = userRepository.findById(Long.valueOf(userId));
         cartItemRepository.deleteByUserId(userId);

    }
}