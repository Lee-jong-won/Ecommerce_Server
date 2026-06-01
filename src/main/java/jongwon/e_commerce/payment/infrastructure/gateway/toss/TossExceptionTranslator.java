package jongwon.e_commerce.payment.infrastructure.gateway.toss;

import jongwon.e_commerce.payment.infrastructure.gateway.PaymentErrorResponseHandler;
import jongwon.e_commerce.payment.infrastructure.gateway.AbstractPayExceptionTranslator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("tossExceptionTranslator")
@Slf4j
public class TossExceptionTranslator extends AbstractPayExceptionTranslator {
    private final PaymentErrorResponseHandler tossErrorResponseHandler;

    public TossExceptionTranslator(
            @Qualifier("tossErrorResponseHandler") TossErrorResponseHandler tossErrorResponseHandler) {
        this.tossErrorResponseHandler = tossErrorResponseHandler;
    }

    @Override
    protected PaymentErrorResponseHandler getErrorResponseHandler() {
        return this.tossErrorResponseHandler;
    }

}
