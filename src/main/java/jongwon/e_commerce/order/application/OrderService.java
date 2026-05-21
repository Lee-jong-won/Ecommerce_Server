package jongwon.e_commerce.order.application;

import jongwon.e_commerce.order.domain.Cart;
import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.domain.OrderItem;
import jongwon.e_commerce.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderValidator orderValidator;

    @Transactional
    public void placeOrder(Long requesterId,
                           String orderId,
                           Cart cart){
        Order order = mapFrom(requesterId, orderId, cart);
        order.place(orderValidator);
        orderRepository.save(order);
    }

    private Order mapFrom(Long requesterId,
                          String orderId,
                          Cart cart){
        return Order.builder().
                memberId(requesterId).
                orderedAt(LocalDateTime.now()).
                orderId(orderId).orderItems(cart.getCartLineItems().
                        stream().map(this::toOrderItem).collect(Collectors.toList())).
                orderName(cart.getOrderName()).build();
    }

    private OrderItem toOrderItem(Cart.CartLineItem cartLineItem){
        return OrderItem.builder().
                productId(cartLineItem.getProductId()).
                productName(cartLineItem.getProductName()).
                orderPrice(cartLineItem.getOrderPrice()).
                orderQuantity(cartLineItem.getStockQuantity()).build();
    }
}
