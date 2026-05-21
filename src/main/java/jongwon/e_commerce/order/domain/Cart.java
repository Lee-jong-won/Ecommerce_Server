package jongwon.e_commerce.order.domain;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Builder
@Getter
public class Cart {

    private final String orderName;
    private final List<CartLineItem> cartLineItems;
    private final int totalAmount;

    @Builder
    public Cart(String orderName, List<CartLineItem> cartLineItems){
        this.orderName = orderName;
        this.cartLineItems = cartLineItems != null ? List.copyOf(cartLineItems) : List.of();
        this.totalAmount = calculateTotalAmount();
    }

    public List<Long> getProductIds(){
        return cartLineItems.stream().map(CartLineItem::getProductId).collect(toList());
    }

    private int calculateTotalAmount(){
        return cartLineItems.stream()
                .mapToInt(CartLineItem::calculateAmount)
                .sum();
    }

    @Getter
    @Builder
    public static class CartLineItem {
        private Long productId;
        private String productName;
        private int orderPrice;
        private int stockQuantity;

        public int calculateAmount(){
            return orderPrice * stockQuantity;
        }
    }
}
