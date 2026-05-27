package jongwon.e_commerce.mock.stub;

import jongwon.e_commerce.payment.application.gateway.dto.result.PayResult;
import jongwon.e_commerce.payment.application.gateway.dto.PayOrderAttempt;
import jongwon.e_commerce.payment.application.gateway.PaymentClient;
import jongwon.e_commerce.payment.application.gateway.dto.PayResultResponseMapper;
import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.infrastructure.toss.dto.TossPaymentApproveResponse;

public class StubPaymentRestApproveClientNormal implements PaymentClient {

    @Override
    public PayResult callPayApprovalApi(PayRequest request) {
        return PayResultResponseMapper.from(TossPaymentApproveResponse.builder().
                method("휴대폰").
                approvedAt("2024-02-13T12:18:14+09:00").
                orderName("주문-1").
                amount(10000L).
                mobilePhone(new TossPaymentApproveResponse.MobilePhoneDto(
                        "01012345678",
                        "SETTLED",
                        "http://receipt.url"
                )).build());
    }


}
