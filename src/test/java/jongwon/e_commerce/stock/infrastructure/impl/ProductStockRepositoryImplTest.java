package jongwon.e_commerce.stock.infrastructure.impl;

import jongwon.e_commerce.Fixtures;
import jongwon.e_commerce.product.domain.Product;
import jongwon.e_commerce.product.domain.ProductStatus;
import jongwon.e_commerce.product.infrastructure.jpa.ProductJpaRepository;
import jongwon.e_commerce.product.repository.ProductRepository;
import jongwon.e_commerce.stock.domain.ProductStock;
import jongwon.e_commerce.stock.infrastructure.impl.ProductStockRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ProductStockRepositoryImplTest {

    @Autowired
    ProductStockRepositoryImpl productStockRepositoryImpl;
    @Autowired
    ProductRepository productRepository;

    @Test
    void getBy_Id로_상품을_찾아올_수_있다(){
        // given
        Product product = productRepository.save(Fixtures.aProduct().
                productName("상품1").productPrice(1000).productStatus(ProductStatus.SELLING).build());

        // when
        ProductStock productStock = productStockRepositoryImpl.getById(product.getProductId());

        // then
        assertThat(productStock.getProductId()).isEqualTo(product.getProductId());
        assertThat(productStock.getStockQuantity()).isEqualTo(0);
        assertThat(productStock.getVersion()).isEqualTo(0);
    }

    @Test
    void 상품_재고를_업데이트_할_수_있다(){
        // given
        Product product = productRepository.save(Fixtures.aProduct().
                productName("상품1").productPrice(1000).productStatus(ProductStatus.SELLING).build());
        ProductStock productStock = productStockRepositoryImpl.getById(product.getProductId());

        // when
        int success = productStockRepositoryImpl.updateStockAndVersion(
                productStock.getProductId(),
                10,
                productStock.getVersion());

        // then
        ProductStock result = productStockRepositoryImpl.getById(product.getProductId());
        assertThat(success).isEqualTo(1);
        assertThat(result.getVersion()).isEqualTo(productStock.getVersion() + 1);
        assertThat(result.getStockQuantity()).isEqualTo(10);
    }
}