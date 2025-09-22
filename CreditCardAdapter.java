// Adaptador para tarjeta de crédito
public class CreditCardAdapter implements PaymentMethod {
    private CreditCardService cardService;

    public CreditCardAdapter(CreditCardService cardService) {
        this.cardService = cardService;
    }

    @Override
    public void pay(double amount) {
        cardService.processCard(amount);
    }
}