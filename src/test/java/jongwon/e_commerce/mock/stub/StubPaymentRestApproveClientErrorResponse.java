package jongwon.e_commerce.mock.stub;

import jongwon.e_commerce.payment.application.gateway.dto.PayOrderAttempt;
import jongwon.e_commerce.payment.application.gateway.PaymentClient;
import jongwon.e_commerce.payment.application.gateway.dto.result.PayResult;
import jongwon.e_commerce.payment.domain.PayRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestClientResponseException;

import java.nio.charset.StandardCharsets;

public class StubPaymentRestApproveClientErrorResponse implements PaymentClient {

    @Override
    public PayResult callPayApprovalApi(PayRequest request) {
        String body = """
        {
            "code" : "INVALID_REJECT_CARD",
            "message" : "잘못된 카드 정보입니다."
        }
        """;

        RestClientResponseException exception =
                new RestClientResponseException(
                        "BAD_REQUEST",   // message
                        400,                      // rawStatusCode
                        "BAD_REQUEST",  // statusText
                        HttpHeaders.EMPTY,        // headers
                        body.getBytes(StandardCharsets.UTF_8), // response body
                        StandardCharsets.UTF_8    // charset
                );

        throw exception;
    }

}
