package jongwon.e_commerce.stock.repository;

import jongwon.e_commerce.product.domain.Product;
import jongwon.e_commerce.product.domain.ProductStatus;
import jongwon.e_commerce.stock.domain.ProductStock;

import java.util.Optional;

public interface ProductStockRepository {
    Optional<ProductStock> findById(Long productId);
    ProductStock getById(Long productId);
    int updateStockAndVersion(Long productId, int stockQuantity, Integer version);
}
