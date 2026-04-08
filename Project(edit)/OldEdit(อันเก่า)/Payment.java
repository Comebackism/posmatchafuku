public class Payment {

    private double total;
    private double received;
    private double change;

    public Payment(double total) {
        this.total = total;
    }

    public boolean processPayment(double received) {
        this.received = received;

        if (received < total) {
            return false;
        }

        change = received - total;
        return true;
    }

    public double getChange() {
        return change;
    }

    public double getReceived() {
        return received;
    }
}