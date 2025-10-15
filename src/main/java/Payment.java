public class Payment {
    private String id;
    private PaymentSource source;

    public String getId() {
        return id;
    }

    public PaymentSource getSource() {
        return source;
    }

    public Payment(String id, PaymentSource source) {
        this.id = id;
        this.source = source;
    }
}
