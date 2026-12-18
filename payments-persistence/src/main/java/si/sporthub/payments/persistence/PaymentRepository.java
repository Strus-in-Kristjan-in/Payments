package si.sporthub.payments.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository {

    PaymentRecord save(PaymentRecord paymentRecord);
    Optional<PaymentRecord> findById(UUID id);
    Optional<PaymentRecord> findByIdempotencyKey(UUID idempotencyKey);
    List<PaymentRecord> findAll(PaymentStatus paymentStatus);

}
