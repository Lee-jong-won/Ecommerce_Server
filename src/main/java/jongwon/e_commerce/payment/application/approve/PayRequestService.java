package jongwon.e_commerce.payment.application.approve;

import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.repository.OrderRepository;
import jongwon.e_commerce.payment.domain.PGType;
import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.exception.InvalidAmountException;
import jongwon.e_commerce.payment.application.gateway.dto.PayOrderAttempt;
import jongwon.e_commerce.payment.repository.PayRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class PayRequestService {

    private final PayRequestRepository payRequestRepository;
    private final OrderRepository orderRepository;
    private final PayRequestValidator payRequestValidator;

    @Transactional(noRollbackFor = InvalidAmountException.class)
    public PayRequest placePayRequest(PayOrderAttempt attempt){
        Order order = orderRepository.getByOrderId(attempt.getCartId());
        PayRequest payRequest = mapFrom(order.getId(), attempt);
        payRequestValidator.validate(payRequest);
        return payRequestRepository.save(payRequest);
    }

    private PayRequest mapFrom(Long orderId, PayOrderAttempt payOrderAttempt){
        return new PayRequest(orderId, payOrderAttempt.getPaymentKey(), payOrderAttempt.getCartId(),
                PGType.from(payOrderAttempt.getPgType()), payOrderAttempt.getAmount());

    }
}
