package jongwon.e_commerce.payment.infrastructure.repository;

import jongwon.e_commerce.common.exception.ResourceNotFoundException;
import jongwon.e_commerce.payment.domain.PaymentLedger;
import jongwon.e_commerce.payment.infrastructure.jpa.PaymentLedgeJpaRepository;
import jongwon.e_commerce.payment.infrastructure.jpa.entity.PaymentLedgeEntity;
import jongwon.e_commerce.payment.repository.PaymentLedgerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
@Primary
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentLedgerLedgerRepositoryImpl implements PaymentLedgerRepository {

    private final PaymentLedgeJpaRepository paymentLedgeJpaRepository;

    // 결제 공통 정보 저장
    @Override
    @Transactional
    public PaymentLedger save(PaymentLedger paymentLedger) {
        return paymentLedgeJpaRepository.save(PaymentLedgeEntity.from(paymentLedger)).toModel();
    }

    @Override
    public Optional<PaymentLedger> findById(long id) {
        return paymentLedgeJpaRepository.findById(id).map(PaymentLedgeEntity::toModel);
    }

    @Override
    public PaymentLedger getById(Long id) {
        return findById(id).orElseThrow(
                () -> new ResourceNotFoundException("PaymentLedger", id)
        );
    }

    @Override
    public Optional<PaymentLedger> findByPayRequestId(long payRequestId) {
        return paymentLedgeJpaRepository.findByPayRequestId(payRequestId).map(PaymentLedgeEntity::toModel);
    }

    @Override
    public PaymentLedger getByPayRequestId(long payRequestId) {
        return findByPayRequestId(payRequestId).orElseThrow(
                () -> new ResourceNotFoundException("PaymentLedger", payRequestId)
        );
    }

}
