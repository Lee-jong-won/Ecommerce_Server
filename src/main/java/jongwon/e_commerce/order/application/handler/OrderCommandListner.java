package jongwon.e_commerce.order.application.handler;

import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.domain.command.CompletedOrderCommand;
import jongwon.e_commerce.order.domain.command.FailedOrderCommand;
import jongwon.e_commerce.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class OrderCommandListner {

    private final OrderRepository orderRepository;

    @EventListener
    @Transactional
    public void handle(CompletedOrderCommand orderCommand){
        Order order = orderRepository.getById(orderCommand.getOrderId());
        order.paid();
        orderRepository.save(order);
    }

    @EventListener
    @Transactional
    public void handle(FailedOrderCommand orderCommand){
        Order order = orderRepository.getById(orderCommand.getOrderId());
        order.fail();
        orderRepository.save(order);
    }

}
