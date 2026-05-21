package jongwon.e_commerce.order.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
public class CartCreate {
    private final String orderName;
    private final List<CartLineItemCreate> cartLineItemCreates;

    @Builder
    public CartCreate(@JsonProperty("orderName")String orderName,
                @JsonProperty("cartLineItemCreates") List<CartLineItemCreate> cartLineItemCreates
    ){
        this.orderName = orderName;
        this.cartLineItemCreates = cartLineItemCreates;
    }

    @Getter
    public static class CartLineItemCreate {

        private Long productId;
        private String productName;
        private int orderPrice;
        private int stockQuantity;

        @Builder
        public CartLineItemCreate(
                @JsonProperty("productId") Long productId,
                @JsonProperty("productName") String productName,
                @JsonProperty("orderPrice") int orderPrice,
                @JsonProperty("stockQuantity") int stockQuantity){
            this.productId = productId;
            this.productName = productName;
            this.orderPrice = orderPrice;
            this.stockQuantity = stockQuantity;
        }
    }

}
