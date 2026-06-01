package jongwon.e_commerce.cart;

import jongwon.e_commerce.cart.application.CartValidator;
import jongwon.e_commerce.mock.fake.FakeProductRepository;
import jongwon.e_commerce.cart.domain.Cart;
import jongwon.e_commerce.order.exception.EmptyCartLineItemsException;
import jongwon.e_commerce.product.exception.ProductNameChangedException;
import jongwon.e_commerce.product.exception.ProductPriceChangedException;
import jongwon.e_commerce.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static java.util.Arrays.asList;
import static jongwon.e_commerce.Fixtures.*;
import static org.junit.jupiter.api.Assertions.*;

class CartValidatorTest {

    private CartValidator cartValidator;
    private ProductRepository productRepository;

    @BeforeEach
    public void init() {
        productRepository = new FakeProductRepository();
        productRepository.save(aProduct().productId(1L).productPrice(2000).productName("상품1").build());
        cartValidator = new CartValidator(productRepository);
    }

    @Test
    void 장바구니가_비어있는_경우_실패(){
        Cart cart = aCart().build();
        assertThrows(EmptyCartLineItemsException.class, () -> cartValidator.validate(cart));
    }

    @Test
    void 상품_가격이_변경된_경우_실패(){
        Cart cart = aCart().cartLineItems(asList(anCartLineItem().productId(1L).orderPrice(1000).productName("상품1").build())).build();
        assertThrows(ProductPriceChangedException.class, () -> cartValidator.validate(cart));
    }

    @Test
    void 상품_이름이_변경된_경우_실패(){
        Cart cart = aCart().cartLineItems(asList(anCartLineItem().productId(1L).orderPrice(2000).productName("상품2").build())).build();
        assertThrows(ProductNameChangedException.class, () -> cartValidator.validate(cart));
    }
}