package jongwon.e_commerce.payment.infrastructure.toss;

import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.application.gateway.PaymentClient;
import jongwon.e_commerce.payment.application.gateway.dto.PayResultResponseMapper;
import jongwon.e_commerce.payment.application.gateway.dto.result.PayResult;
import jongwon.e_commerce.payment.infrastructure.toss.dto.TossPaymentApproveRequest;
import jongwon.e_commerce.payment.infrastructure.toss.dto.TossPaymentApproveResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.retry.RetryOperations;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component("tossPaymentClient")
public class TossPayClient implements PaymentClient {

    private final RestClient restClient;
    private final RetryOperations payApproveRetryOperation;

    public TossPayClient(@Qualifier("tossRestClient") RestClient restClient,
                         @Qualifier("tossRetryTemplate") RetryOperations retryOperations) {
        this.restClient = restClient;
        this.payApproveRetryOperation = retryOperations;
    }

    @Override
    public PayResult callPayApprovalApi(PayRequest request) {
        TossPaymentApproveRequest tossRequest = TossPaymentApproveRequest.from(request);

        TossPaymentApproveResponse response = payApproveRetryOperation.execute(context ->
                restClient.post()
                        .uri("/payments/confirm")
                        .header("Idempotency-Key", generateIdempotencyKey(request.getTid()))
                        .body(tossRequest)
                        .retrieve()
                        .body(TossPaymentApproveResponse.class)
        );

        return PayResultResponseMapper.from(response);
    }

    private String generateIdempotencyKey(String baseKey) {
        return baseKey;
    }
}
