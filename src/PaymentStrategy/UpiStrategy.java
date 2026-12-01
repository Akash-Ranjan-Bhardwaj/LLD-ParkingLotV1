package PaymentStrategy;

public class UpiStrategy implements PaymentStrategy {
    @Override
    public void pay() {
        System.out.println("payed successfully");
    }
}
