package jongwon.e_commerce.stock.application;

import jongwon.e_commerce.product.domain.Product;
import jongwon.e_commerce.stock.domain.ProductStock;

public interface StockService {
    ProductStock increaseStock(Long productId, int quantity);
    ProductStock decreaseStock(Long productId, int quantity);
}
