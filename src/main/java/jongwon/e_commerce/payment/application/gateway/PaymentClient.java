package jongwon.e_commerce.payment.application.gateway;

import jongwon.e_commerce.payment.application.gateway.dto.result.PayResult;
import jongwon.e_commerce.payment.domain.PayRequest;

public interface PaymentClient {
    PayResult callPayApprovalApi(PayRequest request);
}
