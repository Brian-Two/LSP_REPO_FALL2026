package org.howard.edu.lsp.finalexam.question1;

import java.util.Locale;

/** Processes tuition payments using the most recently selected method. */
public class PaymentProcessor {
    private PaymentMethod selected;

    /** Creates a processor with no payment method selected. */
    public PaymentProcessor() {
    }

    /** Selects a payment method by name, ignoring case.
     * @param paymentType CREDIT, PAYPAL, or BANK
     * @throws IllegalArgumentException if the name is unsupported
     */
    public void setPaymentType(String paymentType) {
        if (paymentType != null) {
            switch (paymentType.toUpperCase(Locale.ROOT)) {
                case "CREDIT":
                    selected = new CreditCardPayment();
                    return;
                case "PAYPAL":
                    selected = new PayPalPayment();
                    return;
                case "BANK":
                    selected = new BankTransferPayment();
                    return;
            }
        }
        throw new IllegalArgumentException("Unsupported payment type");
    }

    /** Processes a payment using the current selection.
     * @param amount payment amount, including zero or negative values
     * @return the message produced by the selected method
     * @throws IllegalStateException if no method has been selected
     */
    public String processPayment(double amount) {
        if (selected == null) {
            throw new IllegalStateException("Select a payment type first");
        }
        return selected.pay(amount);
    }
}
