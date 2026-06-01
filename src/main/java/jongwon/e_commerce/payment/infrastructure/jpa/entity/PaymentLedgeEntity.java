package jongwon.e_commerce.payment.infrastructure.jpa.entity;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import jongwon.e_commerce.payment.domain.PaymentLedger;
import jongwon.e_commerce.payment.domain.PayMethod;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.Map;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "pay")
public class PaymentLedgeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pay_id")
    private Long payId;

    @Column(name = "pay_method", length = 50)
    @Enumerated(EnumType.STRING)
    private PayMethod payMethod;

    @Column(name = "pay_amount", nullable = false)
    private long payAmount;

    @Column(name = "approved_at")
    private OffsetDateTime approvedAt;

    @Type(JsonType.class)
    @Column(name = "payment_detail", columnDefinition = "json")
    private Map<String, Object> paymentDetail;

    @Column(name = "pay_request_id")
    private Long payRequestId;

    @Column(name = "created_at", nullable = false, updatable = false,
            insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    public static PaymentLedgeEntity from(PaymentLedger paymentLedger){
        PaymentLedgeEntity jpaEntity = new PaymentLedgeEntity();

        jpaEntity.payId = paymentLedger.getId();
        jpaEntity.payMethod = paymentLedger.getPayMethod();
        jpaEntity.payAmount = paymentLedger.getPayAmount();
        jpaEntity.approvedAt = paymentLedger.getApprovedAt();
        jpaEntity.paymentDetail = paymentLedger.getPaymentDetail();
        jpaEntity.payRequestId = paymentLedger.getPayRequestId();

        return jpaEntity;
    }

    public PaymentLedger toModel(){
        return PaymentLedger.builder()
                .id(payId)
                .payMethod(payMethod)
                .payAmount(payAmount)
                .approvedAt(approvedAt)
                .createdAt(createdAt)
                .paymentDetail(paymentDetail)
                .payRequestId(payRequestId)
                .build();
    }
}
