package jongwon.e_commerce.order.domain;

import jongwon.e_commerce.product.domain.Product;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class OrderItem {

    private Long orderItemId;
    private Long productId;
    private String productName;
    private int orderPrice;
    private int orderQuantity;

    public int calculateAmount(){
        return orderPrice * orderQuantity;
    }

}
