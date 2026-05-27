package jongwon.e_commerce.order.domain;

import jongwon.e_commerce.product.domain.Product;
import lombok.Builder;
import lombok.Getter;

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

    public OrderItem(Long productId, String productName, int orderPrice, int orderQuantity){
        this(null, productId, productName, orderPrice, orderQuantity);
    }

    @Builder
    public OrderItem(
            Long orderItemId,
            Long productId,
            String productName,
            int orderPrice,
            int orderQuantity) {
        this.orderItemId = orderItemId;
        this.productId = productId;
        this.productName = productName;
        this.orderPrice = orderPrice;
        this.orderQuantity = orderQuantity;
    }

}
