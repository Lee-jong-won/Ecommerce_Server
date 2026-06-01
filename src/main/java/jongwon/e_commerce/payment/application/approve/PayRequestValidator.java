package jongwon.e_commerce.payment.application.approve;

import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.repository.OrderRepository;
import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.exception.InvalidAmountException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class PayRequestValidator {

    private final OrderRepository orderRepository;

    public void validate(PayRequest payRequest) { validate(payRequest, getOrder(payRequest)); }
    void validate(PayRequest payRequest, Order order){
        if(payRequest.getPayAmount() != order.getTotalAmount()) {
            order.fail();
            orderRepository.save(order);
            throw new InvalidAmountException();
        }
    }

    private Order getOrder(PayRequest payRequest){
        return orderRepository.getById(payRequest.getOrderId());
    }
}
