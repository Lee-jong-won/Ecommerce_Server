package jongwon.e_commerce.order.application.cart;

import jongwon.e_commerce.order.domain.Cart;
import jongwon.e_commerce.order.domain.CartCreate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartValidator cartValidator;
    private final CartStore cartStore;

    public Map.Entry<String, Integer> placeCart(CartCreate cartCreate){
        Cart cart = mapFrom(cartCreate);
        String cartId = createCartId();

        cartValidator.validate(cart);

        cartStore.put(cartId, cart);

        return Map.entry(cartId, cart.getTotalAmount());
    }

    private Cart mapFrom(CartCreate cartCreate){
        return Cart.builder().
                cartLineItems(cartCreate.getCartLineItemCreates().
                        stream().
                        map(this::toCartLineItem).
                        collect(Collectors.toList())).
                orderName(cartCreate.getOrderName()).
                build();}

    private Cart.CartLineItem toCartLineItem(CartCreate.CartLineItemCreate cartLineItemCreate){
        return Cart.CartLineItem.
                builder().
                productId(cartLineItemCreate.getProductId()).
                productName(cartLineItemCreate.getProductName()).
                stockQuantity(cartLineItemCreate.getStockQuantity()).
                orderPrice(cartLineItemCreate.getOrderPrice()).build();
    }

    private String createCartId(){
        String timestamp = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS")
                .format(LocalDateTime.now());
        String random = UUID.randomUUID().toString().substring(0, 8);
        return "Cart-" + timestamp + "-" + random;
    }
}
