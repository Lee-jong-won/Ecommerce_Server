package jongwon.e_commerce.order.application;

import jongwon.e_commerce.mock.stub.TestClockHolder;
import jongwon.e_commerce.order.application.cart.CartStore;
import jongwon.e_commerce.order.domain.Cart;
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
    Product product1;
    Product product2;
    @Autowired
    CartStore cartStore;
    @Autowired
    ProductRepository productRepository;
    @Autowired
    OrderRepository orderRepository;
    @Autowired
    OrderValidator orderValidator;

    @BeforeEach
    public void init(){
        product1 = productRepository.save(aProduct().productPrice(1000).productName("상품1").build());
        product2 = productRepository.save(aProduct().productPrice(2000).productName("상품2").build());
        orderService = new OrderService(orderRepository, orderValidator, cartStore, new TestClockHolder(100));
    }

    @Test
    void 카트로부터_주문이_정상적으로_저장된다(){
        // given
        Cart cart = aCart().cartLineItems(
                asList(
                        anCartLineItem().
                                productId(product1.getProductId()).
                                orderPrice(product1.getProductPrice()).
                                productName(product1.getProductName()).
                                stockQuantity(1).
                                build(),
                        anCartLineItem().
                                productId(product2.getProductId()).
                                orderPrice(product2.getProductPrice()).
                                productName(product2.getProductName()).
                                stockQuantity(2).
                                build()
                )
        ).build();
        String cartId = Cart.createCartId();
        cartStore.put(cartId, cart);

        // when
        orderService.placeOrder(1L, cartId);

        // then
        Order order = orderRepository.getByOrderId(cartId);
        assertThat(order.getMemberId()).isEqualTo(1L);
        assertThat(order.getOrderedAt()).isEqualTo(100);
        assertThat(order.getOrderItems().size()).isEqualTo(2);
        assertThat(order.getOrderStatus()).isEqualTo(OrderStatus.ORDERED);
        assertThat(order.getTotalAmount()).isEqualTo(5000);

        List<OrderItem> orderItems = order.getOrderItems();

        OrderItem orderItem1 = orderItems.get(0);
        assertThat(orderItem1.getOrderQuantity()).isEqualTo(1);
        assertThat(orderItem1.getOrderPrice()).isEqualTo(product1.getProductPrice());
        assertThat(orderItem1.getProductName()).isEqualTo(product1.getProductName());
        assertThat(orderItem1.getProductId()).isEqualTo(product1.getProductId());

        OrderItem orderItem2 = orderItems.get(1);
        assertThat(orderItem2.getOrderQuantity()).isEqualTo(2);
        assertThat(orderItem2.getOrderPrice()).isEqualTo(product2.getProductPrice());
        assertThat(orderItem2.getProductName()).isEqualTo(product2.getProductName());
        assertThat(orderItem2.getProductId()).isEqualTo(product2.getProductId());
    }
}