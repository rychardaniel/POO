public class CoffeMachine {
    public long code;
    public String name;
    private double amount;
    private double maximumQuantity;

    public CoffeMachine(long code, String name, double maximumQuantity) {
        this.code = code;
        this.name = name;
        this.maximumQuantity = maximumQuantity;
    }

    public void refill(double amount) {
        if (amount > maximumQuantity - amount)
            throw new IllegalArgumentException("Exceeds maximum capacity");

        this.amount += amount;

    }

    public double getAmount() {
        return amount;
    }

    public void setMaximumQuantity(double maximumQuantity) {
        if (maximumQuantity < amount)
            throw new IllegalArgumentException("Maximum quantity cannot be less than current amount");

        this.maximumQuantity = maximumQuantity;
    }

    public void consume(double amount) {
        if (amount > this.amount)
            throw new IllegalArgumentException("Not enough coffee to consume");

        this.amount -= amount;
    }
}
