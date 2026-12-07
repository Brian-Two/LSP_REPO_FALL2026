package org.howard.edu.lsp.finalexam.question1;

/** Processes tuition payments using PayPal. */
final class PayPalPayment implements PaymentMethod {
    /** Returns the PayPal message with the original amount formatting. */
    @Override
    public String pay(double amount) {
        return "PayPal payment: $" + amount;
    }
}
