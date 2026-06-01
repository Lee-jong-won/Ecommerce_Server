package jongwon.e_commerce.payment.infrastructure.gateway.toss.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jongwon.e_commerce.payment.domain.result.PayResult;
import jongwon.e_commerce.payment.domain.result.detail.MobilePaymentDetail;
import jongwon.e_commerce.payment.domain.PayMethod;
import jongwon.e_commerce.payment.exception.UnsupportedPayMethodException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;

@Getter
@AllArgsConstructor
@Builder
public class TossPaymentApproveResponse {

    private PayMethod payMethod;   // 카드
    private OffsetDateTime approvedAt; // 결제 승인 일자
    private String orderName; // 주문 이름
    private long amount; // 결제 금액
    private MobilePhoneDto mobilePhone; // 핸드폰 결제 정보

    public PayResult toDomain(){
        return PayResult.builder().
                payResultCommon(PayResult.PayResultCommon.
                        builder().approvedAt(approvedAt)
                        .payMethod(payMethod).
                        amount(amount).
                        orderName(orderName).
                        build()).
                paymentDetail(extractPayDetail()).
                build();
    }

    @JsonProperty("payMethod")
    public void setPayMethod(String payMethod) {
       switch (payMethod) {
            case "카드" -> this.payMethod = PayMethod.CARD;
            case "계좌이체" -> this.payMethod = PayMethod.TRANSFER;
            case "휴대폰" -> this.payMethod = PayMethod.MOBILE;
            default -> throw new UnsupportedPayMethodException("토스 미지원 수단: " + payMethod);
        };
    }

    private Map<String, Object> extractPayDetail(){
        Map<String, Object> paymentDetailMap = switch (payMethod) {
            case MOBILE -> Optional.ofNullable(mobilePhone.toDomain())
                    .map(MobilePaymentDetail::toMap)
                    .orElseGet(Collections::emptyMap);
            default -> Collections.emptyMap();
        };
        return paymentDetailMap;
    }

    @Getter
    @AllArgsConstructor
    public static class MobilePhoneDto {
        public String customerMobilePhone;
        public String settlementStatus;
        public String receiptUrl;

        private MobilePaymentDetail toDomain(){
            return new MobilePaymentDetail(getCustomerMobilePhone(), getSettlementStatus(), getReceiptUrl());
        }
    }
}

