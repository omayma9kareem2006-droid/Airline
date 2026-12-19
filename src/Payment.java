
import java.time.LocalDateTime;

public class Payment {

    private String paymentId;
    private double amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
    private LocalDateTime paymentDate;

    public Payment(String paymentId, double amount,
            PaymentMethod paymentMethod) {

        if (paymentId == null || paymentId.isBlank()) {
            throw new IllegalArgumentException("Invalid payment ID.");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid payment amount.");
        }

        if (paymentMethod == null) {
            throw new IllegalArgumentException("Payment method is required.");
        }

        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = PaymentStatus.PENDING;
        this.paymentDate = LocalDateTime.now();
    }

    public void processPayment() {
        if (paymentStatus != PaymentStatus.PENDING) {
            throw new IllegalStateException("Payment is not pending.");
        }

        // Simulated payment. No real money is transferred.
        paymentStatus = PaymentStatus.SUCCESSFUL;
    }

    public void failPayment() {
        if (paymentStatus == PaymentStatus.PENDING) {
            paymentStatus = PaymentStatus.FAILED;
        }
    }

    public void refundPayment() {
        if (paymentStatus != PaymentStatus.SUCCESSFUL) {
            throw new IllegalStateException(
                    "Only successful payments can be refunded.");
        }

        paymentStatus = PaymentStatus.REFUNDED;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }
}
