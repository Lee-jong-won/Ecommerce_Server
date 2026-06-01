package jongwon.e_commerce.cart.repository;

import jongwon.e_commerce.cart.domain.Cart;

public interface CartStore {

    public void put(String orderId, Cart cart);
    public Cart get(String orderId);
    public void evict(String orderId);
}
