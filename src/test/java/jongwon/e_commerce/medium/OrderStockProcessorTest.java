package jongwon.e_commerce.medium;

import jongwon.e_commerce.member.repository.MemberRepository;
import jongwon.e_commerce.order.application.OrderStockProcessor;
import jongwon.e_commerce.order.repository.OrderRepository;
import jongwon.e_commerce.product.repository.ProductRepository;
import jongwon.e_commerce.product.repository.ProductStockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;



@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class OrderStockProcessorTest {

    @Autowired
    private OrderStockProcessor orderStockProcessor;
    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductStockRepository productStockRepository;

   /* @Test
    void 재고가_정상적으로_감소한다(){
        // given
        FinishOrderData finishOrderData = TestDataFactory.finishOrder(
                memberRepository,
                productRepository,
                orderRepository);
        Order order = finishOrderData.getOrder();
        List<OrderItem> orderItems = order.getOrderItems();

        // when
        orderStockProcessor.deductStockOf(order);

        // then
        orderItems.forEach(item -> {
            Product product = productStockRepository.getById(item.getProduct().getProductId());
            assertThat(product.getStockQuantity())
                    .isEqualTo(item.getProduct().getStockQuantity() - item.getOrderQuantity());
        });
    }

    @Test
    void 재고가_성공적으로_증가한다(){
        // given
        FinishOrderData finishOrderData = TestDataFactory.finishOrder(
                memberRepository,
                productRepository,
                orderRepository);
        Order order = finishOrderData.getOrder();
        List<OrderItem> orderItems = order.getOrderItems();

        // when
        orderStockProcessor.restoreStockOf(finishOrderData.getOrder());

        // then
        orderItems.forEach(item -> {
            Product product = productStockRepository.getById(item.getProduct().getProductId());
            assertThat(product.getStockQuantity())
                    .isEqualTo(item.getProduct().getStockQuantity() + item.getOrderQuantity());
        });
    }
*/
}
