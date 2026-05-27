package jongwon.e_commerce.payment.application.gateway.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public class PayOrderAttempt {

    // [공통 필드]
    private String cartId;
    private String paymentKey;
    private String pgType;
    private long amount;

    // [나이스 전용 필드] [toDo]

    @Builder
    public PayOrderAttempt(@JsonProperty("paymentKey") String paymentKey,
                           @JsonProperty("cartId")String cartId,
                           @JsonProperty("pgType")String pgType,
                           @JsonProperty("amount")long amount){
        this.paymentKey = paymentKey;
        this.cartId = cartId;
        this.pgType = pgType;
        this.amount = amount;
    }
}
