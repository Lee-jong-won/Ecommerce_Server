package jongwon.e_commerce.payment.application.approve;

import jongwon.e_commerce.payment.domain.result.PayResult;
import jongwon.e_commerce.payment.domain.PayRequest;

public interface PaymentClient {
    PayResult callPayApprovalApi(PayRequest request);
}
