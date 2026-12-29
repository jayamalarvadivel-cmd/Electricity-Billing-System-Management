
public class Customer {

    int customerId;
    String customerName;
    int unitsConsumed;
    String paymentStatus;

    public Customer(int id, String name, int units) {

        customerId = id;
        customerName = name;
        unitsConsumed = units;
        paymentStatus = "Unpaid";
    }

    public void displayCustomer() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Payment Status: " + paymentStatus);
    }
}
