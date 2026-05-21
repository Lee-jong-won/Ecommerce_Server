package jongwon.e_commerce.order.controller;

import jongwon.e_commerce.order.application.cart.CartService;
import jongwon.e_commerce.order.controller.response.CartResponse;
import jongwon.e_commerce.order.domain.CartCreate;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/order/reserve")
public class OrderReservationController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<CartResponse> orderReserve(
            @RequestBody CartCreate cartCreate){
        return ResponseEntity.
                ok().body(CartResponse.from(cartService.placeCart(cartCreate)));
    }

}
