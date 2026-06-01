package jongwon.e_commerce.payment.application.approve;

import jongwon.e_commerce.Fixtures;
import jongwon.e_commerce.cart.domain.Cart;
import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.domain.OrderStatus;
import jongwon.e_commerce.order.repository.OrderRepository;
import jongwon.e_commerce.payment.domain.PayOrderAttempt;
import jongwon.e_commerce.payment.domain.PGType;
import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.domain.PayStatus;
import jongwon.e_commerce.payment.exception.InvalidAmountException;
import jongwon.e_commerce.payment.repository.PayRequestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class PayRequestServiceTest {

    @Autowired
    PayRequestService payRequestService;
    @Autowired
    OrderRepository orderRepository;
    @Autowired
    PayRequestRepository payRequestRepository;
    Order order;

    @BeforeEach
    public void init(){
        order = orderRepository.save(Fixtures.anOrder().orderId(Cart.createCartId()).totalAmount(1000).build());
    }

    @Test
    void 결제_시도가_정상적으로_이루어진다(){
        // given
        PayOrderAttempt payOrderAttempt = new PayOrderAttempt("paymentKey", order.getOrderId(), "TOSS", order.getTotalAmount());

        // when
        PayRequest payRequest = payRequestService.placePayRequest(payOrderAttempt);

        // then
        assertThat(payRequest.getPayStatus()).isEqualTo(PayStatus.PENDING);
        assertThat(payRequest.getPayAmount()).isEqualTo(order.getTotalAmount());
        assertThat(payRequest.getTid()).isEqualTo(order.getOrderId());
        assertThat(payRequest.getOrderId()).isEqualTo(order.getId());
        assertThat(payRequest.getPgType()).isEqualTo(PGType.TOSS);
        assertThat(payRequest.getPaymentKey()).isEqualTo("paymentKey");
    }

    @Test
    void 주문_금액과_결제시도_금액이_다르면_실패한다(){
        // given
        PayOrderAttempt payOrderAttempt = new PayOrderAttempt("paymentKey", order.getOrderId(), "TOSS", 2 * order.getTotalAmount());

        // when && then
        assertThrows(InvalidAmountException.class, () -> payRequestService.placePayRequest(payOrderAttempt));
        Order updatedOrder = orderRepository.getById(order.getId());
        assertThat(updatedOrder.getOrderStatus()).isEqualTo(OrderStatus.FAIL);
    }
}