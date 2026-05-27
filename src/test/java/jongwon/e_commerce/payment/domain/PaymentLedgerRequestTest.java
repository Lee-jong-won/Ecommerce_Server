package jongwon.e_commerce.payment.domain;

import jongwon.e_commerce.payment.exception.InvalidPayStatusException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentLedgerRequestTest {

    private PayRequest createPayRequest(PayStatus status) {
        return PayRequest.builder()
                .payStatus(status)
                .build();
    }

    @Nested
    @DisplayName("refund()")
    class RefundTest {

        @Test
        @DisplayName("COMPLETE 상태에서는 REFUND 로 변경된다")
        void refund_success() {
            // given
            PayRequest payRequest = createPayRequest(PayStatus.COMPLETE);

            // when
            payRequest.refund();

            // then
            assertEquals(PayStatus.REFUND, payRequest.getPayStatus());
        }

        @Test
        @DisplayName("COMPLETE 상태가 아니면 예외 발생")
        void refund_fail() {
            // given
            PayRequest payRequest = createPayRequest(PayStatus.PENDING);

            // when & then
            assertThrows(
                    InvalidPayStatusException.class,
                    payRequest::refund
            );
        }
    }

    @Nested
    @DisplayName("unknown()")
    class UnknownTest {

        @Test
        @DisplayName("PENDING -> UNKNOWN")
        void unknown_success() {
            PayRequest payRequest = createPayRequest(PayStatus.PENDING);

            payRequest.unknown();

            assertEquals(PayStatus.UNKNOWN, payRequest.getPayStatus());
        }

        @Test
        @DisplayName("이미 UNKNOWN 상태면 그대로 유지")
        void already_unknown() {
            PayRequest payRequest = createPayRequest(PayStatus.UNKNOWN);

            payRequest.unknown();

            assertEquals(PayStatus.UNKNOWN, payRequest.getPayStatus());
        }

        @Test
        @DisplayName("PENDING 이 아닌 경우 예외 발생")
        void unknown_fail() {
            PayRequest payRequest = createPayRequest(PayStatus.COMPLETE);

            assertThrows(
                    InvalidPayStatusException.class,
                    payRequest::unknown
            );
        }
    }

    @Nested
    @DisplayName("businessFailed()")
    class BusinessFailedTest {

        @Test
        @DisplayName("PENDING -> BUSINESS_FAILED")
        void pending_to_business_failed() {
            PayRequest payRequest = createPayRequest(PayStatus.PENDING);

            payRequest.businessFailed();

            assertEquals(PayStatus.BUSINESS_FAILED, payRequest.getPayStatus());
        }

        @Test
        @DisplayName("UNKNOWN -> BUSINESS_FAILED")
        void unknown_to_business_failed() {
            PayRequest payRequest = createPayRequest(PayStatus.UNKNOWN);

            payRequest.businessFailed();

            assertEquals(PayStatus.BUSINESS_FAILED, payRequest.getPayStatus());
        }

        @Test
        @DisplayName("허용되지 않은 상태면 예외 발생")
        void business_failed_invalid() {
            PayRequest payRequest = createPayRequest(PayStatus.COMPLETE);

            assertThrows(
                    InvalidPayStatusException.class,
                    payRequest::businessFailed
            );
        }
    }

    @Nested
    @DisplayName("serverFailed()")
    class ServerFailedTest {

        @Test
        void pending_to_server_failed() {
            PayRequest payRequest = createPayRequest(PayStatus.PENDING);

            payRequest.serverFailed();

            assertEquals(PayStatus.SERVER_FAILED, payRequest.getPayStatus());
        }

        @Test
        void unknown_to_server_failed() {
            PayRequest payRequest = createPayRequest(PayStatus.UNKNOWN);

            payRequest.serverFailed();

            assertEquals(PayStatus.SERVER_FAILED, payRequest.getPayStatus());
        }

        @Test
        void server_failed_invalid() {
            PayRequest payRequest = createPayRequest(PayStatus.COMPLETE);

            assertThrows(
                    InvalidPayStatusException.class,
                    payRequest::serverFailed
            );
        }
    }

    @Nested
    @DisplayName("pgFailed()")
    class PgFailedTest {

        @Test
        void pending_to_pg_failed() {
            PayRequest payRequest = createPayRequest(PayStatus.PENDING);

            payRequest.pgFailed();

            assertEquals(PayStatus.PG_FAILED, payRequest.getPayStatus());
        }

        @Test
        void unknown_to_pg_failed() {
            PayRequest payRequest = createPayRequest(PayStatus.UNKNOWN);

            payRequest.pgFailed();

            assertEquals(PayStatus.PG_FAILED, payRequest.getPayStatus());
        }

        @Test
        void pg_failed_invalid() {
            PayRequest payRequest = createPayRequest(PayStatus.COMPLETE);

            assertThrows(
                    InvalidPayStatusException.class,
                    payRequest::pgFailed
            );
        }
    }

    @Nested
    @DisplayName("complete()")
    class CompleteTest {

        @Test
        @DisplayName("PENDING -> COMPLETE")
        void pending_to_complete() {
            PayRequest payRequest = createPayRequest(PayStatus.PENDING);

            payRequest.complete();

            assertEquals(PayStatus.COMPLETE, payRequest.getPayStatus());
        }

        @Test
        @DisplayName("UNKNOWN -> COMPLETE")
        void unknown_to_complete() {
            PayRequest payRequest = createPayRequest(PayStatus.UNKNOWN);

            payRequest.complete();

            assertEquals(PayStatus.COMPLETE, payRequest.getPayStatus());
        }

        @Test
        @DisplayName("허용되지 않은 상태면 예외 발생")
        void complete_invalid() {
            PayRequest payRequest = createPayRequest(PayStatus.REFUND);

            assertThrows(
                    InvalidPayStatusException.class,
                    payRequest::complete
            );
        }
    }

}