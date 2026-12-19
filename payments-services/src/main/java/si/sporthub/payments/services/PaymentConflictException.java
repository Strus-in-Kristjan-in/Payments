package si.sporthub.payments.services;

import java.util.UUID;

public class PaymentConflictException extends RuntimeException{

    public PaymentConflictException(String message){
        super(message);
    }

}
