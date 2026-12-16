package si.sporthub.payments.api;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import si.sporthub.payments.api.generated.WebhooksApi;
import si.sporthub.payments.api.generated.model.PaymentWebhookRequest;

@Path("/")
@ApplicationScoped
public class WebhooksResource implements WebhooksApi {
    @Override
    public Response handlePaymentWebhook(String xWebhookSignature, PaymentWebhookRequest request){
        return Response.noContent().build();
    }
}