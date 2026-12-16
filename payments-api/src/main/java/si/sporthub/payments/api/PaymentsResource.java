package si.sporthub.payments.api;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import si.sporthub.payments.api.generated.PaymentsApi;
import si.sporthub.payments.api.generated.model.CreatePaymentRequest;
import si.sporthub.payments.api.generated.model.Payment;
import si.sporthub.payments.api.generated.model.PaymentPage;
import si.sporthub.payments.api.generated.model.PaymentStatus;

import java.net.URI;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Path("/")
@ApplicationScoped
public class PaymentsResource implements PaymentsApi {

    @Override
    public Response createPayment(UUID idempotencyKey, CreatePaymentRequest request){
        Payment payment = mockPayment(
                UUID.randomUUID(),
                request.getReservationId(),
                request.getAmount(),
                request.getCurrency(),
                PaymentStatus.PENDING);

        return Response.created(URI.create("/v1/payments/" + payment.getId())).entity(payment).build();
    }

    @Override
    public Response getPayment(UUID id) {
        Payment payment = mockPayment(id, UUID.randomUUID(), "12.50", "EUR", PaymentStatus.SUCCEEDED);
        return Response.ok(payment).build();
    }

    @Override
    public Response listPayments(Integer limit, String after, PaymentStatus status) {
        PaymentStatus effectiveStatus = status != null ? status : PaymentStatus.SUCCEEDED;
        Payment sample = mockPayment(UUID.randomUUID(), UUID.randomUUID(), "12.50", "EUR", effectiveStatus);

        PaymentPage page = new PaymentPage();
        page.setItems(List.of(sample));
        page.setNextCursor(null);
        return Response.ok(page).build();
    }

    private Payment mockPayment(UUID id, UUID reservationId, String amount, String currency, PaymentStatus status) {
        Payment payment = new Payment();
        payment.setId(id);
        payment.setReservationId(reservationId);
        payment.setUserId(UUID.randomUUID());
        payment.setAmount(amount);
        payment.setCurrency(currency);
        payment.setStatus(status);
        payment.setProviderTxId(status == PaymentStatus.PENDING ? null : "tx_mock_12345");
        payment.setCreatedAt(OffsetDateTime.now());
        return payment;
    }

}