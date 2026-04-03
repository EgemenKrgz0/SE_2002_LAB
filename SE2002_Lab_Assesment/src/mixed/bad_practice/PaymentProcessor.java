import java.io.FileWriter;

import mixed.good_practice.PaymentGateway;

public class PaymentProcessor {
    PaymentGateway gateway;
    
    public void pay(double amount) {
        BankAPI api = new BankAPI();
        api.execute(amount);

        
        try (FileWriter writer = new FileWriter("log.txt")) {
            writer.write("Paid: " + amount);
        } catch (Exception e) { e.printStackTrace(); }
    }
}

class BankAPI implements PaymentGateway{
    public void execute(double a) { System.out.println("Transaction done."); }
}