package jongwon.e_commerce.payment.infrastructure.gateway.toss.dto;

import jongwon.e_commerce.payment.domain.PayRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TossPaymentApproveRequest {

    private String orderId;
    private String paymentKey;
    private long amount;

}
