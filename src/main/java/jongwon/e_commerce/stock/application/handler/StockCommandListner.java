package jongwon.e_commerce.stock.application.handler;

import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.domain.OrderItem;
import jongwon.e_commerce.order.repository.OrderRepository;
import jongwon.e_commerce.stock.application.StockService;
import jongwon.e_commerce.stock.domain.command.StockDecreaseCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class StockCommandListner {

    private final OrderRepository orderRepository;
    private final StockService stockService;

    @EventListener
    @Transactional
    public void handle(StockDecreaseCommand stockDecreaseCommand){
        Order order = orderRepository.getById(stockDecreaseCommand.getOrderId());
        for(OrderItem orderItem : order.getOrderItems()){
            stockService.decreaseStock(orderItem.getProductId(), orderItem.getOrderQuantity());
        }
    }

}
