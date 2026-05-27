package jongwon.e_commerce.order.application.cart;

import jongwon.e_commerce.mock.fake.FakeProductRepository;
import jongwon.e_commerce.order.config.CartCacheConfig;
import jongwon.e_commerce.order.domain.Cart;
import jongwon.e_commerce.order.domain.CartCreate;
import jongwon.e_commerce.order.infrastructure.impl.CartLocalStore;
import jongwon.e_commerce.product.domain.Product;
import jongwon.e_commerce.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static java.util.Arrays.asList;
import static jongwon.e_commerce.Fixtures.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


class CartServiceTest {
    CartService cartService;
    CartValidator cartValidator;
    ProductRepository productRepository;
    CartStore cartStore;
    Product product1;
    Product product2;

    @BeforeEach
    void init(){
        productRepository = new FakeProductRepository();
        cartValidator = new CartValidator(productRepository);
        cartStore = new CartLocalStore(new CartCacheConfig().cartCache());
        cartService = new CartService(
                cartValidator,
                cartStore);
        product1 = productRepository.save(aProduct().productName("상품1").productPrice(1000).build());
        product2 = productRepository.save(aProduct().productName("상품2").productPrice(2000).build());
    }

    @Test
    void 카트가_정상적으로_저장된다(){
        // given
        CartCreate cartCreate = CartCreate.builder().
                cartLineItemCreates(
                        asList(
                            CartCreate.CartLineItemCreate.builder().
                                productId(product1.getProductId()).
                                orderPrice(product1.getProductPrice()).
                                productName(product1.getProductName()).
                                stockQuantity(1).
                                build(),
                                CartCreate.CartLineItemCreate.builder().
                                productId(product2.getProductId()).
                                orderPrice(product2.getProductPrice()).
                                productName(product2.getProductName()).
                                    stockQuantity(2).build()
                        )).build();
        // when
        Map.Entry<String, Integer> map = cartService.placeCart(cartCreate);

        // then
        Cart cart = cartStore.get(map.getKey());
        assertThat(map.getValue()).isEqualTo(5000);
        assertThat(cart.getCartLineItems().size()).isEqualTo(2);
    }
}