package jongwon.e_commerce.order.controller.response;

import lombok.Builder;
import lombok.Getter;

import java.util.Map;

@Builder
@Getter
public class CartResponse {

    private String cartId;
    private int totalAmount;

    public static CartResponse from(Map.Entry<String, Integer> cartInfo){
        return CartResponse.
                builder().
                cartId(cartInfo.getKey()).
                totalAmount(cartInfo.getValue()).
                build();
    }

}
