package jongwon.e_commerce.payment.infrastructure.toss.dto;

import jongwon.e_commerce.payment.domain.PayRequest;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TossPaymentApproveRequest {

    private String orderId;
    private String paymentKey;
    private long amount;

    public static TossPaymentApproveRequest from(PayRequest request){
        return TossPaymentApproveRequest.
                builder().
                paymentKey(request.getPaymentKey()).
                orderId(request.getTid()).
                amount(request.getPayAmount()).
                build();
    }

}
