package si.sporthub.payments.persistence;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class MockPaymentRepository implements PaymentRepository{

    private final Map<UUID, PaymentRecord> storage = new ConcurrentHashMap<>();
    // handels concurrent reads and writes
    @Override
    public PaymentRecord save(PaymentRecord paymentRecord){
        storage.put(paymentRecord.id(), paymentRecord);
        return paymentRecord;
    }

    @Override
    public Optional<PaymentRecord> findById(UUID id){
        return Optional.ofNullable(storage.get(id));
    }

    public Optional<PaymentRecord> findByIdempotencyKey(UUID idempotencyKey){

        return storage.values().stream()
                .filter(p -> idempotencyKey.equals(p.idempotencyKey()))
                .findFirst();
    }

    @Override
    public List<PaymentRecord> findAll(PaymentStatus paymentStatus){
        return storage.values().stream()
                .filter(p -> p.status().equals(paymentStatus) || paymentStatus == null)
                .sorted(
                        Comparator.comparing(PaymentRecord::createdAt)
                        .thenComparing(PaymentRecord::id))
                .toList();
    }


}
