package jongwon.e_commerce.payment.application.approve;

import jongwon.e_commerce.payment.domain.PayRequest;
import jongwon.e_commerce.payment.domain.PaymentLedger;
import jongwon.e_commerce.payment.exception.*;
import jongwon.e_commerce.payment.domain.result.PayResult;
import jongwon.e_commerce.payment.repository.PaymentLedgerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentApprovalService {

    private final PayPostPrecessor payPostPrecessor;
    private final PaymentLedgerRepository paymentLedgerRepository;
    private final PaymentClient paymentClient;

    public PaymentLedger approvePayment(PayRequest payRequest) {
        PayResult payResult = null;
        try {
            payResult = paymentClient.callPayApprovalApi(payRequest);
        } catch (PayUnknownOutcomeException e) {
            payPostPrecessor.processUnknownOutcome(payRequest.getId());
            throw e;
        } catch (PayClientException e) {
            payPostPrecessor.processBusinessFailed(payRequest.getId());
            throw e;
        } catch (PayServerException e){
            payPostPrecessor.processServerFailed(payRequest.getId());
            throw e;
        } catch(PayGatewayException e) {
            payPostPrecessor.processPGFailed(payRequest.getId());
            throw e;
        }
        PaymentLedger paymentLedger = paymentLedgerRepository.save(mapFrom(payRequest.getId(), payResult));
        payPostPrecessor.processPaySuccessed(payRequest.getId());
        return paymentLedger;
    }

    private PaymentLedger mapFrom(Long payRequestId, PayResult payResult){
        PayResult.PayResultCommon payResultCommon = payResult.getPayResultCommon();
        Map<String, Object> paymentDetail = payResult.getPaymentDetail();
        return new PaymentLedger(
                payResultCommon.getPayMethod(),
                payResultCommon.getAmount(),
                payRequestId,
                payResultCommon.getApprovedAt(),
                paymentDetail);
    }
}
