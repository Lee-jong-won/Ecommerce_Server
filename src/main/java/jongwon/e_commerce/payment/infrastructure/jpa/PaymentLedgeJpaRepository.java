package jongwon.e_commerce.payment.infrastructure.jpa;


import jongwon.e_commerce.payment.infrastructure.jpa.entity.PaymentLedgeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface PaymentLedgeJpaRepository extends JpaRepository<PaymentLedgeEntity, Long> {
    @Query("select p from PaymentLedgeEntity p " +
    "where p.payRequestId = :payRequestId")
    Optional<PaymentLedgeEntity> findByPayRequestId(Long payRequestId);
}
