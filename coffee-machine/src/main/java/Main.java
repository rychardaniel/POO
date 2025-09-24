public class Main {
    public static void main(String[] args) {
        var Nespresso = new CoffeMachine(1, "Nespresso", 1000.0);

        Nespresso.refill(500.0);

        Nespresso.consume(200.0);

        Nespresso.consume(300.0);
    }
}
