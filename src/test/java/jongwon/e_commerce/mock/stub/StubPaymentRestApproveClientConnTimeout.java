package jongwon.e_commerce.mock.stub;

import jongwon.e_commerce.payment.application.gateway.dto.result.PayResult;
import jongwon.e_commerce.payment.application.gateway.dto.PayOrderAttempt;
import jongwon.e_commerce.payment.application.gateway.PaymentClient;
import jongwon.e_commerce.payment.domain.PayRequest;
import org.springframework.web.client.ResourceAccessException;

import java.net.SocketTimeoutException;

public class StubPaymentRestApproveClientConnTimeout implements PaymentClient {
    @Override
    public PayResult callPayApprovalApi(PayRequest request) {
        SocketTimeoutException cause = new SocketTimeoutException("connect timed out");
        ResourceAccessException ex = new ResourceAccessException("I/O error", cause);
        throw ex;
    }
}
