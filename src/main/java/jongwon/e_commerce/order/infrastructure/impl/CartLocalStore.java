package jongwon.e_commerce.order.infrastructure.impl;

import com.github.benmanes.caffeine.cache.Cache;
import jongwon.e_commerce.common.exception.ResourceNotFoundException;
import jongwon.e_commerce.order.application.cart.CartStore;
import jongwon.e_commerce.order.domain.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Primary
@RequiredArgsConstructor
public class CartLocalStore implements CartStore {

    private final Cache<String, Cart> cartCache;

    @Override
    public void put(String orderId, Cart cart) {
        cartCache.put(orderId, cart);
    }

    @Override
    public Cart get(String orderId) {
        return Optional.ofNullable(cartCache.getIfPresent(orderId)).orElseThrow(
                () -> new ResourceNotFoundException("Local Cache", orderId)
        );
    }

    @Override
    public void evict(String orderId) {
        cartCache.invalidate(orderId);
    }
}
