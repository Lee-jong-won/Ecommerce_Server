package jongwon.e_commerce.order.domain;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

import static java.util.stream.Collectors.toList;

@Getter
public class Cart {

    private final List<CartLineItem> cartLineItems;

    @Builder
    public Cart(List<CartLineItem> cartLineItems){
        this.cartLineItems = cartLineItems != null ? List.copyOf(cartLineItems) : List.of();
    }

    public List<Long> getProductIds(){
        return cartLineItems.stream().map(CartLineItem::getProductId).collect(toList());
    }

    public int calculateTotalAmount(){
        return cartLineItems.stream()
                .mapToInt(CartLineItem::calculateAmount)
                .sum();
    }

    public static String createCartId(){
        String timestamp = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS")
                .format(LocalDateTime.now());
        String random = UUID.randomUUID().toString().substring(0, 8);
        return "Cart-" + timestamp + "-" + random;
    }

    @Getter
    public static class CartLineItem {
        private Long productId;
        private String productName;
        private int orderPrice;
        private int stockQuantity;

        public CartLineItem(String productName, int orderPrice, int stockQuantity){
            this(null, productName, orderPrice, stockQuantity);
        }
        @Builder
        public CartLineItem(Long productId, String productName, int orderPrice, int stockQuantity){
            this.productId = productId;
            this.productName = productName;
            this.orderPrice = orderPrice;
            this.stockQuantity = stockQuantity;
        }

        public int calculateAmount(){
            return orderPrice * stockQuantity;
        }
    }
}
