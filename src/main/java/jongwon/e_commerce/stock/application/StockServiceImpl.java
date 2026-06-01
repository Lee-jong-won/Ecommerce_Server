package jongwon.e_commerce.stock.application;

import jongwon.e_commerce.product.domain.Product;
import jongwon.e_commerce.stock.domain.ProductStock;
import jongwon.e_commerce.stock.repository.ProductStockRepository;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.retry.RetryOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Builder
public class StockServiceImpl implements StockService{

    private final ProductStockRepository productStockRepository;
    @Qualifier("stockRetryTemplate") private final RetryOperations retryOperations;

    public StockServiceImpl(ProductStockRepository productStockRepository,
                            @Qualifier("stockRetryTemplate")RetryOperations retryOperations){
        this.retryOperations = retryOperations;
        this.productStockRepository = productStockRepository;
    }

    @Transactional
    public ProductStock decreaseStock(Long productId, int quantity) {
        return retryOperations.execute(execution -> {
            ProductStock productStock = productStockRepository.getById(productId);
            productStock.decrease(quantity);

            int success = productStockRepository.updateStockAndVersion(
                    productStock.getProductId(),
                    productStock.getStockQuantity(),
                    productStock.getVersion());

            if(success == 0)
                throw new ObjectOptimisticLockingFailureException(ProductStock.class, productStock.getProductId());

            return productStock;
        });
    }

    @Transactional
    public ProductStock increaseStock(Long productId, int quantity) {
        return retryOperations.execute(execution -> {
            ProductStock productStock = productStockRepository.getById(productId);
            productStock.increase(quantity);

            int success = productStockRepository.updateStockAndVersion(
                    productStock.getProductId(),
                    productStock.getStockQuantity(),
                    productStock.getVersion());

            if(success == 0)
                throw new ObjectOptimisticLockingFailureException(ProductStock.class, productStock.getProductId());

            return productStock;
        });
    }
}
