// Adaptador para criptomonedas
public class CryptoAdapter implements PaymentMethod {
    private CryptoService cryptoService;

    public CryptoAdapter(CryptoService cryptoService) {
        this.cryptoService = cryptoService;
    }

    @Override
    public void pay(double amount) {
        cryptoService.transferCrypto(amount);
    }
}