// Uso en la aplicación
public class Main {
    public static void main(String[] args) {
        PaymentMethod[] methods = {
                new CreditCardAdapter(new CreditCardService()),
                new PayPalAdapter(new PayPalService()),
                new CryptoAdapter(new CryptoService())
        };

        for (PaymentMethod method : methods) {
            method.pay(100);
        }
    }
}
