package jongwon.e_commerce.order.domain.command;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class CompletedOrderCommand {

    private final Long orderId;

}
