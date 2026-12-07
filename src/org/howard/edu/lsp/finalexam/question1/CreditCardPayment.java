package org.howard.edu.lsp.finalexam.question1;

/** Processes tuition payments using Credit Card. */
final class CreditCardPayment implements PaymentMethod {
    /** Returns the Credit Card message with the original amount formatting. */
    @Override
    public String pay(double amount) {
        return "Credit Card payment: $" + amount;
    }
}
