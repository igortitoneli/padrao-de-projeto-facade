import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentGatewayTest {

    @Test
    void deveRetornarOK() {
        PaymentFacade paymentFacade = new PaymentFacade(
                new PaymentGateway(),
                new InvoiceService(),
                new NotificationService()
        );
        String processResponse = paymentFacade.processPayment(new Order());
        assertEquals("OK", processResponse);
    }
}
