package jongwon.e_commerce.order.domain.command;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class FailedOrderCommand {
    private final Long orderId;
}
