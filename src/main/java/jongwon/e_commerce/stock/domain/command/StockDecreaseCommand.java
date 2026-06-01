package jongwon.e_commerce.stock.domain.command;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class StockDecreaseCommand {

    private final Long orderId;

}
