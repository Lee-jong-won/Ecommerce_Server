package jongwon.e_commerce.payment.infrastructure.gateway;

import jongwon.e_commerce.payment.application.approve.PaymentClient;
import jongwon.e_commerce.payment.domain.result.PayResult;
import jongwon.e_commerce.payment.domain.PayRequest;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.retry.RetryOperations;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;

@Component
@Primary
public class CommonPaymentExecutor implements PaymentClient {

    private final PaymentClient delegate;
    private final AbstractPayExceptionTranslator exceptionTranslator;
    private final RetryOperations retryOperations;

    public CommonPaymentExecutor(@Qualifier("tossPaymentClient") PaymentClient delegate,
                                 @Qualifier("tossExceptionTranslator") AbstractPayExceptionTranslator exceptionTranslator,
                                 @Qualifier("tossRetryTemplate") RetryOperations retryOperations) {
        this.delegate = delegate;
        this.exceptionTranslator = exceptionTranslator;
        this.retryOperations = retryOperations;
    }

    @Override
    public PayResult callPayApprovalApi(PayRequest request) {
        try {
            return retryOperations.execute(context -> delegate.callPayApprovalApi(request));
        } catch (RestClientException e) {
            throw exceptionTranslator.translate(e);
        }
    }
}
