package jongwon.e_commerce.stock.domain;

import jongwon.e_commerce.product.exception.NotEnoughStockException;
import lombok.Builder;
import lombok.Getter;

@Getter
public class ProductStock {

    private Long productId;
    private int stockQuantity;
    private Integer version;

    @Builder
    public ProductStock(Long productId, int stockQuantity, Integer version){
        this.productId = productId;
        this.stockQuantity = stockQuantity;
        this.version = version;
    }

    public void decrease(int quantity){
        if(this.stockQuantity < quantity){
            throw new NotEnoughStockException("재고가 충분하지 않습니다");
        }
        this.stockQuantity -= stockQuantity;
    }

    public void increase(int quantity){
        this.stockQuantity += quantity;
    }
}
