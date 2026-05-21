package jongwon.e_commerce.order.application.cart;

import jongwon.e_commerce.order.domain.Cart;

public interface CartStore {

    public void put(String orderId, Cart cart);
    public Cart get(String orderId);
    public void evict(String orderId);
}
