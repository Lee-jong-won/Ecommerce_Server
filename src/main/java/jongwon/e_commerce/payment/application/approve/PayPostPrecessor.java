package jongwon.e_commerce.payment.application.approve;

import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.domain.OrderItem;
import jongwon.e_commerce.order.domain.command.CompletedOrderCommand;
import jongwon.e_commerce.order.domain.command.FailedOrderCommand;
import jongwon.e_commerce.order.repository.OrderRepository;
import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.repository.PayRequestRepository;
import jongwon.e_commerce.stock.application.StockService;
import jongwon.e_commerce.stock.domain.command.StockDecreaseCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PayPostPrecessor {

    private final PayRequestRepository payRequestRepository;
    private final ApplicationEventPublisher applicationEventPublisher;

    @Transactional
    public void processPaySuccessed(Long payRequestId){
        // 결제 요청 상태 변경
        PayRequest payRequest = payRequestRepository.getById(payRequestId);
        payRequest.complete();
        payRequestRepository.save(payRequest);

        applicationEventPublisher.publishEvent(new CompletedOrderCommand(payRequest.getOrderId()));
        applicationEventPublisher.publishEvent(new StockDecreaseCommand(payRequest.getOrderId()));
    }

    @Transactional
    public void processBusinessFailed(Long payRequestId) {
        PayRequest payRequest = getPayRequestById(payRequestId);
        payRequest.businessFailed();
        payRequestRepository.save(payRequest);

        applicationEventPublisher.publishEvent(new FailedOrderCommand(payRequest.getOrderId()));
    }

    @Transactional
    public void processServerFailed(Long payRequestId){
        PayRequest payRequest = getPayRequestById(payRequestId);
        payRequest.serverFailed();
        payRequestRepository.save(payRequest);

        applicationEventPublisher.publishEvent(new FailedOrderCommand(payRequest.getOrderId()));
    }


    @Transactional
    public void processPGFailed(Long payRequestId){
        PayRequest payRequest = getPayRequestById(payRequestId);
        payRequest.pgFailed();
        payRequestRepository.save(payRequest);

        applicationEventPublisher.publishEvent(new FailedOrderCommand(payRequest.getOrderId()));
    }

    @Transactional
    public void processUnknownOutcome(Long payRequestId) {
        PayRequest payRequest = getPayRequestById(payRequestId);
        payRequest.unknown();
        payRequestRepository.save(payRequest);

        applicationEventPublisher.publishEvent(new FailedOrderCommand(payRequest.getOrderId()));
    }

    private PayRequest getPayRequestById(Long id){
        return payRequestRepository.getById(id);
    }
}
