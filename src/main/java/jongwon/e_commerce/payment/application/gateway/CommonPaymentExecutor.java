package jongwon.e_commerce.payment.application.gateway;

import jongwon.e_commerce.payment.application.gateway.dto.result.PayResult;
import jongwon.e_commerce.payment.domain.PGType;
import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.application.gateway.exhandler.AbstractPayExceptionTranslator;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.client.RestClientException;

@Builder
@Slf4j
public class CommonPaymentExecutor implements PaymentExecutor {

    private final PaymentClient paymentClient;
    private final AbstractPayExceptionTranslator exceptionTranslator;
    private final PGType pgType;

    public CommonPaymentExecutor(PaymentClient paymentClient,
                                 AbstractPayExceptionTranslator exceptionTranslator,
                                 PGType pgType) {
        this.paymentClient = paymentClient;
        this.exceptionTranslator = exceptionTranslator;
        this.pgType = pgType;
    }

    @Override
    public PayResult executePayApprove(PayRequest request) {
        try {
            PayResult result = paymentClient.callPayApprovalApi(request);
            return result;
        } catch (RestClientException e) {
            throw exceptionTranslator.translate(e);
        }
    }

    @Override
    public boolean supports(PGType pgType) {
        return this.pgType == pgType;
    }
}
