package jongwon.e_commerce.payment.domain;

import jongwon.e_commerce.payment.application.gateway.dto.result.PayResult;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.Map;

@Getter
public class PaymentLedger {

    private Long id;
    private PayMethod payMethod;
    private long payAmount;
    private Long payRequestId;
    private OffsetDateTime approvedAt;
    private Map<String, Object> paymentDetail;
    private long createdAt;

    public PaymentLedger(PayMethod payMethod,
                         long payAmount,
                         Long payRequestId,
                         OffsetDateTime approvedAt,
                         Map<String, Object> paymentDetail,
                         long createdAt){
        this(null, payMethod, payAmount, payRequestId, approvedAt, paymentDetail, createdAt);
    }

    @Builder
    public PaymentLedger(Long id,
                         PayMethod payMethod,
                         long payAmount,
                         Long payRequestId,
                         OffsetDateTime approvedAt,
                         Map<String, Object> paymentDetail,
                         long createdAt) {
        this.id = id;
        this.payMethod = payMethod;
        this.payAmount = payAmount;
        this.payRequestId = payRequestId;
        this.approvedAt = approvedAt;
        this.paymentDetail = paymentDetail;
        this.createdAt = createdAt;
    }
}
