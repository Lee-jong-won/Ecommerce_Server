package jongwon.e_commerce.mock.stub;

import jongwon.e_commerce.payment.application.gateway.dto.result.PayResult;
import jongwon.e_commerce.payment.application.gateway.dto.PayOrderAttempt;
import jongwon.e_commerce.payment.application.gateway.PaymentClient;
import jongwon.e_commerce.payment.domain.PayRequest;
import org.apache.hc.core5.http.ConnectionRequestTimeoutException;
import org.springframework.web.client.ResourceAccessException;

public class StubPaymentRestApproveClientConnRequestTimeout implements PaymentClient {

    @Override
    public PayResult callPayApprovalApi(PayRequest request) {
        ConnectionRequestTimeoutException connectionRequestTimeoutException = new ConnectionRequestTimeoutException();
        ResourceAccessException resourceAccessException = new ResourceAccessException("I/O Error", connectionRequestTimeoutException);
        throw resourceAccessException;
    }
}
