package jongwon.e_commerce.stock.infrastructure.impl;

import jongwon.e_commerce.common.exception.ResourceNotFoundException;
import jongwon.e_commerce.product.domain.Product;
import jongwon.e_commerce.product.domain.ProductStatus;
import jongwon.e_commerce.stock.domain.ProductStock;
import jongwon.e_commerce.stock.repository.ProductStockRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@RequiredArgsConstructor
@Builder
@Repository
public class ProductStockRepositoryImpl implements ProductStockRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public Optional<ProductStock> findById(Long productId) {
        String sql = """
        SELECT product_id, stock_quantity, version
        FROM product
        WHERE product_id = ?
    """;

        return Optional.ofNullable(jdbcTemplate.queryForObject(sql, (rs, rowNum) ->
                ProductStock.builder().
                        productId(rs.getLong("product_id")).
                        stockQuantity(rs.getInt("stock_quantity")).
                        version(rs.getInt("version")).build(), productId));
    }

    @Override
    public ProductStock getById(Long productId) {
        return findById(productId).orElseThrow(
                () -> new ResourceNotFoundException("product", productId)
        );
    }

    @Override
    public int updateStockAndVersion(Long productId,
                           int stockQuantity,
                           Integer version) {

        String sql = """
        UPDATE product
        SET stock_quantity = ?, version = version + 1
        WHERE product_id = ? AND version = ?
        """;

        return jdbcTemplate.update(sql,
                stockQuantity,
                productId,
                version
        );
    }
}
