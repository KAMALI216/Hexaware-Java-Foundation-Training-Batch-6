public interface Notifier {

    void send(String message);

    default void notifyCustomer() {
    send("Customer registered successfully");
}

static String format(String message) {
    return "[Notification] " + message;
}
}