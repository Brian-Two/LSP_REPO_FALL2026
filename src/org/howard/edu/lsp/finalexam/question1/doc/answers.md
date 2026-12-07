# Question 1 · Tuition payments

## Part C · Pattern and justification

The design uses **Strategy**. Each of the three payment classes implements the same operation, `PaymentMethod.pay(double)`. A `PaymentProcessor` holds one selected strategy. When a client switches from CREDIT to PAYPAL, `setPaymentType` replaces the selected object. The next call to `processPayment` therefore dispatches to `PayPalPayment.pay` on the same processor instance.

The original method both interpreted a string and processed an amount. The client can now make a selection once and reuse it for several payments. Only the selection method interprets names. Each strategy owns its exact message and concatenates the supplied double just as the original did. The check in `processPayment` enforces the requirement to select a method before use. It applies uniformly to all three strategies.

## Part D · Apple Pay and Google Pay

Add `ApplePayPayment` and `GooglePayPayment`, each implementing `PaymentMethod.pay(double)` and returning its own payment message. Agree on client-facing names, for example APPLE_PAY and GOOGLE_PAY, then add those two cases to `PaymentProcessor.setPaymentType`. The interface, the delegation in `processPayment`, and the three existing strategies already support this extension. Add tests that select each new name and switch between an existing and a new method on the same processor.
