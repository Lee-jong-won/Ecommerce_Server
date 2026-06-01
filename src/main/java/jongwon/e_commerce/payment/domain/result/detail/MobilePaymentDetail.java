package jongwon.e_commerce.payment.domain.result.detail;

import lombok.RequiredArgsConstructor;

import java.util.Map;

@RequiredArgsConstructor
public class MobilePaymentDetail {

    private final String mobilePhoneNumber;
    private final String settlementStatus;
    private final String receiptUrl;

    public Map<String, Object> toMap(){
        return Map.of("phoneNumber", mobilePhoneNumber,
                "settlementStatus", settlementStatus,
                "receiptUrl", receiptUrl);
    }
}
