package jongwon.e_commerce.order.application;

import jongwon.e_commerce.common.application.ClockHolder;
import jongwon.e_commerce.order.application.cart.CartStore;
import jongwon.e_commerce.order.domain.Cart;
import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.domain.OrderItem;
import jongwon.e_commerce.order.domain.OrderStatus;
import jongwon.e_commerce.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderValidator orderValidator;
    private final CartStore cartStore;
    private final ClockHolder clockHolder;

    @Transactional
    public void placeOrder(Long requesterId, String cartId){
        Cart cart = cartStore.get(cartId);
        Order order = mapFrom(requesterId, cartId, cart);
        order.place(orderValidator);
        orderRepository.save(order);
        cartStore.evict(cartId);
    }

    private Order mapFrom(Long requesterId,
                          String orderId,
                          Cart cart){
        return new Order(
                requesterId,
                clockHolder.mills(),
                orderId,
                cart.getCartLineItems().stream().map(this::toOrderItem).collect(Collectors.toList()),
                cart.calculateTotalAmount());
    }

    private OrderItem toOrderItem(Cart.CartLineItem cartLineItem){
        return OrderItem.builder().
                productId(cartLineItem.getProductId()).
                productName(cartLineItem.getProductName()).
                orderPrice(cartLineItem.getOrderPrice()).
                orderQuantity(cartLineItem.getStockQuantity()).build();
    }
}
