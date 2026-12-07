package org.howard.edu.lsp.finalexam.question1;

/** Processes tuition payments using Bank Transfer. */
final class BankTransferPayment implements PaymentMethod {
    /** Returns the Bank Transfer message with the original amount formatting. */
    @Override
    public String pay(double amount) {
        return "Bank Transfer payment: $" + amount;
    }
}
