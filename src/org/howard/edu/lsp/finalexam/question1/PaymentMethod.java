package org.howard.edu.lsp.finalexam.question1;

/** A tuition payment behavior selected by a payment processor. */
interface PaymentMethod {
    /** Processes an amount and returns its payment message. */
    String pay(double amount);
}
