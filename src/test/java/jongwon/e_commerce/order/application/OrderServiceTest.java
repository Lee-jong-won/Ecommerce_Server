package jongwon.e_commerce.order.application;

import jongwon.e_commerce.mock.stub.TestClockHolder;
import jongwon.e_commerce.cart.repository.CartStore;
import jongwon.e_commerce.cart.domain.Cart;
import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.domain.OrderItem;
import jongwon.e_commerce.order.domain.OrderStatus;
import jongwon.e_commerce.order.repository.OrderRepository;
import jongwon.e_commerce.product.domain.Product;
import jongwon.e_commerce.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static java.util.Arrays.asList;
import static jongwon.e_commerce.Fixtures.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class OrderServiceTest {
    OrderService orderService;
    List<Product> products;

    @Autowired
    CartStore cartStore;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    OrderValidator orderValidator;

    @BeforeEach
    void init() {
        products = asList(
                productRepository.save(
                        aProduct()
                                .productPrice(1000)
                                .productName("상품1")
                                .build()
                ),
                productRepository.save(
                        aProduct()
                                .productPrice(2000)
                                .productName("상품2")
                                .build()
                )
        );

        orderService = new OrderService(
                orderRepository,
                orderValidator,
                cartStore,
                new TestClockHolder(100)
        );
    }

    @Test
    void 카트로부터_주문이_정상적으로_저장된다() {

        // given
        List<Cart.CartLineItem> cartLineItems = asList(
                createCartLineItem(products.get(0), 1),
                createCartLineItem(products.get(1), 2)
        );

        Cart cart = aCart()
                .cartLineItems(cartLineItems)
                .build();

        String cartId = Cart.createCartId();

        cartStore.put(cartId, cart);

        // when
        orderService.placeOrder(1L, cartId);

        // then
        Order order = orderRepository.getByOrderId(cartId);

        assertThat(order.getMemberId()).isEqualTo(1L);
        assertThat(order.getOrderedAt()).isEqualTo(100);
        assertThat(order.getOrderStatus()).isEqualTo(OrderStatus.ORDERED);
        assertThat(order.getOrderItems().size()).isEqualTo(2);
        assertThat(order.getTotalAmount()).isEqualTo(5000);

        List<OrderItem> orderItems = order.getOrderItems();

        for (int i = 0; i < orderItems.size(); i++) {

            Cart.CartLineItem cartLineItem = cartLineItems.get(i);
            OrderItem orderItem = orderItems.get(i);

            assertThat(orderItem.getProductId())
                    .isEqualTo(cartLineItem.getProductId());

            assertThat(orderItem.getProductName())
                    .isEqualTo(cartLineItem.getProductName());

            assertThat(orderItem.getOrderPrice())
                    .isEqualTo(cartLineItem.getOrderPrice());

            assertThat(orderItem.getOrderQuantity())
                    .isEqualTo(cartLineItem.getStockQuantity());
        }
    }

    private Cart.CartLineItem createCartLineItem(Product product, int quantity) {
        return anCartLineItem()
                .productId(product.getProductId())
                .productName(product.getProductName())
                .orderPrice(product.getProductPrice())
                .stockQuantity(quantity)
                .build();
    }
}