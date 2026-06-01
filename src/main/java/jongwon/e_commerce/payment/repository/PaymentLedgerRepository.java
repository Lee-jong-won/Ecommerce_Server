package jongwon.e_commerce.payment.repository;

import jongwon.e_commerce.payment.domain.PaymentLedger;

import java.util.Optional;

public interface PaymentLedgerRepository {
    PaymentLedger save(PaymentLedger paymentLedger);
    Optional<PaymentLedger> findById(long id);
    PaymentLedger getById(Long id);
    Optional<PaymentLedger> findByPayRequestId(long payRequestId);
    PaymentLedger getByPayRequestId(long payRequestId);
}
