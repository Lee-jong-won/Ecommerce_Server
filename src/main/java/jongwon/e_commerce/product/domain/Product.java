package jongwon.e_commerce.product.domain;

import jakarta.persistence.*;
import jongwon.e_commerce.product.exception.InvalidProductPriceException;
import jongwon.e_commerce.product.exception.InvalidProductStatusException;
import jongwon.e_commerce.product.exception.NotEnoughStockException;
import jongwon.e_commerce.product.exception.ProductNameChangedException;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
public class Product {

    private Long productId;
    private String productName;
    private int productPrice;
    private ProductStatus productStatus;
    private Long originalProductId;

    public Product(String productName, int productPrice) {
        this(null, productName, productPrice, ProductStatus.READY, null);
    }

    @Builder
    public Product(Long productId,
                   String productName,
                   int productPrice,
                   ProductStatus productStatus,
                   Long originalProductId
                   ){
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productStatus = productStatus;
        this.originalProductId = originalProductId;
    }

    public Product createPopularProduct(){
        return Product.builder().
                productName(productName).
                productStatus(productStatus).
                productPrice(productPrice).
                originalProductId(productId).
                build();
    }

    // 가격 업데이트
    public void updateProductPrice(int price){
        if(productStatus != ProductStatus.READY && productStatus != ProductStatus.STOPPED)
            throw new InvalidProductStatusException("상품 가격 수정 불가 상태");

        if(price <= 0)
            throw new InvalidProductPriceException("price cannot be negative or zero");

        this.productPrice = price;
    }

    public void changeStatus(ProductStatus newStatus){
        if(this.productStatus == newStatus)
            return;
        this.productStatus = newStatus;
    }

    public void startSelling() {
        if (this.productStatus != ProductStatus.READY && this.productStatus != ProductStatus.STOPPED) {
            throw new InvalidProductStatusException("판매 시작 불가능 상태입니다.");
        }
        this.productStatus = ProductStatus.SELLING;
    }

    public void stopSelling() {
        if (this.productStatus != ProductStatus.SELLING) {
            throw new InvalidProductStatusException("판매중 상태에서만 판매중지 가능");
        }
        this.productStatus = ProductStatus.STOPPED;
    }

    public void resumeSelling() {
        if (this.productStatus != ProductStatus.STOPPED) {
            throw new InvalidProductStatusException("판매중지 상태에서만 재개 가능");
        }
        this.productStatus = ProductStatus.SELLING;
    }
}
