package jongwon.e_commerce.payment.infrastructure.gateway.toss;

import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.application.approve.PaymentClient;
import jongwon.e_commerce.payment.domain.result.PayResult;
import jongwon.e_commerce.payment.infrastructure.gateway.toss.dto.TossPaymentApproveRequest;
import jongwon.e_commerce.payment.infrastructure.gateway.toss.dto.TossPaymentApproveResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component("tossPaymentClient")
public class TossPayClient implements PaymentClient {

    private final RestClient restClient;

    public TossPayClient(@Qualifier("tossRestClient") RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public PayResult callPayApprovalApi(PayRequest request) {
        TossPaymentApproveRequest tossRequest = new TossPaymentApproveRequest(
                request.getTid(),
                request.getPaymentKey(),
                request.getPayAmount());

        TossPaymentApproveResponse response =
                restClient.post()
                        .uri("/payments/confirm")
                        .header("Idempotency-Key", generateIdempotencyKey(request.getTid()))
                        .body(tossRequest)
                        .retrieve()
                        .body(TossPaymentApproveResponse.class);

        return response.toDomain();
    }

    private String generateIdempotencyKey(String baseKey) {
        return baseKey;
    }
}
