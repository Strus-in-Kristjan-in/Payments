package si.sporthub.payments.persistence;

import si.sporthub.payments.persistence.PaymentStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record PaymentRecord(
        UUID id,
        UUID reservationId,
        UUID userId,
        BigDecimal amount,
        String currency,
        PaymentStatus status,
        String providerTxId,
        UUID idempotencyKey,
        OffsetDateTime createdAt
){}