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
        String cartId = Cart.createCartId();

        cartValidator.validate(cart);

        cartStore.put(cartId, cart);

        return Map.entry(cartId, cart.calculateTotalAmount());
    }

    private Cart mapFrom(CartCreate cartCreate){
        return new Cart(cartCreate.getCartLineItemCreates().
                stream().map(this::toCartLineItem).collect(Collectors.toList()));
    }

    private Cart.CartLineItem toCartLineItem(CartCreate.CartLineItemCreate cartLineItemCreate){
        return Cart.CartLineItem.
                builder().
                productId(cartLineItemCreate.getProductId()).
                productName(cartLineItemCreate.getProductName()).
                stockQuantity(cartLineItemCreate.getStockQuantity()).
                orderPrice(cartLineItemCreate.getOrderPrice()).build();
    }
}
