package jongwon.e_commerce.order.controller;

import jongwon.e_commerce.common.authorization.MemberContextHolder;
import jongwon.e_commerce.order.application.cart.CartStore;
import jongwon.e_commerce.order.application.OrderService;
import jongwon.e_commerce.order.domain.Cart;
import jongwon.e_commerce.payment.application.approve.PaymentApprovalService;
import jongwon.e_commerce.order.controller.response.MessageResolver;
import jongwon.e_commerce.order.controller.response.PayApproveFailResponse;
import jongwon.e_commerce.order.controller.response.PayApproveSuccessResponse;
import jongwon.e_commerce.payment.exception.PayClientException;
import jongwon.e_commerce.payment.exception.PayGatewayException;
import jongwon.e_commerce.payment.exception.PayServerException;
import jongwon.e_commerce.payment.exception.PayUnknownOutcomeException;
import jongwon.e_commerce.payment.infrastructure.gateway.dto.PayApproveAttempt;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/order/")
public class OrderController {

    private final CartStore cartStore;
    private final OrderService orderService;
    private final PaymentApprovalService paymentApprovalService;

    @PostMapping
    public ResponseEntity<PayApproveSuccessResponse> order(@RequestBody PayApproveAttempt attempt){
        // 주문 예약 시, 만들어진 Cart 조회
        Cart cart = cartStore.get(attempt.getCartId());

        // 주문 데이터 생성
        orderService.placeOrder(
                MemberContextHolder.getMemberId(),
                attempt.getCartId(),
                cart);

        // 결제 진행
        PayApproveSuccessResponse responseBody = PayApproveSuccessResponse.from(
                paymentApprovalService.approvePayment(cart.getTotalAmount(), attempt));

        return ResponseEntity.status(HttpStatus.CREATED).body(responseBody);
    }

    @ExceptionHandler(PayClientException.class)
    public ResponseEntity<PayApproveFailResponse> handle(PayClientException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(PayApproveFailResponse.builder()
                        .code(ex.getErrorCode().name())
                        .message(MessageResolver.resolve(ex.getErrorCode()))
                        .build());
    }

    @ExceptionHandler(PayGatewayException.class)
    public ResponseEntity<PayApproveFailResponse> handle(PayGatewayException ex) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(PayApproveFailResponse.builder()
                        .code("GATEWAY_ERROR")
                        .message("PG사 오류가 발생했습니다. 잠시 후 다시 시도해 주세요.")
                        .build());
    }

    @ExceptionHandler(PayUnknownOutcomeException.class)
    public ResponseEntity<PayApproveFailResponse> handle(PayUnknownOutcomeException ex) {
        return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
                .body(PayApproveFailResponse.builder()
                        .code("NETWORK_ERROR")
                        .message("일시적인 네트워크 오류가 발생했습니다. 잠시 후 다시 시도해 주세요.")
                        .build());
    }

    @ExceptionHandler(PayServerException.class)
    public ResponseEntity<PayApproveFailResponse> handle(PayServerException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(PayApproveFailResponse.builder()
                        .code("SERVER_ERROR")
                        .message("일시적인 서버 오류입니다. 잠시 후 다시 시도해 주세요.")
                        .build());
    }
}
