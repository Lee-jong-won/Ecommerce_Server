package jongwon.e_commerce.order.domain;

import jongwon.e_commerce.order.application.OrderValidator;
import jongwon.e_commerce.order.exception.InvalidOrderStateException;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Getter
public class Order {

    private Long id;
    private Long memberId;
    private long orderedAt;
    private String orderId;
    private List<OrderItem> orderItems;
    private OrderStatus orderStatus;
    private long totalAmount;

    public Order(Long memberId, long orderedAt, String orderId, List<OrderItem> orderItems, int totalAmount){
        this(null, memberId, orderedAt, orderId, orderItems, OrderStatus.ORDERED, totalAmount);
    }

    @Builder
    public Order(Long id,
                 Long memberId,
                 long orderedAt,
                 String orderId,
                 List<OrderItem> orderItems,
                 OrderStatus orderStatus,
                 long totalAmount){
        this.id = id;
        this.memberId = memberId;
        this.orderedAt = orderedAt;
        this.orderId = orderId;
        this.orderItems = orderItems != null ? List.copyOf(orderItems) : List.of();
        this.orderStatus = orderStatus;
        this.totalAmount = totalAmount;
    }

    public List<Long> getProductIds(){
        return orderItems.stream().map(OrderItem::getProductId).collect(toList());
    }

    public void place(OrderValidator orderValidator){
        orderValidator.validate(this);
        ordered();
    }

    private void ordered(){
        this.orderStatus = OrderStatus.ORDERED;
    }

    // 결제 실패 시
    public void fail(){
        if(this.orderStatus != OrderStatus.ORDERED){
            throw new InvalidOrderStateException("결제 진행 중 상태에서만, 실패 처리가 가능합니다.");
        }
        this.orderStatus = OrderStatus.FAIL;
    }

    // PG로부터 결제 승인 성공 응답을 받을 시
    public void paid() {
        if (this.orderStatus != OrderStatus.ORDERED) {
            throw new InvalidOrderStateException("결제 진행 중 상태에서만 결제 성공 처리 가능합니다.");
        }
        this.orderStatus = OrderStatus.PAID;
    }

    //고객에 의해 주문이 취소 되었을 시
    public void markCancel(){
        if(this.orderStatus != OrderStatus.PAID){
            throw new InvalidOrderStateException("결제가 완료된 상태 에서만 취소 처리 가능합니다.");
        }
        this.orderStatus = OrderStatus.CANCEL;
    }
}
