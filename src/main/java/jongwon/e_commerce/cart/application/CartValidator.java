package jongwon.e_commerce.cart.application;

import jongwon.e_commerce.cart.domain.Cart;
import jongwon.e_commerce.order.exception.EmptyCartLineItemsException;
import jongwon.e_commerce.product.domain.Product;
import jongwon.e_commerce.product.exception.NotEnoughStockException;
import jongwon.e_commerce.product.exception.ProductNameChangedException;
import jongwon.e_commerce.product.exception.ProductPriceChangedException;
import jongwon.e_commerce.product.repository.ProductRepository;
import jongwon.e_commerce.stock.repository.ProductStockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

@RequiredArgsConstructor
@Component
public class CartValidator {

    private final ProductRepository productRepository;
    public void validate(Cart cart){ validate(cart, getProducts(cart));}
    void validate(Cart cart, Map<Long, Product> products){
        if(cart.getCartLineItems().isEmpty())
            throw new EmptyCartLineItemsException("장바구니 항목이 비어 있습니다");

        for(Cart.CartLineItem cartLineItem : cart.getCartLineItems()){
            validateCartLineItem(cartLineItem, products.get(cartLineItem.getProductId()));
        }
    }

    private void validateCartLineItem(Cart.CartLineItem cartLineItem, Product product){
        if(product.getProductPrice() != cartLineItem.getOrderPrice())
            throw new ProductPriceChangedException(cartLineItem.getOrderPrice(), product.getProductPrice());

        if(!product.getProductName().equals(cartLineItem.getProductName()))
            throw new ProductNameChangedException(cartLineItem.getProductName(), product.getProductName());
    }

    private Map<Long, Product> getProducts(Cart cart) {
        return productRepository.findAllById(
                        cart.getProductIds()).stream().
                collect(toMap(Product::getProductId, identity()));
    }
}
