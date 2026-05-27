package jongwon.e_commerce.payment.application.approve;

import jongwon.e_commerce.common.application.ClockHolder;
import jongwon.e_commerce.order.application.OrderStockProcessor;
import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.repository.OrderRepository;
import jongwon.e_commerce.payment.domain.PaymentLedger;
import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.application.gateway.dto.result.PayResult;
import jongwon.e_commerce.payment.repository.PayRequestRepository;
import jongwon.e_commerce.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaySuccessHandler {

    private final OrderStockProcessor orderStockProcessor;
    private final OrderRepository orderRepository;
    private final PayRequestRepository payRequestRepository;
    private final PaymentRepository paymentRepository;
    private final ClockHolder clockHolder;

    @Transactional
    public void process(Long payRequestId, PayResult result) {
        // 결제 요청 상태 변경
        PayRequest payRequest = payRequestRepository.getById(payRequestId);
        payRequest.complete();
        payRequestRepository.save(payRequest);

        // 결제 결과 영속화
        PaymentLedger paymentLedger = mapFrom(payRequestId, result);
        paymentRepository.save(paymentLedger);

        // 주문 상태 변경
        Order order = orderRepository.getById(payRequest.getOrderId());
        order.paid();
        orderRepository.save(order);

        // 재고 감소
        orderStockProcessor.deductStockOf(order);
    }

    private PaymentLedger mapFrom(Long payRequestId, PayResult payResult){

        PayResult.PayResultCommon payResultCommon = payResult.getPayResultCommon();
        Map<String, Object> paymentDetail = payResult.getPaymentDetail();

        return new PaymentLedger(
                payResultCommon.getPayMethod(),
                payResultCommon.getAmount(),
                payRequestId,
                payResultCommon.getApprovedAt(),
                paymentDetail,
                clockHolder.mills());
    }

}
