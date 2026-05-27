package jongwon.e_commerce.payment.application.gateway;

import jongwon.e_commerce.payment.domain.PGType;
import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.application.gateway.dto.result.PayResult;

public interface PaymentExecutor {
    boolean supports(PGType pgType);
    PayResult executePayApprove(PayRequest payRequest);
}
