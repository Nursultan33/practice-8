public enum PaymentSource {
    WEB(1, "Веб платёж"),
    MOBILE_ANDROID(1, "Android"),
    MOBILE_IOS(1, "IOS"),
    TELEGRAM(3, "Telegram");

    private int priority;
    private String description;

    public int getPriority() {
        return priority;
    }

    public String getDescription() {
        return description;
    }

    PaymentSource(int priority, String description) {
        this.priority = priority;
        this.description = description;
    }
}
