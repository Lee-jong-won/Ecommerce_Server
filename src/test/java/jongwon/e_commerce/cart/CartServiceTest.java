package jongwon.e_commerce.cart;

import jongwon.e_commerce.cart.application.CartService;
import jongwon.e_commerce.cart.repository.CartStore;
import jongwon.e_commerce.cart.application.CartValidator;
import jongwon.e_commerce.mock.fake.FakeProductRepository;
import jongwon.e_commerce.cart.config.CartCacheConfig;
import jongwon.e_commerce.cart.domain.Cart;
import jongwon.e_commerce.cart.domain.CartCreate;
import jongwon.e_commerce.cart.infrastructure.CartLocalStore;
import jongwon.e_commerce.product.domain.Product;
import jongwon.e_commerce.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static java.util.Arrays.asList;
import static jongwon.e_commerce.Fixtures.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


class CartServiceTest {
    CartService cartService;
    CartValidator cartValidator;
    ProductRepository productRepository;
    CartStore cartStore;
    List<Product> products;

    @BeforeEach
    void init() {

        productRepository = new FakeProductRepository();

        cartValidator = new CartValidator(productRepository);

        cartStore = new CartLocalStore(
                new CartCacheConfig().cartCache()
        );

        cartService = new CartService(
                cartValidator,
                cartStore
        );

        products = asList(
                productRepository.save(
                        aProduct()
                                .productName("상품1")
                                .productPrice(1000)
                                .build()
                ),
                productRepository.save(
                        aProduct()
                                .productName("상품2")
                                .productPrice(2000)
                                .build()
                )
        );
    }

    @Test
    void 카트가_정상적으로_저장된다() {

        // given
        List<CartCreate.CartLineItemCreate> items = asList(
                createItem(products.get(0), 1),
                createItem(products.get(1), 2)
        );

        CartCreate cartCreate = CartCreate.builder()
                .cartLineItemCreates(items)
                .build();

        // when
        Map.Entry<String, Integer> result =
                cartService.placeCart(cartCreate);

        // then
        Cart cart = cartStore.get(result.getKey());
        assertThat(result.getValue()).isEqualTo(5000);
        assertThat(cart.getCartLineItems().size()).isEqualTo(2);
    }

    private CartCreate.CartLineItemCreate createItem(
            Product product,
            int quantity
    ) {

        return CartCreate.CartLineItemCreate.builder()
                .productId(product.getProductId())
                .productName(product.getProductName())
                .orderPrice(product.getProductPrice())
                .stockQuantity(quantity)
                .build();
    }
}