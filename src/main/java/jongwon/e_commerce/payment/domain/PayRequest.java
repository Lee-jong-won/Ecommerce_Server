package jongwon.e_commerce.payment.domain;

import jongwon.e_commerce.payment.exception.InvalidPayStatusException;
import lombok.Builder;
import lombok.Getter;

@Getter
public class PayRequest {

    private Long id;
    private Long orderId;
    private String paymentKey;
    private String tid;
    private PGType pgType;
    private PayStatus payStatus;
    private long payAmount;

    public PayRequest(
            Long orderId,
            String paymentKey,
            String tid,
            PGType pgType,
            long payAmount
    ){
        this(null, orderId, paymentKey, tid, pgType, PayStatus.PENDING, payAmount);
    }

    @Builder
    public PayRequest(
            Long id,
            Long orderId,
            String paymentKey,
            String tid,
            PGType pgType,
            PayStatus payStatus,
            long payAmount
    ) {
        this.id = id;
        this.paymentKey = paymentKey;
        this.tid = tid;
        this.pgType = pgType;
        this.payStatus = payStatus;
        this.payAmount = payAmount;
        this.orderId = orderId;
    }


    // 결제 취소 (승인 성공 후에만 가능)
    public void refund() {
        if (payStatus != PayStatus.COMPLETE) {
            throw new InvalidPayStatusException(
                    "취소는 결제 성공 상태에서만 가능합니다. 현재 상태: " + payStatus
            );
        }
        this.payStatus = PayStatus.REFUND;
    }

    public void unknown(){
        if(payStatus == PayStatus.UNKNOWN)
            return;

        if (payStatus != PayStatus.PENDING) {
            throw new InvalidPayStatusException(
                    "UNKNOWN 처리는 결제 진행 중 상태에서만 가능합니다. 현재 상태: " + payStatus
            );
        }
        this.payStatus = PayStatus.UNKNOWN;
    }

    public void businessFailed(){
        if(payStatus != PayStatus.PENDING && payStatus != PayStatus.UNKNOWN){
            throw new InvalidPayStatusException(
                    "비즈니스 실패는 결제 진행 중 또는 미확정 상태에서만 가능합니다. 현재 상태: " + payStatus
            );
        }
        this.payStatus = PayStatus.BUSINESS_FAILED;
    }

    public void serverFailed(){
        if(payStatus != PayStatus.PENDING && payStatus != PayStatus.UNKNOWN){
            throw new InvalidPayStatusException(
                    "서버 실패는 결제 진행 중 또는 미확정 상태에서만 가능합니다. 현재 상태: " + payStatus
            );
        }
        this.payStatus = PayStatus.SERVER_FAILED;
    }

    public void pgFailed(){
        if(payStatus != PayStatus.PENDING && payStatus != PayStatus.UNKNOWN){
            throw new InvalidPayStatusException("PG 실패는 결제 진행 중 또는 미확정 상태에서만 가능합니다. 현재 상태: " + payStatus
            );
        }
        this.payStatus = PayStatus.PG_FAILED;
    }

    public void complete(){
        if(payStatus != PayStatus.PENDING && payStatus != PayStatus.UNKNOWN){
            throw new InvalidPayStatusException(
                    "성공은 결제 진행 중 또는 미확정 상태에서만 가능합니다. 현재 상태: " + payStatus
            );
        }
        this.payStatus = PayStatus.COMPLETE;
    }

}
