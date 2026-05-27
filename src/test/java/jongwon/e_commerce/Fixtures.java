package jongwon.e_commerce;

import jongwon.e_commerce.member.domain.Member;
import jongwon.e_commerce.mock.stub.TestClockHolder;
import jongwon.e_commerce.order.domain.Cart;
import jongwon.e_commerce.order.domain.Order;
import jongwon.e_commerce.order.domain.OrderItem;
import jongwon.e_commerce.order.domain.OrderStatus;
import jongwon.e_commerce.payment.domain.PGType;
import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.domain.PayStatus;
import jongwon.e_commerce.payment.domain.PaymentLedger;
import jongwon.e_commerce.product.domain.Product;
import jongwon.e_commerce.product.domain.ProductStatus;

import java.util.Arrays;

public class Fixtures {

    public static Cart.CartBuilder aCart(){
        return Cart.builder();
    }

    public static Cart.CartLineItem.CartLineItemBuilder anCartLineItem(){
        return Cart.CartLineItem.builder()
                .productName("상품1")
                .orderPrice(1000)
                .stockQuantity(1);
    }

    public static Member.MemberBuilder aMember(){
        return Member.builder()
                .memberId(1L)
                .memberName("이종원")
                .loginId("wwwl7749")
                .password("1234")
                .email("dlwhddnjs951@naver.com")
                .addr("경기도");
    }

    public static Product.ProductBuilder aProduct(){
        return Product.builder()
                .productName("위대한 종츠비")
                .productPrice(1000)
                .stockQuantity(10)
                .productStatus(ProductStatus.SELLING)
                .version(0);
    }

    public static Order.OrderBuilder anOrder(){
        return Order.builder()
                .memberId(1L)
                .orderedAt(new TestClockHolder(0).mills())
                .orderStatus(OrderStatus.ORDERED);
    }

    public static OrderItem.OrderItemBuilder anOrderItem(){
        return OrderItem.builder()
                .productId(aProduct().build().getProductId())
                .productName("위대한 종츠비")
                .orderQuantity(1)
                .orderPrice(1000);
    }

    public static PayRequest.PayRequestBuilder anPayRequest(){
        return PayRequest.builder()
                .orderId(1L)
                .payStatus(PayStatus.PENDING)
                .pgType(PGType.TOSS)
                .id(1L);
    }

    public static PaymentLedger.PaymentLedgerBuilder anPaymentLedger(){
        return PaymentLedger.builder().
                id(1L).
                payRequestId(1L).
                createdAt(new TestClockHolder(100).mills());
    }
}
