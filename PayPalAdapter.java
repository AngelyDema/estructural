// Adaptador para PayPal
public class PayPalAdapter implements PaymentMethod {
    private PayPalService payPalService;

    public PayPalAdapter(PayPalService payPalService) {
        this.payPalService = payPalService;
    }

    @Override
    public void pay(double amount) {
        payPalService.sendPayPalPayment(amount);
    }
}
