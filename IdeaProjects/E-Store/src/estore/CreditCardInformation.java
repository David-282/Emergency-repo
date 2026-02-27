package estore;

public class CreditCardInformation {

    private String cardCvv;
    private String cardName;
    private String cardExpiryDate;
    private CardType cardType;
    private String creditCardNumber;

            CreditCardInformation(String cardCvv, String creditCardNumber, CardType cardType, String cardExpiryDate, String cardName) {
        this.cardCvv = cardCvv;
        this.creditCardNumber = creditCardNumber;
        this.cardType = cardType;
        this.cardExpiryDate = cardExpiryDate;
        this.cardName = cardName;
    }
}
