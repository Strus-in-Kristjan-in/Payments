package si.sportshub.payments.api;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import si.sportshub.payments.api.generated.WebhooksApi;
import si.sportshub.payments.api.generated.model.PaymentWebhookRequest;

@ApplicationScoped
public class WebhooksResource implements WebhooksApi {
    @Override
    public Response handlePaymentWebhook(String xWebhookSignature, PaymentWebhookRequest request){
        return Response.noContent().build();
    }
}