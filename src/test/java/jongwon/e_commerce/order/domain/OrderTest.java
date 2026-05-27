package jongwon.e_commerce.order.domain;

import jongwon.e_commerce.order.exception.InvalidOrderStateException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderTest {

    private Order createOrder(OrderStatus orderStatus) {
        return Order.builder()
                .orderStatus(orderStatus)
                .build();
    }

    @Nested
    @DisplayName("fail()")
    class FailTest {

        @Test
        @DisplayName("ORDERED -> FAIL")
        void ordered_to_fail() {
            // given
            Order order = createOrder(OrderStatus.ORDERED);

            // when
            order.fail();

            // then
            assertEquals(OrderStatus.FAIL, order.getOrderStatus());
        }

        @Test
        @DisplayName("ORDERED 상태가 아니면 예외 발생")
        void fail_invalid() {
            // given
            Order order = createOrder(OrderStatus.PAID);

            // when & then
            assertThrows(
                    InvalidOrderStateException.class,
                    order::fail
            );
        }
    }

    @Nested
    @DisplayName("paid()")
    class PaidTest {

        @Test
        @DisplayName("ORDERED -> PAID")
        void ordered_to_paid() {
            // given
            Order order = createOrder(OrderStatus.ORDERED);

            // when
            order.paid();

            // then
            assertEquals(OrderStatus.PAID, order.getOrderStatus());
        }

        @Test
        @DisplayName("ORDERED 상태가 아니면 예외 발생")
        void paid_invalid() {
            // given
            Order order = createOrder(OrderStatus.FAIL);

            // when & then
            assertThrows(
                    InvalidOrderStateException.class,
                    order::paid
            );
        }
    }

    @Nested
    @DisplayName("markCancel()")
    class MarkCancelTest {

        @Test
        @DisplayName("PAID -> CANCEL")
        void paid_to_cancel() {
            // given
            Order order = createOrder(OrderStatus.PAID);

            // when
            order.markCancel();

            // then
            assertEquals(OrderStatus.CANCEL, order.getOrderStatus());
        }

        @Test
        @DisplayName("PAID 상태가 아니면 예외 발생")
        void cancel_invalid() {
            // given
            Order order = createOrder(OrderStatus.ORDERED);

            // when & then
            assertThrows(
                    InvalidOrderStateException.class,
                    order::markCancel
            );
        }
    }
}