public class PaymentFacade {
    private final PaymentGateway gateway;
    private final InvoiceService invoiceService;
    private final NotificationService notificationService;

    public PaymentFacade(PaymentGateway gateway, InvoiceService invoiceService, NotificationService notificationService) {
        this.gateway = gateway;
        this.invoiceService = invoiceService;
        this.notificationService = notificationService;
    }

    public String processPayment(Order order) {
        gateway.charge(order);
        invoiceService.generate(order);
        notificationService.sendConfirmation(order);
        return "OK";
    }
}