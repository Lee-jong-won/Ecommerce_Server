package jongwon.e_commerce.order.application;

import jongwon.e_commerce.mock.fake.FakeProductRepository;
import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.exception.EmptyOrderItemsException;
import jongwon.e_commerce.product.exception.ProductNameChangedException;
import jongwon.e_commerce.product.exception.ProductPriceChangedException;
import jongwon.e_commerce.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static java.util.Arrays.asList;
import static jongwon.e_commerce.Fixtures.*;
import static jongwon.e_commerce.Fixtures.aProduct;
import static org.junit.jupiter.api.Assertions.*;

class OrderValidatorTest {

    private OrderValidator orderValidator;
    private ProductRepository productRepository;

    @BeforeEach
    void init(){
        productRepository = new FakeProductRepository();
        productRepository.save(aProduct().productId(1L).productPrice(2000).productName("상품1").build());
        orderValidator = new OrderValidator(productRepository);
    }

    @Test
    void 주문_항목이_비어있는_경우_실패한다(){
        Order order = anOrder().build();
        assertThrows(EmptyOrderItemsException.class, () -> orderValidator.validate(order));
    }

    @Test
    void 상품_이름이_변경된_경우_실패한다(){
        Order order = anOrder().orderItems(
                asList(
                        anOrderItem().
                                productId(1L).
                                orderPrice(2000).
                                productName("상품2").
                                build())
                ).
                build();
        assertThrows(ProductNameChangedException.class, () -> orderValidator.validate(order));
    }

    @Test
    void 상품_가격이_변경된_경우_실패한다(){
        Order order = anOrder().orderItems(
                        asList(
                                anOrderItem().
                                        productId(1L).
                                        orderPrice(3000).
                                        productName("상품1").
                                        build())
                ).
                build();
        assertThrows(ProductPriceChangedException.class, () -> orderValidator.validate(order));
    }
}